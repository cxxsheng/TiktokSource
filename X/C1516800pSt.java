package X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.DynamicWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableTypeWrapper;
import com.lynx.react.bridge.DynamicFromMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.TemplateData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516800pSt {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pSq] */
    public static final C1516770pSq LIZ(final ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        return new ReadableArrayWrapper() { // from class: X.0pSq
            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final int size() {
                return readableArray.size();
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final ArrayList<Object> toArrayList() {
                return readableArray.toArrayList();
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final boolean getBoolean(int i) {
                return readableArray.getBoolean(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final byte getByte(int i) {
                return readableArray.getByte(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final byte[] getByteArray(int i) {
                return readableArray.getByteArray(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final char getChar(int i) {
                return readableArray.getChar(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final double getDouble(int i) {
                return readableArray.getDouble(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final int getInt(int i) {
                return readableArray.getInt(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final long getLong(int i) {
                return readableArray.getLong(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final short getShort(int i) {
                return readableArray.getShort(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final String getString(int i) {
                return readableArray.getString(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final boolean isNull(int i) {
                return readableArray.isNull(i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final ReadableArrayWrapper getArray(int i) {
                return C1516800pSt.LIZ(readableArray.getArray(i));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final DynamicWrapper getDynamic(int i) {
                return new C1516790pSs(new C1516750pSo(readableArray, i));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final ReadableMapWrapper getMap(int i) {
                return C1516800pSt.LIZIZ(readableArray.getMap(i));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableArrayWrapper
            public final ReadableTypeWrapper getType(int i) {
                return C1516800pSt.LIZJ(readableArray.getType(i));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pSr] */
    public static final C1516780pSr LIZIZ(final ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        return new ReadableMapWrapper() { // from class: X.0pSr
            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final int size() {
                return readableMap.size();
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final HashMap<String, Object> toHashMap() {
                return readableMap.toHashMap();
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final boolean hasKey(String str) {
                return readableMap.hasKey(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final boolean isNull(String str) {
                return readableMap.isNull(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final boolean getBoolean(String str) {
                return readableMap.getBoolean(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final byte[] getByteArray(String str) {
                return readableMap.getByteArray(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final double getDouble(String str) {
                return readableMap.getDouble(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final DynamicWrapper getDynamic(String str) {
                DynamicFromMap dynamicFromMapCreate = DynamicFromMap.create(readableMap, str);
                if (dynamicFromMapCreate != null) {
                    return new C1516790pSs(dynamicFromMapCreate);
                }
                return null;
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final int getInt(String str) {
                return readableMap.getInt(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final String getString(String str) {
                return readableMap.getString(str);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final ReadableTypeWrapper getType(String str) {
                return C1516800pSt.LIZJ(readableMap.getType(str));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final ReadableArrayWrapper getArray(String str) {
                return C1516800pSt.LIZ(readableMap.getArray(str));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final Long getLong(String str) {
                return Long.valueOf(readableMap.getLong(str));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final ReadableMapWrapper getMap(String str) {
                return C1516800pSt.LIZIZ(readableMap.getMap(str));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final boolean getBoolean(String str, boolean z) {
                return readableMap.getBoolean(str, z);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final byte[] getByteArray(String str, byte[] bArr) {
                return readableMap.getByteArray(str, bArr);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final double getDouble(String str, double d) {
                return readableMap.getDouble(str, d);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final int getInt(String str, int i) {
                return readableMap.getInt(str, i);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final String getString(String str, String str2) {
                return readableMap.getString(str, str2);
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final ReadableArrayWrapper getArray(String str, ReadableArrayWrapper readableArrayWrapper) {
                C1516770pSq c1516770pSqLIZ = C1516800pSt.LIZ(readableMap.getArray(str));
                if (c1516770pSqLIZ != null) {
                    return c1516770pSqLIZ;
                }
                return readableArrayWrapper;
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final Long getLong(String str, long j) {
                return Long.valueOf(readableMap.getLong(str, j));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper
            public final ReadableMapWrapper getMap(String str, ReadableMapWrapper readableMapWrapper) {
                C1516780pSr c1516780pSrLIZIZ = C1516800pSt.LIZIZ(readableMap.getMap(str));
                if (c1516780pSrLIZIZ != null) {
                    return c1516780pSrLIZIZ;
                }
                return readableMapWrapper;
            }
        };
    }

    public static final ReadableTypeWrapper LIZJ(ReadableType readableType) {
        if (readableType == null) {
            return null;
        }
        switch (C1516390pSE.LIZ[readableType.ordinal()]) {
            case 1:
                return ReadableTypeWrapper.Boolean;
            case 2:
                return ReadableTypeWrapper.Int;
            case 3:
                return ReadableTypeWrapper.Number;
            case 4:
                return ReadableTypeWrapper.String;
            case 5:
                return ReadableTypeWrapper.Map;
            case 6:
                return ReadableTypeWrapper.Array;
            case 7:
                return ReadableTypeWrapper.Long;
            case 8:
                return ReadableTypeWrapper.ByteArray;
            default:
                return ReadableTypeWrapper.Null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final TemplateData LIZLLL(LynxInitDataWrapper lynxInitDataWrapper) {
        TemplateData templateDataEmpty;
        if (lynxInitDataWrapper == null) {
            return null;
        }
        String str = lynxInitDataWrapper.LIZIZ;
        if (str != null) {
            templateDataEmpty = TemplateData.fromString(str);
        } else {
            templateDataEmpty = TemplateData.empty();
        }
        Intrinsics.checkExpressionValueIsNotNull(templateDataEmpty, "if (initData != null) {\n…emplateData.empty()\n    }");
        Map<String, Object> dataProxy = lynxInitDataWrapper.getDataProxy();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : dataProxy.entrySet()) {
            if (entry.getValue() instanceof Bundle) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Map<String, Object> dataProxy2 = lynxInitDataWrapper.getDataProxy();
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            if (value != null) {
                BaseBundle baseBundle = (BaseBundle) value;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Set<String> setKeySet = baseBundle.keySet();
                Intrinsics.checkExpressionValueIsNotNull(setKeySet, "this.keySet()");
                for (String it : setKeySet) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    Object obj = baseBundle.get(it);
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(obj, "get(it)!!");
                    linkedHashMap2.put(it, obj);
                }
                dataProxy2.put(key, linkedHashMap2);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.os.Bundle");
            }
        }
        templateDataEmpty.updateData(lynxInitDataWrapper.getDataProxy());
        if (lynxInitDataWrapper.LIZ()) {
            templateDataEmpty.markReadOnly();
        }
        return templateDataEmpty;
    }
}
