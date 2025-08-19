package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333891GHg {
    public static final /* synthetic */ int LIZ = 0;

    public static double LIZIZ(Object size, Map dataContext) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        if (size instanceof Number) {
            return ((Number) size).doubleValue();
        }
        if (size instanceof String) {
            long jNanoTime = System.nanoTime();
            String str = (String) size;
            double dLIZ = LIZ(str, dataContext);
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expression:");
            sb.append(str);
            sb.append(",result:");
            sb.append(dLIZ);
            sb.append(" calculator nano cost :");
            sb.append(jNanoTime2);
            c1916670zrq.i("SimpleSizeConfigCalculator", StringBuilderCache.release(sb));
            return dLIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not support this size ");
        sb2.append(size.getClass().getSimpleName());
        sb2.append(" type yet");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static double LIZ(String str, Map map) throws NumberFormatException {
        boolean z;
        double dDoubleValue;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((Intrinsics.compare((int) cCharAt, 48) < 0 || Intrinsics.compare((int) cCharAt, 57) > 0) && cCharAt != '.') {
                Stack stack = new Stack();
                String strRelease = "";
                char c = '+';
                int i2 = 0;
                boolean z2 = false;
                while (i2 < str.length()) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 == ' ') {
                        i2++;
                    } else {
                        if (!Character.isDigit(cCharAt2)) {
                            if (cCharAt2 != '.') {
                                if (Character.isLetter(cCharAt2)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(cCharAt2);
                                    while (true) {
                                        i2++;
                                        if (i2 >= str.length() || !Character.isLetterOrDigit(str.charAt(i2))) {
                                            break;
                                        }
                                        sb.append(str.charAt(i2));
                                    }
                                    String string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    Double d = (Double) map.get(string);
                                    if (d != null) {
                                        double dDoubleValue2 = d.doubleValue();
                                        if (strRelease.length() > 0) {
                                            strRelease = String.valueOf(Double.parseDouble(strRelease) * dDoubleValue2);
                                        } else {
                                            strRelease = String.valueOf(dDoubleValue2);
                                        }
                                        i2--;
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("未定义的变量：");
                                        sb2.append((Object) sb);
                                        sb2.append(",dataContext:");
                                        sb2.append(map);
                                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                                    }
                                } else if (cCharAt2 == '(') {
                                    int i3 = i2;
                                    int i4 = 0;
                                    while (i3 < str.length()) {
                                        if (str.charAt(i3) == '(') {
                                            i4++;
                                        }
                                        if (str.charAt(i3) == ')') {
                                            i4--;
                                        }
                                        if (i4 == 0) {
                                            break;
                                        }
                                        i3++;
                                    }
                                    String strSubstring = str.substring(i2 + 1, i3);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    strRelease = String.valueOf(LIZ(strSubstring, map));
                                    i2 = i3;
                                } else {
                                    if (strRelease.length() > 0) {
                                        if (c != '*') {
                                            if (c != '+') {
                                                if (c != '-') {
                                                    if (c == '/') {
                                                        stack.push(Double.valueOf(((Number) stack.pop()).doubleValue() / Double.parseDouble(strRelease)));
                                                    }
                                                } else {
                                                    stack.push(Double.valueOf(-Double.parseDouble(strRelease)));
                                                }
                                            } else {
                                                stack.push(Double.valueOf(Double.parseDouble(strRelease)));
                                            }
                                        } else {
                                            stack.push(Double.valueOf(((Number) stack.pop()).doubleValue() * Double.parseDouble(strRelease)));
                                        }
                                    }
                                    strRelease = "";
                                    c = cCharAt2;
                                    z2 = false;
                                }
                                i2++;
                            }
                        } else {
                            if (cCharAt2 == '.') {
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append(cCharAt2);
                            strRelease = StringBuilderCache.release(sb3);
                            i2++;
                        }
                        if (!z2) {
                            if (strRelease.length() == 0) {
                                strRelease = "0";
                            }
                            z2 = true;
                            StringBuilder sb32 = StringBuilderCache.get();
                            sb32.append(strRelease);
                            sb32.append(cCharAt2);
                            strRelease = StringBuilderCache.release(sb32);
                            i2++;
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("非法的小数点位置：");
                            sb4.append(str);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb4));
                        }
                    }
                }
                if (strRelease.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (c != '*') {
                        if (c != '+') {
                            if (c != '-') {
                                if (c == '/') {
                                    dDoubleValue = ((Number) stack.pop()).doubleValue() / Double.parseDouble(strRelease);
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("非法的表达式结尾 sign:");
                                    sb5.append(c);
                                    sb5.append(",expression:");
                                    sb5.append(str);
                                    sb5.append(",variables:");
                                    sb5.append(map);
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb5));
                                }
                            } else {
                                dDoubleValue = -Double.parseDouble(strRelease);
                            }
                        } else {
                            dDoubleValue = Double.parseDouble(strRelease);
                        }
                    } else {
                        dDoubleValue = ((Number) stack.pop()).doubleValue() * Double.parseDouble(strRelease);
                    }
                    stack.push(Double.valueOf(dDoubleValue));
                }
                double dDoubleValue3 = 0.0d;
                while (!stack.isEmpty()) {
                    Object objPop = stack.pop();
                    Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
                    dDoubleValue3 += ((Number) objPop).doubleValue();
                }
                if (!Double.isInfinite(dDoubleValue3) && !Double.isNaN(dDoubleValue3)) {
                    return dDoubleValue3;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("表达计算结果为非数或无穷大 ");
                sb6.append(dDoubleValue3);
                sb6.append(" ,expression:");
                sb6.append(str);
                sb6.append(",variables:");
                sb6.append(map);
                throw new ArithmeticException(StringBuilderCache.release(sb6));
            }
        }
        return Double.parseDouble(str);
    }
}
