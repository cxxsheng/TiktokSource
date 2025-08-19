package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241621Chh {
    public static final void LIZ(C2241741Cht c2241741Cht) {
        String str;
        Intrinsics.checkNotNullParameter(c2241741Cht, "<this>");
        Boolean bool = (Boolean) C0B0K.a.LIZ("push");
        if (bool != null && bool.booleanValue()) {
            str = "click_push";
        } else {
            str = "click_tab";
        }
        c2241741Cht.LIZIZ("message_enter_method", str);
    }
}
