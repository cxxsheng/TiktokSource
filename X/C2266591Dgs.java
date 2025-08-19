package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.livesdk.impl.liveentrance.liveminimize.LiveMinimizeService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Dgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266591Dgs {
    public C1228120hxH LIZ = new C1228120hxH();
    public final InterfaceC278830Apa LIZIZ;

    public C2266591Dgs() {
        C927800a8t c927800a8t = C927800a8t.b;
        this.LIZIZ = (InterfaceC278830Apa) C927800a8t.b.LIZ(LiveMinimizeService.class);
    }

    public static void LIZJ(C2266651Dgy c2266651Dgy) {
        if (c2266651Dgy.LIZLLL() != null) {
            long longExtra = c2266651Dgy.LIZLLL().getLongExtra("current_room_id", 0L);
            boolean booleanExtra = c2266651Dgy.LIZLLL().getBooleanExtra("has_page_slide", false);
            if (longExtra > 0 && booleanExtra) {
                LiveHostOuterService.LJ().LJJJJJ(longExtra);
            }
        }
    }

    public static boolean LIZIZ(C1161304Zk c1161304Zk, C2266651Dgy c2266651Dgy) {
        InterfaceC282640Avj interfaceC282640Avj;
        if (c2266651Dgy.LJFF != null && (interfaceC282640Avj = ((C1161404Zl) c1161304Zk).LJIJJLI) != null && interfaceC282640Avj.getRealAction().getCurrentFragment() != null) {
            return interfaceC282640Avj.getRealAction().getCurrentFragment().getRealAction().isSmoothLeaveDoubleRenderSurface();
        }
        return false;
    }

    public final void LIZLLL(Activity activity, final Runnable runnable) {
        if (this.LIZ == null) {
            this.LIZ = new C1228120hxH();
        }
        C1228100hxF.LIZ(activity, this.LIZ);
        if (this.LIZ.LIZ) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FinishAnimationBusiness_waitToFinish_handler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.1DhJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.LIZ.LIZ) {
                    runnable.run();
                } else {
                    transmitHandler2.postDelayed(this, 50L);
                }
            }
        }, 50L);
    }

    public static void LIZ(C1161304Zk c1161304Zk, C2266651Dgy c2266651Dgy, boolean z) {
        if (c1161304Zk.LJFF() != null && TextUtils.equals("alpha", c1161304Zk.LJFF().getString("animationType", ""))) {
            c1161304Zk.LJIIJJI.overridePendingTransition(R.anim.__res_0x7f01029e, R.anim.__res_0x7f01029f);
            C2266571Dgq.LIZ(c1161304Zk, c2266651Dgy);
            return;
        }
        if (c1161304Zk.LJIIIZ.booleanValue() && z) {
            c1161304Zk.LJIIJJI.overridePendingTransition(0, 0);
            C2266571Dgq.LIZ(c1161304Zk, c2266651Dgy);
            return;
        }
        C04L4 c04l4 = C04L4.LIZ;
        int iLIZLLL = c04l4.getValue().LIZLLL();
        if (iLIZLLL > 0 && c04l4.getValue().LJFF().contains(c1161304Zk.LJFF)) {
            if (iLIZLLL == 1) {
                c1161304Zk.LJIIJJI.overridePendingTransition(0, 0);
            } else if (iLIZLLL == 2) {
                c1161304Zk.LJIIJJI.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
            C2266571Dgq.LIZ(c1161304Zk, c2266651Dgy);
            return;
        }
        C2266571Dgq.LIZ(c1161304Zk, c2266651Dgy);
    }
}
