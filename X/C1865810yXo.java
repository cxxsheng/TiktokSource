package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0yXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865810yXo implements InterfaceC20414714ne {
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // X.InterfaceC20414714ne
    public final void LIZ(boolean z) {
    }

    public C1865810yXo() {
        C1730050v0q.LIZ().getClass();
        C20433614qh.LJIJ().W2(this);
    }

    public static void LIZIZ() {
        IMLog iMLog = IMLog.LIZ;
        if (C1754050vdY.LJ().LIZ.getBoolean("has_unread_prompt", false)) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("mark_read_prompt_time", System.currentTimeMillis());
        }
        C1754050vdY.LJ().LIZ.storeBoolean("has_unread_prompt", false);
    }
}
