package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes49.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    public SerializeBeanInfo beanInfo;
    public final FieldSerializer[] getters;
    public volatile transient long[] hashArray;
    public volatile transient short[] hashArrayMapping;
    public final FieldSerializer[] sortedGetters;

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    public Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    public static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public Set<String> getFieldNames(Object obj) {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public List<Object> getFieldValues(Object obj) {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public int getSize(Object obj) {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int length = this.sortedGetters.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else if (iCompareTo > 0) {
                length = i2 - 1;
            } else {
                return this.sortedGetters[i2];
            }
        }
        return null;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean zIsEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!zIsEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                linkedHashMap.put(fieldInfo.name, fieldSerializer.getPropertyValue(obj));
            }
        }
        return linkedHashMap;
    }

    public List<Object> getObjectFieldValues(Object obj) {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        FieldSerializer[] fieldSerializerArr;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i = 0;
        while (true) {
            fieldSerializerArr = this.sortedGetters;
            if (i >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
            i++;
        }
        FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
        if (fieldInfoArr == serializeBeanInfo.sortedFields) {
            this.getters = fieldSerializerArr;
        } else {
            this.getters = new FieldSerializer[fieldInfoArr.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.getters.length) {
                    break;
                }
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                if (fieldSerializer == null) {
                    FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                    System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
                    break;
                } else {
                    this.getters[i2] = fieldSerializer;
                    i2++;
                }
            }
        }
        JSONType jSONType = serializeBeanInfo.jsonType;
        if (jSONType != null) {
            for (Class<? extends SerializeFilter> cls : jSONType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                }
            }
        }
        JSONType jSONType2 = serializeBeanInfo.jsonType;
        if (jSONType2 != null) {
            for (Class<? extends SerializeFilter> cls2 : jSONType2.serialzeFilters()) {
                try {
                    addFilter(cls2.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused2) {
                }
            }
        }
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i].fieldInfo.name;
                jArr[i2] = TypeUtils.fnv1a_64(str);
                i2++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i2] = TypeUtils.fnv1a_64(strTranslate);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.hashArray = new long[i2];
            System.arraycopy(jArr, 0, this.hashArray, 0, i2);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i3 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i3].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch2];
        if (s == -1) {
            return null;
        }
        return this.sortedGetters[s];
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        if ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) {
            return false;
        }
        return true;
    }

    public boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        List<LabelFilter> list = jSONSerializer.labelFilters;
        if (list != null) {
            Iterator<LabelFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        List<LabelFilter> list2 = this.labelFilters;
        if (list2 != null) {
            Iterator<LabelFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!it2.next().apply(str)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer != null) {
            try {
                return fieldSerializer.getPropertyValue(obj);
            } catch (IllegalAccessException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFieldValue error.");
                sb.append(str);
                throw new JSONException(StringBuilderCache.release(sb), e);
            } catch (InvocationTargetException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getFieldValue error.");
                sb2.append(str);
                throw new JSONException(StringBuilderCache.release(sb2), e2);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("field not found. ");
        sb3.append(str);
        throw new JSONException(StringBuilderCache.release(sb3));
    }

    public char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        List<AfterFilter> list = jSONSerializer.afterFilters;
        if (list != null) {
            Iterator<AfterFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        List<AfterFilter> list2 = this.afterFilters;
        if (list2 != null) {
            Iterator<AfterFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        List<BeforeFilter> list = jSONSerializer.beforeFilters;
        if (list != null) {
            Iterator<BeforeFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        List<BeforeFilter> list2 = this.beforeFilters;
        if (list2 != null) {
            Iterator<BeforeFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        IdentityHashMap<Object, SerialContext> identityHashMap;
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || (identityHashMap = jSONSerializer.references) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (!z) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("field not found. ");
            sb.append(str);
            throw new JSONException(StringBuilderCache.release(sb));
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFieldValue error.");
            sb2.append(str);
            throw new JSONException(StringBuilderCache.release(sb2), e);
        } catch (InvocationTargetException e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFieldValue error.");
            sb3.append(str);
            throw new JSONException(StringBuilderCache.release(sb3), e2);
        }
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:317:0x040d, code lost:
    
        if (r26 == false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x040f, code lost:
    
        r0 = ',';
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0412, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0413, code lost:
    
        writeAfter(r43, r44, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0417, code lost:
    
        if (r8.length <= 0) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x041f, code lost:
    
        if (r9.isEnabled(com.alibaba.fastjson.serializer.SerializerFeature.PrettyFormat) == false) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0421, code lost:
    
        r43.decrementIdent();
        r43.println();
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0427, code lost:
    
        if (r48 != false) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0429, code lost:
    
        r9.append(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x042e, code lost:
    
        r43.context = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0432, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0436, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0259 A[Catch: Exception -> 0x0407, all -> 0x0433, TryCatch #7 {all -> 0x0433, blocks: (B:100:0x015e, B:103:0x0174, B:105:0x0180, B:107:0x018b, B:109:0x0197, B:230:0x02fd, B:232:0x0301, B:234:0x0305, B:237:0x0310, B:239:0x031d, B:243:0x0326, B:244:0x032c, B:292:0x03ce, B:294:0x03d2, B:296:0x03d6, B:298:0x03de, B:300:0x03e6, B:301:0x03ee, B:303:0x03f4, B:290:0x03c8, B:291:0x03cb, B:249:0x0339, B:251:0x0345, B:258:0x035a, B:265:0x0370, B:268:0x037a, B:271:0x0384, B:273:0x038d, B:275:0x0392, B:276:0x0396, B:277:0x039c, B:279:0x03a1, B:280:0x03a5, B:281:0x03ab, B:283:0x03af, B:285:0x03b3, B:288:0x03c0, B:263:0x0364, B:264:0x036d, B:289:0x03c4, B:112:0x01a1, B:114:0x01ac, B:116:0x01b0, B:119:0x01b8, B:121:0x01bb, B:123:0x01c0, B:126:0x01c7, B:128:0x01d2, B:130:0x01d6, B:133:0x01de, B:135:0x01e1, B:138:0x01e9, B:140:0x01f1, B:142:0x01fc, B:144:0x0200, B:147:0x0208, B:149:0x020b, B:151:0x0210, B:152:0x0215, B:154:0x021d, B:156:0x0228, B:158:0x022c, B:161:0x0234, B:163:0x0237, B:165:0x023c, B:169:0x0245, B:171:0x0249, B:174:0x0255, B:176:0x0259, B:178:0x0262, B:180:0x0269, B:182:0x026f, B:184:0x0273, B:187:0x027e, B:189:0x0282, B:191:0x0286, B:194:0x0291, B:196:0x0295, B:198:0x0299, B:201:0x02a4, B:203:0x02a8, B:205:0x02ac, B:208:0x02bb, B:210:0x02bf, B:212:0x02c3, B:215:0x02d1, B:217:0x02d5, B:219:0x02d9, B:222:0x02e8, B:224:0x02ec, B:226:0x02f0, B:306:0x03fe, B:320:0x0413, B:322:0x0419, B:324:0x0421, B:326:0x0429), top: B:378:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0269 A[Catch: Exception -> 0x0407, all -> 0x0433, TryCatch #7 {all -> 0x0433, blocks: (B:100:0x015e, B:103:0x0174, B:105:0x0180, B:107:0x018b, B:109:0x0197, B:230:0x02fd, B:232:0x0301, B:234:0x0305, B:237:0x0310, B:239:0x031d, B:243:0x0326, B:244:0x032c, B:292:0x03ce, B:294:0x03d2, B:296:0x03d6, B:298:0x03de, B:300:0x03e6, B:301:0x03ee, B:303:0x03f4, B:290:0x03c8, B:291:0x03cb, B:249:0x0339, B:251:0x0345, B:258:0x035a, B:265:0x0370, B:268:0x037a, B:271:0x0384, B:273:0x038d, B:275:0x0392, B:276:0x0396, B:277:0x039c, B:279:0x03a1, B:280:0x03a5, B:281:0x03ab, B:283:0x03af, B:285:0x03b3, B:288:0x03c0, B:263:0x0364, B:264:0x036d, B:289:0x03c4, B:112:0x01a1, B:114:0x01ac, B:116:0x01b0, B:119:0x01b8, B:121:0x01bb, B:123:0x01c0, B:126:0x01c7, B:128:0x01d2, B:130:0x01d6, B:133:0x01de, B:135:0x01e1, B:138:0x01e9, B:140:0x01f1, B:142:0x01fc, B:144:0x0200, B:147:0x0208, B:149:0x020b, B:151:0x0210, B:152:0x0215, B:154:0x021d, B:156:0x0228, B:158:0x022c, B:161:0x0234, B:163:0x0237, B:165:0x023c, B:169:0x0245, B:171:0x0249, B:174:0x0255, B:176:0x0259, B:178:0x0262, B:180:0x0269, B:182:0x026f, B:184:0x0273, B:187:0x027e, B:189:0x0282, B:191:0x0286, B:194:0x0291, B:196:0x0295, B:198:0x0299, B:201:0x02a4, B:203:0x02a8, B:205:0x02ac, B:208:0x02bb, B:210:0x02bf, B:212:0x02c3, B:215:0x02d1, B:217:0x02d5, B:219:0x02d9, B:222:0x02e8, B:224:0x02ec, B:226:0x02f0, B:306:0x03fe, B:320:0x0413, B:322:0x0419, B:324:0x0421, B:326:0x0429), top: B:378:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02fd A[Catch: Exception -> 0x0407, all -> 0x0433, TryCatch #7 {all -> 0x0433, blocks: (B:100:0x015e, B:103:0x0174, B:105:0x0180, B:107:0x018b, B:109:0x0197, B:230:0x02fd, B:232:0x0301, B:234:0x0305, B:237:0x0310, B:239:0x031d, B:243:0x0326, B:244:0x032c, B:292:0x03ce, B:294:0x03d2, B:296:0x03d6, B:298:0x03de, B:300:0x03e6, B:301:0x03ee, B:303:0x03f4, B:290:0x03c8, B:291:0x03cb, B:249:0x0339, B:251:0x0345, B:258:0x035a, B:265:0x0370, B:268:0x037a, B:271:0x0384, B:273:0x038d, B:275:0x0392, B:276:0x0396, B:277:0x039c, B:279:0x03a1, B:280:0x03a5, B:281:0x03ab, B:283:0x03af, B:285:0x03b3, B:288:0x03c0, B:263:0x0364, B:264:0x036d, B:289:0x03c4, B:112:0x01a1, B:114:0x01ac, B:116:0x01b0, B:119:0x01b8, B:121:0x01bb, B:123:0x01c0, B:126:0x01c7, B:128:0x01d2, B:130:0x01d6, B:133:0x01de, B:135:0x01e1, B:138:0x01e9, B:140:0x01f1, B:142:0x01fc, B:144:0x0200, B:147:0x0208, B:149:0x020b, B:151:0x0210, B:152:0x0215, B:154:0x021d, B:156:0x0228, B:158:0x022c, B:161:0x0234, B:163:0x0237, B:165:0x023c, B:169:0x0245, B:171:0x0249, B:174:0x0255, B:176:0x0259, B:178:0x0262, B:180:0x0269, B:182:0x026f, B:184:0x0273, B:187:0x027e, B:189:0x0282, B:191:0x0286, B:194:0x0291, B:196:0x0295, B:198:0x0299, B:201:0x02a4, B:203:0x02a8, B:205:0x02ac, B:208:0x02bb, B:210:0x02bf, B:212:0x02c3, B:215:0x02d1, B:217:0x02d5, B:219:0x02d9, B:222:0x02e8, B:224:0x02ec, B:226:0x02f0, B:306:0x03fe, B:320:0x0413, B:322:0x0419, B:324:0x0421, B:326:0x0429), top: B:378:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(com.alibaba.fastjson.serializer.JSONSerializer r43, java.lang.Object r44, java.lang.Object r45, java.lang.reflect.Type r46, int r47, boolean r48) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.JavaBeanSerializer.write(com.alibaba.fastjson.serializer.JSONSerializer, java.lang.Object, java.lang.Object, java.lang.reflect.Type, int, boolean):void");
    }
}
