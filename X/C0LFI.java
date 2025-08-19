package X;

import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0LFI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFI {
    public static int LIZ(String str) {
        if (str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "video/", false, 2, null)) {
                return 2;
            }
            if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "image/", false, 2, null)) {
                return 1;
            }
            return 3;
        }
        return 3;
    }
}
