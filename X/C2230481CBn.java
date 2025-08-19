package X;

import android.os.Message;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.video.view.widget.RotateImageView;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.1CBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230481CBn extends C1CAT implements InterfaceC1234320i7H {
    public C2230491CBo b;
    public final HandlerC1234310i7G c;

    @Override // X.C1CAT
    public final int LJ() {
        return 207;
    }

    public C2230481CBn() {
        HandlerC1234310i7G handlerC1234310i7G = new HandlerC1234310i7G(this);
        QmiHandler.setName2(handlerC1234310i7G, "VideoLoadingPlugin_<init>_mHandler");
        this.c = handlerC1234310i7G;
    }

    @Override // X.InterfaceC1234320i7H
    public final void handleMsg(Message message) {
        if (message.what == 2001) {
            LJIIIZ(true);
        }
    }

    public final void LJIIIZ(boolean z) {
        C2230491CBo c2230491CBo = this.b;
        int i = 0;
        if (c2230491CBo != null) {
            AppBrandLogger.d("tmg_VideoLoadingLayout", "showLoading ", Boolean.valueOf(z));
            C496360JRv.LJIJJ(c2230491CBo.LIZJ, 4);
            if (z) {
                C496360JRv.LJIJJ(c2230491CBo.LIZ, 0);
                RotateImageView rotateImageView = c2230491CBo.LIZ;
                if (rotateImageView != null && !rotateImageView.b.isStarted()) {
                    rotateImageView.b.setRepeatCount(-1);
                    rotateImageView.b.setDuration(rotateImageView.a);
                    rotateImageView.b.setRepeatMode(1);
                    rotateImageView.b.setInterpolator(new LinearInterpolator());
                    rotateImageView.b.start();
                }
            } else {
                C496360JRv.LJIJJ(c2230491CBo.LIZ, 4);
                RotateImageView rotateImageView2 = c2230491CBo.LIZ;
                if (rotateImageView2 != null) {
                    rotateImageView2.b.cancel();
                }
            }
            View view = c2230491CBo.LIZIZ;
            if (!z) {
                i = 4;
            }
            C496360JRv.LJIJJ(view, i);
        }
    }

    public final void LJIIJ(boolean z) {
        int i;
        int i2;
        C2230491CBo c2230491CBo = this.b;
        boolean zIsAvailable = true;
        int i3 = 0;
        if (c2230491CBo != null) {
            boolean zLJFF = LJFF();
            AppBrandLogger.d("tmg_VideoLoadingLayout", "showRetry ", Boolean.valueOf(z));
            View view = c2230491CBo.LIZJ;
            if (view != null) {
                zIsAvailable = NetStateManager.getLatestNetworkType(view.getContext()).isAvailable();
            }
            if (z) {
                c2230491CBo.LJII = zIsAvailable;
            }
            c2230491CBo.LIZJ(zLJFF);
            C496360JRv.LJIJJ(c2230491CBo.LIZ, 4);
            View view2 = c2230491CBo.LIZJ;
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            C496360JRv.LJIJJ(view2, i);
            TextView textView = c2230491CBo.LJ;
            if (c2230491CBo.LIZJ.getVisibility() == 0 && !zLJFF) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            C496360JRv.LJIJJ(textView, i2);
            View view3 = c2230491CBo.LIZIZ;
            if (!z) {
                i3 = 4;
            }
            C496360JRv.LJIJJ(view3, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    @Override // X.C1CAT, X.C1CAW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C1CAU r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2230481CBn.LIZ(X.1CAU):boolean");
    }
}
