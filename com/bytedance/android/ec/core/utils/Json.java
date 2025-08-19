package com.bytedance.android.ec.core.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Json {
    public static final Json INSTANCE = new Json();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((Json$gson$2) new Function0<Gson>() { // from class: com.bytedance.android.ec.core.utils.Json$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            return new Gson();
        }
    });

    public final String toJson(Object obj) {
        return GsonProtectorUtils.toJson((Gson) LIZ.getValue(), obj);
    }

    public final String LIZ(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (objArr != null && objArr.length > 0) {
            Iterator it = ArrayIteratorKt.iterator(objArr);
            while (it.hasNext()) {
                sb.append(LIZIZ(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }

    public final String list2json(List<?> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (list != null && list.size() > 0) {
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                sb.append(LIZIZ(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }

    public final String LIZIZ(Object obj) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (obj == null) {
            sb.append("\"\"");
        } else if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Boolean) && !(obj instanceof Short) && !(obj instanceof Double) && !(obj instanceof Long) && !(obj instanceof BigDecimal) && !(obj instanceof BigInteger) && !(obj instanceof Byte)) {
            if (obj instanceof Object[]) {
                sb.append(LIZ((Object[]) obj));
            } else if (obj instanceof List) {
                sb.append(list2json((List) obj));
            } else if (obj instanceof Map) {
                Map map = (Map) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("{");
                if (map.size() > 0) {
                    for (Object obj2 : map.keySet()) {
                        sb2.append(LIZIZ(obj2));
                        sb2.append(Constants.COLON_SEPARATOR);
                        sb2.append(LIZIZ(map.get(obj2)));
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb2.setCharAt(sb2.length() - 1, '}');
                } else {
                    sb2.append("}");
                }
                sb.append(sb2.toString());
            } else if (obj instanceof Set) {
                Set set = (Set) obj;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("[");
                if (set.size() > 0) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        sb3.append(LIZIZ(it.next()));
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb3.setCharAt(sb3.length() - 1, ']');
                } else {
                    sb3.append("]");
                }
                sb.append(sb3.toString());
            }
        } else {
            sb.append("\"");
            String string2 = obj.toString();
            if (string2 == null) {
                string = "";
            } else {
                StringBuilder sb4 = new StringBuilder();
                int length = string2.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = string2.charAt(i);
                    if (cCharAt != '\f') {
                        if (cCharAt != '\r') {
                            if (cCharAt != '\"') {
                                if (cCharAt != '/') {
                                    if (cCharAt != '\\') {
                                        switch (cCharAt) {
                                            case '\b':
                                                sb4.append("\\b");
                                                break;
                                            case '\t':
                                                sb4.append("\\t");
                                                break;
                                            case '\n':
                                                sb4.append("\\n");
                                                break;
                                            default:
                                                if (Intrinsics.compare((int) cCharAt, 0) >= 0 && Intrinsics.compare((int) cCharAt, 31) <= 0) {
                                                    String hexString = Integer.toHexString(cCharAt);
                                                    sb4.append("\\u");
                                                    for (int i2 = 0; i2 < 4 - hexString.length(); i2++) {
                                                        sb4.append('0');
                                                    }
                                                    Intrinsics.checkNotNull(hexString);
                                                    String upperCase = hexString.toUpperCase();
                                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                                    sb4.append(upperCase);
                                                    break;
                                                } else {
                                                    sb4.append(cCharAt);
                                                    break;
                                                }
                                                break;
                                        }
                                    } else {
                                        sb4.append("\\\\");
                                    }
                                } else {
                                    sb4.append("\\/");
                                }
                            } else {
                                sb4.append("\\\"");
                            }
                        } else {
                            sb4.append("\\r");
                        }
                    } else {
                        sb4.append("\\f");
                    }
                }
                string = sb4.toString();
            }
            sb.append(string);
            sb.append("\"");
        }
        return sb.toString();
    }
}
