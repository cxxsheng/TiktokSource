package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes49.dex */
public class EnumDeserializer implements ObjectDeserializer {
    public final Class<?> enumClass;
    public long[] enumNameHashCodes;
    public final Enum[] enums;
    public final Enum[] ordinalEnums;

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    public Enum<?> valueOf(int i) {
        return this.ordinalEnums[i];
    }

    public Enum getEnumByHashCode(long j) {
        int iBinarySearch;
        if (this.enums == null || (iBinarySearch = Arrays.binarySearch(this.enumNameHashCodes, j)) < 0) {
            return null;
        }
        return this.enums[iBinarySearch];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EnumDeserializer(java.lang.Class<?> r21) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.EnumDeserializer.<init>(java.lang.Class):void");
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        try {
            JSONLexer jSONLexer = defaultJSONParser.lexer;
            int i = jSONLexer.token();
            if (i == 2) {
                int iIntValue = jSONLexer.intValue();
                jSONLexer.nextToken(16);
                if (iIntValue >= 0) {
                    Object[] objArr = this.ordinalEnums;
                    if (iIntValue <= objArr.length) {
                        return (T) objArr[iIntValue];
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse enum ");
                sb.append(this.enumClass.getName());
                sb.append(" error, value : ");
                sb.append(iIntValue);
                throw new JSONException(StringBuilderCache.release(sb));
            }
            if (i == 4) {
                String strStringVal = jSONLexer.stringVal();
                jSONLexer.nextToken(16);
                if (strStringVal.length() == 0) {
                    return null;
                }
                long j = -3750763034362895579L;
                long j2 = -3750763034362895579L;
                for (int i2 = 0; i2 < strStringVal.length(); i2++) {
                    int iCharAt = strStringVal.charAt(i2);
                    long j3 = j ^ iCharAt;
                    if (iCharAt >= 65 && iCharAt <= 90) {
                        iCharAt += 32;
                    }
                    j = j3 * 1099511628211L;
                    j2 = (j2 ^ iCharAt) * 1099511628211L;
                }
                T t2 = (T) getEnumByHashCode(j);
                if (t2 == null && j2 != j) {
                    t2 = (T) getEnumByHashCode(j2);
                }
                if (t2 != null || !jSONLexer.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                    return t2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not match enum value, ");
                sb2.append(this.enumClass.getName());
                sb2.append(" : ");
                sb2.append(strStringVal);
                throw new JSONException(StringBuilderCache.release(sb2));
            }
            if (i == 8) {
                jSONLexer.nextToken(16);
                return null;
            }
            Object obj2 = defaultJSONParser.parse();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("parse enum ");
            sb3.append(this.enumClass.getName());
            sb3.append(" error, value : ");
            sb3.append(obj2);
            throw new JSONException(StringBuilderCache.release(sb3));
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }
}
