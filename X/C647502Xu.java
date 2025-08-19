package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Stack;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.02Xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C647502Xu {
    public static String LIZ(String str) {
        Character ch;
        Intrinsics.checkNotNullParameter(str, "str");
        Stack stack = new Stack();
        int length = str.length();
        String strRelease = "";
        boolean z = false;
        for (int i = 0; i < length; i++) {
            if (z) {
                z = false;
            } else {
                char cCharAt = str.charAt(i);
                if (cCharAt != '&') {
                    if (cCharAt == '|') {
                        while (true) {
                            if (stack.isEmpty()) {
                                stack.push(Character.valueOf(cCharAt));
                                break;
                            }
                            Character ch2 = (Character) stack.pop();
                            if (ch2 != null && ch2.charValue() == '(') {
                                stack.push(ch2);
                                stack.push(Character.valueOf(cCharAt));
                                break;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(ch2);
                            strRelease = StringBuilderCache.release(sb);
                        }
                    } else if (cCharAt != '(') {
                        if (cCharAt != ')') {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(cCharAt);
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            while (!stack.empty() && ((ch = (Character) stack.pop()) == null || ch.charValue() != '(')) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(strRelease);
                                sb3.append(ch);
                                strRelease = StringBuilderCache.release(sb3);
                            }
                        }
                    } else {
                        stack.push(Character.valueOf(cCharAt));
                    }
                } else {
                    while (!stack.isEmpty()) {
                        Character ch3 = (Character) stack.peek();
                        if (ch3 != null && (ch3.charValue() == '(' || ch3.charValue() == '|')) {
                            stack.push(Character.valueOf(cCharAt));
                            break;
                        }
                        stack.pop();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append(ch3);
                        strRelease = StringBuilderCache.release(sb4);
                    }
                    stack.push(Character.valueOf(cCharAt));
                }
                z = true;
            }
        }
        while (!stack.empty()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append(stack.pop());
            strRelease = StringBuilderCache.release(sb5);
        }
        return new Regex("\\s").replace(strRelease, "");
    }

    public static boolean LIZIZ(String suffix, Function1 call) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(call, "call");
        Stack stack = new Stack();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            int length = suffix.length();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                char cCharAt = suffix.charAt(i);
                if (cCharAt != '&') {
                    if (cCharAt != '|') {
                        stack.push(String.valueOf(cCharAt));
                    } else {
                        String str = (String) stack.pop();
                        String str2 = (String) stack.pop();
                        if (linkedHashMap.containsKey(str)) {
                            if (linkedHashMap.containsKey(str2)) {
                                Object obj = linkedHashMap.get(str);
                                Boolean bool = Boolean.TRUE;
                                boolean zAreEqual = Intrinsics.areEqual(obj, bool);
                                boolean zAreEqual2 = Intrinsics.areEqual(linkedHashMap.get(str2), bool);
                                new StringBuilder();
                                String strC = O.C(str, "or", str2);
                                if (!zAreEqual && !zAreEqual2) {
                                    z = false;
                                }
                                linkedHashMap.put(strC, Boolean.valueOf(z));
                            } else {
                                boolean zAreEqual3 = Intrinsics.areEqual(linkedHashMap.get(str), Boolean.TRUE);
                                if (zAreEqual3) {
                                    Boolean boolValueOf = Boolean.valueOf(zAreEqual3);
                                    new StringBuilder();
                                    linkedHashMap.put(O.C(str, "or", str2), boolValueOf);
                                } else {
                                    Intrinsics.checkNotNull(str2);
                                    boolean zBooleanValue = ((Boolean) call.invoke(str2)).booleanValue();
                                    new StringBuilder();
                                    String strC2 = O.C(str, "or", str2);
                                    if (!zBooleanValue) {
                                        z = false;
                                    }
                                    linkedHashMap.put(strC2, Boolean.valueOf(z));
                                    linkedHashMap.put(str2, Boolean.valueOf(zBooleanValue));
                                }
                            }
                        } else if (linkedHashMap.containsKey(str2)) {
                            if (linkedHashMap.containsKey(str)) {
                                Object obj2 = linkedHashMap.get(str);
                                Boolean bool2 = Boolean.TRUE;
                                boolean zAreEqual4 = Intrinsics.areEqual(obj2, bool2);
                                boolean zAreEqual5 = Intrinsics.areEqual(linkedHashMap.get(str2), bool2);
                                new StringBuilder();
                                String strC3 = O.C(str, "or", str2);
                                if (!zAreEqual4 && !zAreEqual5) {
                                    z = false;
                                }
                                linkedHashMap.put(strC3, Boolean.valueOf(z));
                            } else {
                                boolean zAreEqual6 = Intrinsics.areEqual(linkedHashMap.get(str2), Boolean.TRUE);
                                if (zAreEqual6) {
                                    Boolean boolValueOf2 = Boolean.valueOf(zAreEqual6);
                                    new StringBuilder();
                                    linkedHashMap.put(O.C(str, "or", str2), boolValueOf2);
                                } else {
                                    Intrinsics.checkNotNull(str);
                                    boolean zBooleanValue2 = ((Boolean) call.invoke(str)).booleanValue();
                                    new StringBuilder();
                                    String strC4 = O.C(str, "or", str2);
                                    if (!zBooleanValue2) {
                                        z = false;
                                    }
                                    linkedHashMap.put(strC4, Boolean.valueOf(z));
                                    linkedHashMap.put(str, Boolean.valueOf(zBooleanValue2));
                                }
                            }
                        } else {
                            Intrinsics.checkNotNull(str);
                            boolean zBooleanValue3 = ((Boolean) call.invoke(str)).booleanValue();
                            linkedHashMap.put(str, Boolean.valueOf(zBooleanValue3));
                            if (zBooleanValue3) {
                                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
                                new StringBuilder();
                                linkedHashMap.put(O.C(str, "or", str2), boolValueOf3);
                            } else {
                                Intrinsics.checkNotNull(str2);
                                boolean zBooleanValue4 = ((Boolean) call.invoke(str2)).booleanValue();
                                new StringBuilder();
                                String strC5 = O.C(str, "or", str2);
                                if (!zBooleanValue4) {
                                    z = false;
                                }
                                linkedHashMap.put(strC5, Boolean.valueOf(z));
                                linkedHashMap.put(str2, Boolean.valueOf(zBooleanValue4));
                            }
                        }
                        new StringBuilder();
                        stack.push(O.C(str, "or", str2));
                    }
                } else {
                    String str3 = (String) stack.pop();
                    String str4 = (String) stack.pop();
                    if (linkedHashMap.containsKey(str3)) {
                        if (linkedHashMap.containsKey(str4)) {
                            Object obj3 = linkedHashMap.get(str3);
                            Boolean bool3 = Boolean.TRUE;
                            boolean zAreEqual7 = Intrinsics.areEqual(obj3, bool3);
                            boolean zAreEqual8 = Intrinsics.areEqual(linkedHashMap.get(str4), bool3);
                            new StringBuilder();
                            String strC6 = O.C(str3, "and", str4);
                            if (!zAreEqual7 || !zAreEqual8) {
                                z = false;
                            }
                            linkedHashMap.put(strC6, Boolean.valueOf(z));
                        } else {
                            boolean zAreEqual9 = Intrinsics.areEqual(linkedHashMap.get(str3), Boolean.TRUE);
                            if (zAreEqual9) {
                                Intrinsics.checkNotNull(str4);
                                boolean zBooleanValue5 = ((Boolean) call.invoke(str4)).booleanValue();
                                new StringBuilder();
                                String strC7 = O.C(str3, "and", str4);
                                if (!zBooleanValue5) {
                                    z = false;
                                }
                                linkedHashMap.put(strC7, Boolean.valueOf(z));
                                linkedHashMap.put(str4, Boolean.valueOf(zBooleanValue5));
                            } else {
                                Boolean boolValueOf4 = Boolean.valueOf(zAreEqual9);
                                new StringBuilder();
                                linkedHashMap.put(O.C(str3, "and", str4), boolValueOf4);
                            }
                        }
                    } else if (linkedHashMap.containsKey(str4)) {
                        if (linkedHashMap.containsKey(str3)) {
                            Object obj4 = linkedHashMap.get(str3);
                            Boolean bool4 = Boolean.TRUE;
                            boolean zAreEqual10 = Intrinsics.areEqual(obj4, bool4);
                            boolean zAreEqual11 = Intrinsics.areEqual(linkedHashMap.get(str4), bool4);
                            new StringBuilder();
                            String strC8 = O.C(str3, "and", str4);
                            if (!zAreEqual10 || !zAreEqual11) {
                                z = false;
                            }
                            linkedHashMap.put(strC8, Boolean.valueOf(z));
                        } else {
                            boolean zAreEqual12 = Intrinsics.areEqual(linkedHashMap.get(str4), Boolean.TRUE);
                            if (zAreEqual12) {
                                Intrinsics.checkNotNull(str3);
                                boolean zBooleanValue6 = ((Boolean) call.invoke(str3)).booleanValue();
                                new StringBuilder();
                                String strC9 = O.C(str3, "and", str4);
                                if (!zBooleanValue6) {
                                    z = false;
                                }
                                linkedHashMap.put(strC9, Boolean.valueOf(z));
                                linkedHashMap.put(str3, Boolean.valueOf(zBooleanValue6));
                            } else {
                                Boolean boolValueOf5 = Boolean.valueOf(zAreEqual12);
                                new StringBuilder();
                                linkedHashMap.put(O.C(str3, "and", str4), boolValueOf5);
                            }
                        }
                    } else {
                        Intrinsics.checkNotNull(str3);
                        boolean zBooleanValue7 = ((Boolean) call.invoke(str3)).booleanValue();
                        linkedHashMap.put(str3, Boolean.valueOf(zBooleanValue7));
                        if (zBooleanValue7) {
                            Intrinsics.checkNotNull(str4);
                            boolean zBooleanValue8 = ((Boolean) call.invoke(str4)).booleanValue();
                            new StringBuilder();
                            String strC10 = O.C(str3, "and", str4);
                            if (!zBooleanValue8) {
                                z = false;
                            }
                            linkedHashMap.put(strC10, Boolean.valueOf(z));
                            linkedHashMap.put(str4, Boolean.valueOf(zBooleanValue8));
                        } else {
                            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue7);
                            new StringBuilder();
                            linkedHashMap.put(O.C(str3, "and", str4), boolValueOf6);
                        }
                    }
                    new StringBuilder();
                    stack.push(O.C(str3, "and", str4));
                }
                i++;
            }
            if (stack.empty() || stack.size() > 1) {
                return false;
            }
            String str5 = (String) stack.pop();
            if (linkedHashMap.containsKey(str5)) {
                return Intrinsics.areEqual(linkedHashMap.get(str5), Boolean.TRUE);
            }
            Intrinsics.checkNotNull(str5);
            return ((Boolean) call.invoke(str5)).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.log1.log59", "hexp", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
