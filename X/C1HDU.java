package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1HDU, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HDU {
    public final C1HDQ LIZ;
    public final Context LIZIZ;

    public C1HDU(C1HDQ c1hdq) {
        this.LIZ = c1hdq;
        this.LIZIZ = c1hdq.getContext();
    }

    public static int LIZIZ(int i) {
        int iLJIIIZ;
        try {
            iLJIIIZ = C826900WPd.LJIIIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.tra42", "gstabarhe", "java/lang/Exception", ProfileManager.VERSION);
            iLJIIIZ = 0;
        }
        return i - iLJIIIZ;
    }

    public final C2358461HDt LIZ(ImageView imageView) {
        C2358461HDt c2358461HDt = new C2358461HDt(this.LIZIZ, 0);
        C1HDW transConfig = this.LIZ.getTransConfig();
        if (transConfig == null) {
            return c2358461HDt;
        }
        int[] iArr = {0, 0};
        if (!transConfig.LJIILIIL && imageView != null) {
            iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imageView, iArr);
        }
        c2358461HDt.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (transConfig.LJIILIIL) {
            int i = iArr[0];
            int iLIZIZ = LIZIZ(iArr[1]);
            c2358461HDt.H0 = i;
            c2358461HDt.L0 = iLIZIZ;
            c2358461HDt.V = 0;
            c2358461HDt.W = 0;
        } else if (imageView != null) {
            int i2 = iArr[0];
            int iLIZIZ2 = LIZIZ(iArr[1]);
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            c2358461HDt.H0 = i2;
            c2358461HDt.L0 = iLIZIZ2;
            c2358461HDt.V = width;
            c2358461HDt.W = height;
        } else {
            int i3 = iArr[0];
            int iLIZIZ3 = LIZIZ(iArr[1]);
            c2358461HDt.H0 = i3;
            c2358461HDt.L0 = iLIZIZ3;
            c2358461HDt.V = 0;
            c2358461HDt.W = 0;
        }
        c2358461HDt.setDuration(transConfig.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2358461HDt, new FrameLayout.LayoutParams(-1, -1));
        c2358461HDt.setOnTransferListener(this.LIZ.getTransListener());
        return c2358461HDt;
    }

    public final void LIZJ(String str, C2358461HDt c2358461HDt, boolean z) {
        C1HDW transConfig;
        InterfaceC2358401HDn interfaceC2358401HDnLIZ;
        C1HDQ c1hdq = this.LIZ;
        if (c1hdq != null && (transConfig = c1hdq.getTransConfig()) != null && (interfaceC2358401HDnLIZ = transConfig.LIZ()) != null) {
            if (((C1776930wES) interfaceC2358401HDnLIZ).LIZIZ(str)) {
                C1HDW transConfig2 = this.LIZ.getTransConfig();
                if (transConfig2 != null) {
                    Drawable drawableLIZJ = ((C1776930wES) transConfig2.LIZ()).LIZJ(str);
                    if (drawableLIZJ == null) {
                        c2358461HDt.setImageDrawable(transConfig2.LIZIZ());
                    } else {
                        c2358461HDt.setImageDrawable(drawableLIZJ);
                    }
                    if (z) {
                        c2358461HDt.T = 100;
                        c2358461HDt.S = 1;
                        c2358461HDt.V0 = true;
                        c2358461HDt.invalidate();
                        return;
                    }
                    c2358461HDt.T = 100;
                    c2358461HDt.S = 2;
                    c2358461HDt.V0 = true;
                    c2358461HDt.invalidate();
                    return;
                }
                return;
            }
            c2358461HDt.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f0858c9));
            if (z) {
                c2358461HDt.T = 100;
                c2358461HDt.S = 1;
                c2358461HDt.V0 = true;
                c2358461HDt.invalidate();
                return;
            }
            c2358461HDt.T = 100;
            c2358461HDt.S = 2;
            c2358461HDt.V0 = true;
            c2358461HDt.invalidate();
        }
    }
}
