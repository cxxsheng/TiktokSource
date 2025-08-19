package X;

import com.bytedance.android.livesdk.dynamicstrategy.impl.express.exception.SimpleExpressException;
import com.bytedance.android.livesdk.dynamicstrategy.impl.express.parse.ExpressNodeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1BdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213501BdR {
    public static final HashMap<String, C952803hD> LIZ = new HashMap<>();

    @JvmStatic
    public static final Object LIZ(String expressString, Map<String, ? extends Object> context) throws NumberFormatException {
        C2213541BdV c2213541BdV;
        C2213541BdV c2213541BdV2;
        char c;
        char c2;
        C2213541BdV c2213541BdV3;
        C2213541BdV c2213541BdV4;
        Object next;
        Intrinsics.checkNotNullParameter(expressString, "expressString");
        Intrinsics.checkNotNullParameter(context, "context");
        C952803hD c952803hD = LIZ.get(expressString);
        if (c952803hD == null) {
            Set<String> keywords = C2213531BdU.LIZ.keySet();
            Intrinsics.checkNotNullParameter(keywords, "keywords");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int length = 0;
            while (i < expressString.length()) {
                if (expressString.charAt(i) == ' ') {
                    if (i != length) {
                        String strSubstring = expressString.substring(length, i);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        arrayList.add(new C0G05(strSubstring));
                    }
                    length = i + 1;
                } else {
                    Iterator<T> it = keywords.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str = (String) next;
                            if (str.length() + i <= expressString.length()) {
                                String strSubstring2 = expressString.substring(i, str.length() + i);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                if (Intrinsics.areEqual(strSubstring2, str)) {
                                    break;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str2 = (String) next;
                    if (str2 != null) {
                        if (i != length) {
                            String strSubstring3 = expressString.substring(length, i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            arrayList.add(new C0G05(strSubstring3));
                        }
                        arrayList.add(new C0G05(str2));
                        length = str2.length() + i;
                    } else {
                        i++;
                    }
                }
                i = length;
            }
            if (i != length) {
                String strSubstring4 = expressString.substring(length, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                arrayList.add(new C0G05(strSubstring4));
            }
            Map<String, ExpressNodeType> keywords2 = C2213531BdU.LIZ;
            Intrinsics.checkNotNullParameter(keywords2, "keywords");
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C0G05 c0g05 = (C0G05) it2.next();
                char cCharAt = c0g05.LIZ.charAt(0);
                if ('0' <= cCharAt && cCharAt < ':') {
                    String str3 = c0g05.LIZ;
                    char cCharAt2 = str3.charAt(str3.length() - 1);
                    if (cCharAt2 == 'l') {
                        c2213541BdV4 = new C2213541BdV(ExpressNodeType.CONST_LONG, Long.valueOf(Long.parseLong(c0g05.LIZ)));
                    } else if (cCharAt2 == 'd') {
                        c2213541BdV4 = new C2213541BdV(ExpressNodeType.CONST_DOUBLE, Double.valueOf(Double.parseDouble(c0g05.LIZ)));
                    } else if (cCharAt2 == 'f' || StringsKt__StringsKt.indexOf$default((CharSequence) c0g05.LIZ, '.', 0, false, 6, (Object) null) > 0) {
                        c2213541BdV4 = new C2213541BdV(ExpressNodeType.CONST_FLOAT, Float.valueOf(Float.parseFloat(c0g05.LIZ)));
                    } else {
                        long j = Long.parseLong(c0g05.LIZ);
                        if (j >= -2147483648L && j <= 2147483647L) {
                            c2213541BdV4 = new C2213541BdV(ExpressNodeType.CONST_INT, Integer.valueOf((int) j));
                        } else {
                            c2213541BdV4 = new C2213541BdV(ExpressNodeType.CONST_LONG, Long.valueOf(j));
                        }
                    }
                    arrayList2.add(c2213541BdV4);
                } else {
                    String str4 = c0g05.LIZ;
                    if (Intrinsics.areEqual(str4, "true")) {
                        c2213541BdV3 = new C2213541BdV(ExpressNodeType.CONST_BOOLEAN, Boolean.TRUE);
                    } else if (Intrinsics.areEqual(str4, "false")) {
                        c2213541BdV3 = new C2213541BdV(ExpressNodeType.CONST_BOOLEAN, Boolean.FALSE);
                    } else {
                        ExpressNodeType expressNodeType = keywords2.get(c0g05.LIZ);
                        if (expressNodeType != null) {
                            arrayList2.add(new C2213541BdV(expressNodeType, c0g05.LIZ));
                        } else {
                            arrayList2.add(new C2213541BdV(ExpressNodeType.PARAM, c0g05.LIZ));
                        }
                    }
                    arrayList2.add(c2213541BdV3);
                }
            }
            C2213511BdS c2213511BdS = new C2213511BdS();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                C2213541BdV c2213541BdV5 = (C2213541BdV) it3.next();
                if (c2213511BdS.LIZ.isEmpty()) {
                    c2213541BdV2 = null;
                } else {
                    c2213541BdV2 = (C2213541BdV) ((LinkedList) c2213511BdS.LIZ).peek();
                }
                if (c2213541BdV5.LIZJ()) {
                    if (c2213541BdV2 != null) {
                        if (c2213541BdV2.LIZIZ()) {
                            C2213541BdV c2213541BdV6 = (C2213541BdV) ((LinkedList) c2213511BdS.LIZ).peek();
                            if (c2213541BdV6 != null) {
                                if (c2213541BdV6.LIZLLL == null) {
                                    c2213541BdV6.LIZLLL = c2213541BdV5;
                                    c2213511BdS.LIZ();
                                } else {
                                    throw new SimpleExpressException("express parse failed, hang full node", null);
                                }
                            } else {
                                throw new SimpleExpressException("express parse failed, hang null node", null);
                            }
                        } else if (c2213541BdV2.LIZJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("express parse failed, error node is ");
                            sb.append(c2213541BdV5);
                            sb.append(", last node is ");
                            sb.append(c2213541BdV2);
                            throw new SimpleExpressException(StringBuilderCache.release(sb), null);
                        }
                    }
                    ((LinkedList) c2213511BdS.LIZ).push(c2213541BdV5);
                } else {
                    if (c2213541BdV5.LIZIZ()) {
                        if (c2213541BdV2 != null) {
                            if (c2213541BdV2.LIZJ()) {
                                c2213511BdS.LIZIZ(c2213541BdV5);
                            } else if (c2213541BdV2.LIZIZ()) {
                                ExpressNodeType expressNodeType2 = c2213541BdV2.LIZ;
                                ExpressNodeType expressNodeType3 = ExpressNodeType.OPERATOR_COMPARE;
                                if (expressNodeType2 == expressNodeType3) {
                                    c = 2;
                                } else if (expressNodeType2 != ExpressNodeType.OPERATOR_AND && expressNodeType2 != ExpressNodeType.OPERATOR_OR) {
                                    c = 0;
                                } else {
                                    c = 1;
                                }
                                ExpressNodeType expressNodeType4 = c2213541BdV5.LIZ;
                                if (expressNodeType4 == expressNodeType3) {
                                    c2 = 2;
                                } else if (expressNodeType4 == ExpressNodeType.OPERATOR_AND || expressNodeType4 == ExpressNodeType.OPERATOR_OR) {
                                    c2 = 1;
                                } else {
                                    c2213511BdS.LIZIZ(c2213541BdV5);
                                }
                                if (c < c2) {
                                    C2213541BdV c2213541BdV7 = (C2213541BdV) ((LinkedList) c2213511BdS.LIZ).peek();
                                    if (c2213541BdV7 != null) {
                                        C2213541BdV c2213541BdV8 = c2213541BdV7.LIZLLL;
                                        if (c2213541BdV8 != null) {
                                            c2213541BdV5.LIZJ = c2213541BdV8;
                                            c2213541BdV7.LIZLLL = null;
                                            ((LinkedList) c2213511BdS.LIZ).push(c2213541BdV5);
                                        } else {
                                            throw new SimpleExpressException("express parse failed, rob not full node", null);
                                        }
                                    } else {
                                        throw new SimpleExpressException("express parse failed, rob null node", null);
                                    }
                                } else {
                                    c2213511BdS.LIZIZ(c2213541BdV5);
                                }
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("express parse failed, error node is ");
                        sb2.append(c2213541BdV5);
                        sb2.append(", last node is ");
                        sb2.append(c2213541BdV2);
                        throw new SimpleExpressException(StringBuilderCache.release(sb2), null);
                    }
                    ExpressNodeType expressNodeType5 = c2213541BdV5.LIZ;
                    if (expressNodeType5 == ExpressNodeType.LEFT_BRACKET) {
                        ((LinkedList) c2213511BdS.LIZ).push(C2213511BdS.LIZIZ);
                    } else if (expressNodeType5 != ExpressNodeType.RIGHT_BRACKET) {
                        continue;
                    } else if (((LinkedList) c2213511BdS.LIZ).removeFirstOccurrence(C2213511BdS.LIZIZ)) {
                        c2213511BdS.LIZ();
                    } else {
                        throw new SimpleExpressException("express parse failed, remove barrage error", null);
                    }
                }
            }
            if (((LinkedList) c2213511BdS.LIZ).size() == 1) {
                if (!c2213511BdS.LIZ.isEmpty() && (c2213541BdV = (C2213541BdV) ((LinkedList) c2213511BdS.LIZ).peek()) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    C2211231BZm.LIZ(c2213541BdV, arrayList3);
                    c952803hD = new C952803hD(arrayList3);
                    LIZ.put(expressString, c952803hD);
                } else {
                    throw new SimpleExpressException("express parse failed, stack root is null", null);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("express parse failed, result stack size is ");
                sb3.append(((LinkedList) c2213511BdS.LIZ).size());
                throw new SimpleExpressException(StringBuilderCache.release(sb3), null);
            }
        }
        C2211221BZl c2211221BZl = new C2211221BZl();
        Iterator<T> it4 = c952803hD.LIZ.iterator();
        while (it4.hasNext()) {
            ((InterfaceC2211171BZg) it4.next()).LIZ(c2211221BZl, context);
        }
        if (((LinkedList) c2211221BZl.LIZ).size() == 1) {
            Object objPeek = ((LinkedList) c2211221BZl.LIZ).peek();
            Intrinsics.checkNotNullExpressionValue(objPeek, "peek(...)");
            return objPeek;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("express execute failed, stack size is ");
        sb4.append(((LinkedList) c2211221BZl.LIZ).size());
        throw new SimpleExpressException(StringBuilderCache.release(sb4), null);
    }
}
