package X;

import android.text.TextUtils;

/* renamed from: X.0WYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829230WYc implements InterfaceC194781112i {
    public static final C829230WYc LIZ = new C829230WYc();
    public static String LIZIZ = "";

    @Override // X.InterfaceC194781112i
    public final void LIZ() {
    }

    @Override // X.InterfaceC194781112i
    public final String LIZIZ() {
        return "homepage_friends_tab_friends_list";
    }

    @Override // X.InterfaceC194781112i
    public final void LIZJ() {
    }

    @Override // X.InterfaceC194781112i
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC194781112i
    public final int LJ() {
        return 21;
    }

    @Override // X.InterfaceC194781112i
    public final boolean LJFF() {
        return false;
    }

    @Override // X.InterfaceC194781112i
    public final boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC194781112i
    public final String LJI() {
        if (TextUtils.isEmpty(LIZIZ)) {
            return "personal_homepage";
        }
        return LIZIZ;
    }
}
