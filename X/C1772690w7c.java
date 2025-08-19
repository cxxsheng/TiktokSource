package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0w7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772690w7c {
    @JvmStatic
    public static final boolean LIZ() {
        if (C1795780wir.LIZ().getAccountService().isTeenModeOn() || C1795780wir.LIZ().getAccountService().isGuestMode() || !C1795780wir.LIZ().getAccountService().isUserAgreePrivacyPolicy()) {
            return false;
        }
        return true;
    }
}
