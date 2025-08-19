package X;

import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZVZ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZVZ {
    public static boolean LIZ(String str) {
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
