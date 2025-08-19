package X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.livenoticesticker.controler.LiveNoticeStickerController;
import com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0RkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC708870RkY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0RG2 a;

    public RunnableC708870RkY(C0RG2 c0rg2) {
        this.a = c0rg2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveNoticeStickerLayout liveNoticeStickerLayout;
        float fLIZ;
        float fLIZ2;
        RectF mBorderRect;
        RectF mBorderRect2;
        C743860Szt c743860Szt = this.a.LLJJJ().i;
        if (c743860Szt != null && c743860Szt.b != null) {
            final LiveNoticeStickerController liveNoticeStickerControllerLLJJJ = this.a.LLJJJ();
            if (liveNoticeStickerControllerLLJJJ.f11077m != null) {
                liveNoticeStickerControllerLLJJJ.LIZLLL();
                return;
            }
            LiveNoticeStickerLayout liveNoticeStickerLayout2 = liveNoticeStickerControllerLLJJJ.n;
            if (liveNoticeStickerLayout2 != null) {
                C743860Szt c743860Szt2 = liveNoticeStickerControllerLLJJJ.i;
                if (c743860Szt2 != null && (mBorderRect2 = c743860Szt2.getMBorderRect()) != null) {
                    fLIZ = mBorderRect2.left;
                } else {
                    fLIZ = 0 + C05BW.LIZ(24.0f);
                }
                C743860Szt c743860Szt3 = liveNoticeStickerControllerLLJJJ.i;
                if (c743860Szt3 != null && (mBorderRect = c743860Szt3.getMBorderRect()) != null) {
                    fLIZ2 = mBorderRect.bottom;
                } else {
                    fLIZ2 = 0 - C05BW.LIZ(81.0f);
                }
                liveNoticeStickerLayout2.z = Float.valueOf(fLIZ);
                liveNoticeStickerLayout2.A = Float.valueOf(fLIZ2);
            }
            FrameLayout frameLayout = liveNoticeStickerControllerLLJJJ.a;
            if (frameLayout != null && (liveNoticeStickerLayout = liveNoticeStickerControllerLLJJJ.n) != null) {
                float height = frameLayout.getHeight();
                float top = frameLayout.getTop();
                PointF pointF = liveNoticeStickerLayout.q;
                pointF.x = height;
                pointF.y = top;
            }
            LiveNoticeStickerLayout liveNoticeStickerLayout3 = liveNoticeStickerControllerLLJJJ.n;
            if (liveNoticeStickerLayout3 == null) {
                return;
            }
            TimonTransmit.android_view_View_post(liveNoticeStickerLayout3, new Runnable() { // from class: X.0Szb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveNoticeStickerLayout liveNoticeStickerLayout4 = liveNoticeStickerControllerLLJJJ.n;
                    if (liveNoticeStickerLayout4 != null) {
                        liveNoticeStickerLayout4.LJIIJ(null, new C743580SzR(0.0f, 0.0f, 63));
                    }
                }
            });
            return;
        }
        C0RG2 c0rg2 = this.a;
        c0rg2.getClass();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(c0rg2);
        QmiHandler.setName2(handlerC285110Azi, "EditLiveNoticeStickerScene_showEditLiveNoticeLayout");
        handlerC285110Azi.postDelayed(new RunnableC708870RkY(c0rg2), 300L);
    }
}
