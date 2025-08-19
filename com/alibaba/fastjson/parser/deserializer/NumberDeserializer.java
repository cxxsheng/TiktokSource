package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.TypeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* loaded from: classes49.dex */
public class NumberDeserializer implements ObjectDeserializer {
    public static final NumberDeserializer instance = new NumberDeserializer();

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() == 2) {
            if (type != Double.TYPE && type != Double.class) {
                long jLongValue = jSONLexer.longValue();
                jSONLexer.nextToken(16);
                if (type != Short.TYPE && type != Short.class) {
                    if (type != Byte.TYPE && type != Byte.class) {
                        if (jLongValue >= -2147483648L && jLongValue <= 2147483647L) {
                            return (T) Integer.valueOf((int) jLongValue);
                        }
                        return (T) Long.valueOf(jLongValue);
                    }
                    if (jLongValue <= 127 && jLongValue >= -128) {
                        return (T) Byte.valueOf((byte) jLongValue);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("short overflow : ");
                    sb.append(jLongValue);
                    throw new JSONException(StringBuilderCache.release(sb));
                }
                if (jLongValue <= 32767 && jLongValue >= -32768) {
                    return (T) Short.valueOf((short) jLongValue);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("short overflow : ");
                sb2.append(jLongValue);
                throw new JSONException(StringBuilderCache.release(sb2));
            }
            String strNumberString = jSONLexer.numberString();
            jSONLexer.nextToken(16);
            return (T) Double.valueOf(Double.parseDouble(strNumberString));
        }
        if (jSONLexer.token() == 3) {
            if (type != Double.TYPE && type != Double.class) {
                if (type != Short.TYPE && type != Short.class) {
                    if (type != Byte.TYPE && type != Byte.class) {
                        T t2 = (T) jSONLexer.decimalValue();
                        jSONLexer.nextToken(16);
                        return t2;
                    }
                    BigDecimal bigDecimalDecimalValue = jSONLexer.decimalValue();
                    jSONLexer.nextToken(16);
                    return (T) Byte.valueOf(TypeUtils.byteValue(bigDecimalDecimalValue));
                }
                BigDecimal bigDecimalDecimalValue2 = jSONLexer.decimalValue();
                jSONLexer.nextToken(16);
                return (T) Short.valueOf(TypeUtils.shortValue(bigDecimalDecimalValue2));
            }
            String strNumberString2 = jSONLexer.numberString();
            jSONLexer.nextToken(16);
            return (T) Double.valueOf(Double.parseDouble(strNumberString2));
        }
        if (jSONLexer.token() == 18 && "NaN".equals(jSONLexer.stringVal())) {
            jSONLexer.nextToken();
            if (type == Double.class) {
                return (T) Double.valueOf(Double.NaN);
            }
            if (type != Float.class) {
                return null;
            }
            return (T) Float.valueOf(Float.NaN);
        }
        Object obj2 = defaultJSONParser.parse();
        if (obj2 == null) {
            return null;
        }
        if (type != Double.TYPE && type != Double.class) {
            if (type != Short.TYPE && type != Short.class) {
                if (type != Byte.TYPE && type != Byte.class) {
                    return (T) TypeUtils.castToBigDecimal(obj2);
                }
                try {
                    return (T) TypeUtils.castToByte(obj2);
                } catch (Exception e) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("parseByte error, field : ");
                    sb3.append(obj);
                    throw new JSONException(StringBuilderCache.release(sb3), e);
                }
            }
            try {
                return (T) TypeUtils.castToShort(obj2);
            } catch (Exception e2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("parseShort error, field : ");
                sb4.append(obj);
                throw new JSONException(StringBuilderCache.release(sb4), e2);
            }
        }
        try {
            return (T) TypeUtils.castToDouble(obj2);
        } catch (Exception e3) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("parseDouble error, field : ");
            sb5.append(obj);
            throw new JSONException(StringBuilderCache.release(sb5), e3);
        }
    }
}
