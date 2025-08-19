package X;

import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902200ZKt {
    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
