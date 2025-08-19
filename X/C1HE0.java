package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.FrescoHelper;

/* renamed from: X.1HE0, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HE0 {
    public final C1HE2 LIZ;
    public final Context LIZIZ;

    public C1HE0(C1HE2 c1he2) {
        this.LIZ = c1he2;
        this.LIZIZ = c1he2.getContext();
    }

    public final int LIZIZ(int i) throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        int dimensionPixelSize;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$dimen");
            dimensionPixelSize = this.LIZIZ.getResources().getDimensionPixelSize(((Integer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("status_bar_height").get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance())).intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.tra42", "gstabarhe", "java/lang/Exception", ProfileManager.VERSION);
            dimensionPixelSize = 0;
        }
        return i - dimensionPixelSize;
    }

    public final C2358511HDy LIZ(ImageView imageView) throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        C1025700cgn transConfig = this.LIZ.getTransConfig();
        int[] iArr = {0, 0};
        if (!transConfig.LJIILJJIL && imageView != null) {
            iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imageView, iArr);
        }
        C2358511HDy c2358511HDy = new C2358511HDy(this.LIZIZ, 0);
        c2358511HDy.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (transConfig.LJIILJJIL) {
            int i = iArr[0];
            int iLIZIZ = LIZIZ(iArr[1]);
            c2358511HDy.H0 = i;
            c2358511HDy.L0 = iLIZIZ;
            c2358511HDy.V = 0;
            c2358511HDy.W = 0;
        } else if (imageView != null) {
            int i2 = iArr[0];
            int iLIZIZ2 = LIZIZ(iArr[1]);
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            c2358511HDy.H0 = i2;
            c2358511HDy.L0 = iLIZIZ2;
            c2358511HDy.V = width;
            c2358511HDy.W = height;
        } else {
            int i3 = iArr[0];
            int iLIZIZ3 = LIZIZ(iArr[1]);
            c2358511HDy.H0 = i3;
            c2358511HDy.L0 = iLIZIZ3;
            c2358511HDy.V = 0;
            c2358511HDy.W = 0;
        }
        c2358511HDy.setDuration(transConfig.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2358511HDy, new FrameLayout.LayoutParams(-1, -1));
        c2358511HDy.setOnTransferListener(this.LIZ.getTransListener());
        return c2358511HDy;
    }

    public final void LIZJ(String str, C2358511HDy c2358511HDy, boolean z) {
        C1025700cgn transConfig = this.LIZ.getTransConfig();
        transConfig.LIZ().getClass();
        if (FrescoHelper.isDownloaded(Uri.parse(str))) {
            C1025700cgn transConfig2 = this.LIZ.getTransConfig();
            Drawable drawableLIZ = ((C1777110wEk) transConfig2.LIZ()).LIZ(str);
            if (drawableLIZ == null) {
                c2358511HDy.setImageDrawable(transConfig2.LIZIZ(this.LIZIZ));
            } else {
                c2358511HDy.setImageDrawable(drawableLIZ);
            }
            if (z) {
                c2358511HDy.T = 100;
                c2358511HDy.S = 1;
                c2358511HDy.V0 = true;
                c2358511HDy.invalidate();
                return;
            }
            c2358511HDy.T = 100;
            c2358511HDy.S = 2;
            c2358511HDy.V0 = true;
            c2358511HDy.invalidate();
            return;
        }
        c2358511HDy.setImageDrawable(transConfig.LIZIZ(this.LIZIZ));
        if (z) {
            c2358511HDy.T = 100;
            c2358511HDy.S = 1;
            c2358511HDy.V0 = true;
            c2358511HDy.invalidate();
            return;
        }
        c2358511HDy.T = 100;
        c2358511HDy.S = 2;
        c2358511HDy.V0 = true;
        c2358511HDy.invalidate();
    }
}
