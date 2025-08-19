package X;

import kotlin.text.Regex;

/* renamed from: X.11Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19531611Mx implements InterfaceC19531511Mw {
    @Override // X.InterfaceC19531511Mw
    public final boolean LIZ(String str, String str2) {
        if (str == null || str2 == null || !new Regex(str2).matches(str)) {
            return false;
        }
        return true;
    }
}
