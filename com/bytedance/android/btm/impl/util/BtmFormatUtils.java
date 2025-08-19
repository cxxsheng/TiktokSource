package com.bytedance.android.btm.impl.util;

import X.C1F0X;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class BtmFormatUtils {
    public static final Regex LIZ = new Regex("_[ikl][${index}0-9]*");

    public static String LJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        String strLJI = LJI(str);
        if (Intrinsics.areEqual(strLJI, LJI("a0.b0.c0.d0"))) {
            return null;
        }
        return strLJI;
    }

    public static String LJII(String str) {
        String strLJI = LJI(str);
        if (strLJI != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJI, new String[]{"_i"}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                return (String) listSplit$default.get(0);
            }
            return strLJI;
        }
        return null;
    }

    public static String LIZIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(".");
        sb.append((String) listSplit$default.get(1));
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(".");
        sb.append((String) listSplit$default.get(1));
        sb.append(".c0.d0");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "aUnknown.", false, 2, null)) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > 1 && ((String) listSplit$default.get(1)).length() > 1) {
            String str2 = (String) listSplit$default.get(1);
            if (str2 != null) {
                String strSubstring = str2.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                return strSubstring;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        return "error";
    }

    public static String LJI(String str) {
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 4) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(".");
        sb.append((String) listSplit$default.get(1));
        sb.append(".");
        sb.append((String) listSplit$default.get(2));
        sb.append(".");
        sb.append((String) listSplit$default.get(3));
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        String strRelease = str;
        ALogger.INSTANCE.btmUtilsAsync("BtmFormatUtil_format", new ALambdaS137S1000000_50(strRelease, 43));
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 5) {
            return strRelease;
        }
        if (listSplit$default.size() >= 2) {
            if (listSplit$default.size() == 2 && StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "a", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(".c0");
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(".d0");
                strRelease = StringBuilderCache.release(sb2);
            } else if (listSplit$default.size() == 3 && StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "a", false, 2, null)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(".d0");
                strRelease = StringBuilderCache.release(sb3);
            } else if ((listSplit$default.size() != 4 || !StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "a", false, 2, null)) && StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "c", false, 2, null)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(BtmHostDependManager.INSTANCE.getDefaultA());
                sb4.append(".b0.");
                sb4.append(strRelease);
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(".e");
        AtomicLong atomicLong = C1F0X.LIZ;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        sb6.append(string);
        sb5.append(StringBuilderCache.release(sb6));
        return StringBuilderCache.release(sb5);
    }

    public static boolean LJFF(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
        listSplit$default.size();
        if (listSplit$default2.size() == 1 && StringsKt__StringsJVMKt.startsWith$default(str2, "b", false, 2, null)) {
            return Intrinsics.areEqual(listSplit$default.get(1), listSplit$default2.get(0));
        }
        return Intrinsics.areEqual(listSplit$default.get(1), listSplit$default2.get(1));
    }
}
