package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.10dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19331710dM implements InterfaceC19321910bm {
    public static final C19331710dM LIZ = new C19331710dM();

    @Override // X.InterfaceC19321910bm
    public final boolean LJI() {
        return C19332110dQ.LIZIZ;
    }

    @Override // X.InterfaceC19321910bm
    public final boolean LIZIZ() {
        return C19331110dG.LIZ();
    }

    @Override // X.InterfaceC19321910bm
    public final boolean LIZLLL() {
        return C108M.LIZ();
    }

    @Override // X.InterfaceC19321910bm
    public final boolean LJFF() {
        return C01B8.LIZ();
    }

    @Override // X.InterfaceC19321910bm
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "homepage_familiar_find_friends_red_dot", 31744, false);
    }

    @Override // X.InterfaceC19321910bm
    public final boolean LIZJ() {
        return ABManager.getInstance().getBooleanValue(true, "fans_notice_screen_adapt_enable", 31744, false);
    }

    @Override // X.InterfaceC19321910bm
    public final boolean LJ() {
        return ABManager.getInstance().getBooleanValue(true, "msg_interaction_btn_down_grade", 31744, true);
    }
}
