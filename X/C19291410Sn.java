package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19291410Sn extends AbstractC19291510So implements InterfaceC19292010St {
    public final UserPandaFragment c;

    public final void LIZJ() {
        if (this.b == null && C19295510Uc.LIZIZ(this.c)) {
            PandaLog.LIZLLL("UserProPageAbiImpl", "postRunnable() create handler util");
            C19291610Sp c19291610Sp = new C19291610Sp();
            this.b = c19291610Sp;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ProfileHandlerUtil_init_handler");
            c19291610Sp.LIZ = transmitHandler;
        }
    }

    public final void LIZLLL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZJ();
        C19291610Sp c19291610Sp = this.b;
        if (c19291610Sp != null) {
            if (c19291610Sp.LIZJ) {
                runnable.run();
            } else {
                ((ArrayList) c19291610Sp.LIZIZ).add(runnable);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19291410Sn(UserPandaFragment userPandaFragment, C10TZ pandaZoo) {
        super(pandaZoo);
        Intrinsics.checkNotNullParameter(userPandaFragment, "userPandaFragment");
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.c = userPandaFragment;
    }

    @Override // X.InterfaceC19292010St
    public final void gC(int i, boolean z) {
        C10UV c10uv;
        AbstractC19287710Rc abstractC19287710RcLJII;
        ProfileTabManager profileTabManagerLJIILJJIL = this.a.LJIILJJIL();
        if (profileTabManagerLJIILJJIL != null && (c10uv = profileTabManagerLJIILJJIL.LJIIL) != null && c10uv.ay()) {
            C10TZ c10tz = this.a;
            c10tz.getClass();
            PandaMoles pandaMoles = (PandaMoles) c10tz.LIZLLL(PandaUserMoles.class);
            if (pandaMoles != null) {
                ProfileTabManager profileTabManagerLJIILJJIL2 = c10tz.LJIILJJIL();
                if (profileTabManagerLJIILJJIL2 != null) {
                    abstractC19287710RcLJII = profileTabManagerLJIILJJIL2.LJII(Integer.valueOf(i));
                } else {
                    abstractC19287710RcLJII = null;
                }
                MoleQuickTop moleQuickTop = (MoleQuickTop) pandaMoles.LJJLJLI(MoleQuickTop.class);
                if (moleQuickTop != null) {
                    moleQuickTop.LJJI(abstractC19287710RcLJII, z);
                }
            }
        }
    }

    @Override // X.InterfaceC19292010St
    public final void y4(int i, boolean z) {
        AbstractC19287710Rc abstractC19287710RcLJII;
        C10TZ c10tz = this.a;
        c10tz.getClass();
        PandaMoles pandaMoles = (PandaMoles) c10tz.LIZLLL(PandaUserMoles.class);
        if (pandaMoles != null) {
            ProfileTabManager profileTabManagerLJIILJJIL = c10tz.LJIILJJIL();
            if (profileTabManagerLJIILJJIL != null) {
                abstractC19287710RcLJII = profileTabManagerLJIILJJIL.LJII(Integer.valueOf(i));
            } else {
                abstractC19287710RcLJII = null;
            }
            MoleQuickTop moleQuickTop = (MoleQuickTop) pandaMoles.LJJLJLI(MoleQuickTop.class);
            if (moleQuickTop != null) {
                moleQuickTop.LJIJJ(abstractC19287710RcLJII, z);
            }
        }
    }
}
