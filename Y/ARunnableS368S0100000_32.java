package Y;

import X.AbstractC1589960rMt;
import X.C04VW;
import X.C1583240rC3;
import X.C1589580rMH;
import X.C1610840ruZ;
import X.C1610850rua;
import X.C1610870ruc;
import X.C1610890rue;
import X.C1611790rw6;
import X.C1638730sdY;
import X.C1640370sgC;
import X.C1645650soi;
import X.C21223317um;
import X.C2536909q8;
import X.InterfaceC1611690rvw;
import X.InterfaceC1639980sfZ;
import X.InterfaceC1640390sgE;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.fresco.TagCompat;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTopTipView;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.interactivity.comment.LiveInputDialogFragment;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.LiveMessageLoaderTip;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes27.dex */
public class ARunnableS368S0100000_32 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$15(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        PkTopTipView.setData$lambda$2$lambda$1((PkTopTipView) aRunnableS368S0100000_32.l0);
    }

    public static final void run$16(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        PkTopTipView.setPeakPeriodTip$lambda$16((PkTopTipView) aRunnableS368S0100000_32.l0);
    }

    public static final void run$2(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((SimpleInputDialogFragment) aRunnableS368S0100000_32.l0).lambda$onResume$2();
    }

    public static final void run$3(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((LiveToolbarWidget) aRunnableS368S0100000_32.l0).lambda$doWithRoomEnter$4();
    }

    public static final void run$5(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((LiveInputDialogFragment) aRunnableS368S0100000_32.l0).lambda$onResume$2();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((InterfaceC1611690rvw) aRunnableS368S0100000_32.l0).onFailed();
    }

    public static final void run$14(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((PlatformMessageHelper) aRunnableS368S0100000_32.l0).onMessageFinish();
    }

    public static final void run$1(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((InterfaceC1611690rvw) aRunnableS368S0100000_32.l0).onSuccess(null);
    }

    public static final void run$7(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        LiveMessageLoaderTip liveMessageLoaderTip = ((TextMessageWidget) aRunnableS368S0100000_32.l0).K;
        if (liveMessageLoaderTip != null) {
            liveMessageLoaderTip.setVisibility(8);
        }
    }

    public static final void run$8(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        ((C1611790rw6) aRunnableS368S0100000_32.l0).a.LJIILJJIL(false);
    }

    public static final void run$10(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        C1610840ruZ c1610840ruZ = (C1610840ruZ) aRunnableS368S0100000_32.l0;
        c1610840ruZ.Ig((C2536909q8) TagCompat.LIZ(c1610840ruZ.b, String.valueOf(R.id.ao2)));
    }

    public static final void run$11(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        C1610850rua c1610850rua = (C1610850rua) aRunnableS368S0100000_32.l0;
        if (c1610850rua.a.isViewValid()) {
            c1610850rua.a.h.start();
        }
    }

    public static final void run$12(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        C1610890rue c1610890rue = (C1610890rue) aRunnableS368S0100000_32.l0;
        if (c1610890rue.a.a.isViewValid()) {
            c1610890rue.a.a.h.start();
        }
    }

    public static final void run$13(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        C1610840ruZ c1610840ruZ = ((C1610870ruc) aRunnableS368S0100000_32.l0).LIZ;
        c1610840ruZ.Ig((C2536909q8) TagCompat.LIZ(c1610840ruZ.b, String.valueOf(R.id.ao2)));
    }

    public static final void run$6(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        C1583240rC3 c1583240rC3 = (C1583240rC3) aRunnableS368S0100000_32.l0;
        c1583240rC3.a.dismissInputDialog();
        c1583240rC3.a.updateInput("");
    }

    public static final void run$9(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        C1638730sdY c1638730sdY = (C1638730sdY) aRunnableS368S0100000_32.l0;
        IGiftMessage iGiftMessageLJIILLIIL = c1638730sdY.LIZ.LJIILLIIL();
        long totalMoney = c1638730sdY.LIZ.getTotalMoney();
        long totalCount = c1638730sdY.LIZ.getTotalCount();
        NormalGiftMessage normalGiftMessage = c1638730sdY.LIZ;
        C1645650soi.LJJIJIIJIL(iGiftMessageLJIILLIIL, totalMoney, totalCount, normalGiftMessage.h, normalGiftMessage, false);
    }

    public static final void run$17(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        boolean z;
        C04VW c04vw;
        C1589580rMH c1589580rMH = (C1589580rMH) aRunnableS368S0100000_32.l0;
        if (c1589580rMH.l >= C1589580rMH.T) {
            z = true;
        } else {
            z = false;
        }
        if (c1589580rMH.n != z) {
            c1589580rMH.LJJLJLI(Boolean.valueOf(z), null, null, null);
        }
        c1589580rMH.n = z;
        c1589580rMH.f3471m = Math.max(c1589580rMH.f3471m, c1589580rMH.l);
        c1589580rMH.l = 0;
        AbstractC1589960rMt abstractC1589960rMt = c1589580rMH.y;
        boolean z2 = c1589580rMH.n;
        if ((abstractC1589960rMt instanceof C04VW) && (c04vw = (C04VW) abstractC1589960rMt) != null) {
            c04vw.LIZJ = z2;
        }
        c1589580rMH.e.LJIIJ = z2;
    }

    public static final void run$4(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        VideoGiftView videoGiftView = (VideoGiftView) aRunnableS368S0100000_32.l0;
        if (videoGiftView.u != 0 && videoGiftView.f6510t != 0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) videoGiftView.a.getLayoutParams();
            layoutParams.width = videoGiftView.f6510t;
            layoutParams.height = videoGiftView.u;
            layoutParams.gravity = 8388659;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoGiftView.a, layoutParams);
        }
    }

    public static final void run$18(ARunnableS368S0100000_32 aRunnableS368S0100000_32) {
        boolean zLIZ;
        C1640370sgC c1640370sgC = (C1640370sgC) aRunnableS368S0100000_32.l0;
        InterfaceC1639980sfZ interfaceC1639980sfZ = c1640370sgC.LJI;
        boolean z = false;
        if (interfaceC1639980sfZ != null) {
            zLIZ = interfaceC1639980sfZ.LIZ();
        } else {
            zLIZ = false;
        }
        InterfaceC1640390sgE interfaceC1640390sgE = c1640370sgC.LJFF;
        if (interfaceC1640390sgE != null && interfaceC1640390sgE.isPlaying()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timer start :message = ");
        sb.append(zLIZ);
        sb.append(", media-playing = ");
        sb.append(z);
        sb.append(", playEnd = ");
        sb.append(c1640370sgC.LJIIIIZZ);
        C21223317um.LIZ("GiftCtlManager", StringBuilderCache.release(sb));
        if (!zLIZ && !z && c1640370sgC.LJIIIIZZ) {
            c1640370sgC.LIZ();
        } else {
            c1640370sgC.LIZJ();
        }
    }

    public ARunnableS368S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
