package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSearchBtn;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10U1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10U1 {
    public final C10TZ LIZ;
    public final Keva LIZIZ;
    public boolean LIZJ;
    public C10XR LIZLLL;
    public final RunnableC19295210Tz LJ;

    public final C0XVK LIZIZ() {
        MoleSearchBtn moleSearchBtn;
        MoleSearchBtn moleSearchBtn2;
        C10TZ c10tz = this.LIZ;
        if (c10tz.a) {
            PandaMoles pandaMoles = (PandaMoles) c10tz.LIZLLL(C854920XYx.class);
            if (pandaMoles != null && (moleSearchBtn2 = (MoleSearchBtn) pandaMoles.LJJLJLI(MoleSearchBtn.class)) != null) {
                return moleSearchBtn2.e;
            }
            return null;
        }
        PandaMoles pandaMoles2 = (PandaMoles) c10tz.LIZLLL(PandaUserMoles.class);
        if (pandaMoles2 != null && (moleSearchBtn = (MoleSearchBtn) pandaMoles2.LJJLJLI(MoleSearchBtn.class)) != null) {
            return moleSearchBtn.e;
        }
        return null;
    }

    public C10U1(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZIZ = Keva.getRepo("keva_repo_profile_component");
        this.LIZJ = true;
        this.LJ = new RunnableC19295210Tz(this);
    }

    public final void LIZ(boolean z) {
        C10XR c10xr = this.LIZLLL;
        if (c10xr != null) {
            if (z) {
                Intrinsics.checkNotNull(c10xr);
                c10xr.LIZLLL();
            } else {
                Intrinsics.checkNotNull(c10xr);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
            }
            this.LIZLLL = null;
        }
    }
}
