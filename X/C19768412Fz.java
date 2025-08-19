package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerComplianceView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerCountDownView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadFloatButton;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadGameView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverNativeMask;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerNetErrorView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerViewLayout;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.XPlayerInitMaskView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19768412Fz {
    public final View LIZ;
    public final C19766412Ff LIZIZ;
    public boolean LIZJ;
    public ImageView LIZLLL;
    public final FrameLayout LJ;
    public final FrameLayout LJFF;
    public final RelativeLayout LJI;
    public AdXPlayerCountDownView LJII;
    public final AdXPlayerDownloadFloatButton LJIIIIZZ;
    public final AdXPlayerNetErrorView LJIIIZ;
    public final XPlayerInitMaskView LJIIJ;
    public AdXPlayerComplianceView LJIIJJI;
    public final AdXPlayerViewLayout LJIIL;
    public final FrameLayout LJIILIIL;
    public final AdXPlayerGameTimeOverNativeMask LJIILJJIL;
    public AdXPlayerDownloadGameView LJIILL;
    public final View LJIILLIIL;
    public final View LJIIZILJ;
    public boolean LJIJ;
    public final Activity LJIJI;

    public final void LIZIZ(boolean z) {
        int i;
        AdXPlayerNetErrorView adXPlayerNetErrorView = this.LJIIIZ;
        if (adXPlayerNetErrorView != null) {
            if (!z) {
                i = 0;
            } else {
                i = 8;
            }
            adXPlayerNetErrorView.setVisibility(i);
        }
        C12EX.LJIIIZ(z, this.LIZLLL, this.LJII, this.LJIIIIZZ);
        if (!this.LJIJ) {
            C12EX.LJIIIZ(false, this.LJIIIIZZ);
        }
    }

    public final void LIZJ(boolean z) {
        C12EX.LJIIIZ(!z, this.LJIIL, this.LJ, this.LJFF, this.LJI);
        C12EX.LJIIIZ(z, this.LJIILIIL);
    }

    public final void LIZ(Function0<Unit> doFun) {
        Intrinsics.checkNotNullParameter(doFun, "doFun");
        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.LJIIIIZZ;
        if (adXPlayerDownloadFloatButton != null) {
            String downloadUrl = null;
            adXPlayerDownloadFloatButton.u = null;
            TTDownloader tTDownloaderInst = TTDownloader.inst(adXPlayerDownloadFloatButton.getContext());
            AdDownloadModel adDownloadModel = adXPlayerDownloadFloatButton.f8523t;
            if (adDownloadModel != null) {
                downloadUrl = adDownloadModel.getDownloadUrl();
            }
            tTDownloaderInst.unbind(downloadUrl, adXPlayerDownloadFloatButton.hashCode());
        }
        AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.LJIIIIZZ;
        if (adXPlayerDownloadFloatButton2 != null) {
            adXPlayerDownloadFloatButton2.setVisibility(8);
        }
        if (this.LIZJ) {
            doFun.invoke();
            return;
        }
        AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = this.LJIILJJIL;
        if (adXPlayerGameTimeOverNativeMask != null && adXPlayerGameTimeOverNativeMask.getVisibility() == 8) {
            AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask2 = this.LJIILJJIL;
            if (adXPlayerGameTimeOverNativeMask2 != null) {
                adXPlayerGameTimeOverNativeMask2.setVisibility(0);
            }
            C19718511ye.onV1Event(this.LIZIZ, "landing_ad", "othershow", "background", 0L);
        }
    }

    public C19768412Fz(View view, C19766412Ff c19766412Ff, boolean z) {
        Activity activity;
        this.LIZ = view;
        this.LIZIZ = c19766412Ff;
        this.LIZJ = z;
        if (view != null) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            this.LJIJI = activity;
            if (activity != null) {
                activity.getResources().getDisplayMetrics();
            }
            this.LIZLLL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy4);
            if (!this.LIZJ) {
                this.LJII = (AdXPlayerCountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5cz_res_0x7f0acb71);
            }
            this.LJIIIIZZ = (AdXPlayerDownloadFloatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cdn);
            this.LJIIIZ = (AdXPlayerNetErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3k_res_0x7f0a04f3);
            this.LJIIJ = (XPlayerInitMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3i_res_0x7f0a04f1);
            this.LJIIJJI = (AdXPlayerComplianceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evs);
            this.LJIIL = (AdXPlayerViewLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5c9_res_0x7f0acb7b);
            this.LJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3g_res_0x7f0a04ef);
            this.LJFF = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3f_res_0x7f0a04ee);
            this.LJI = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3o_res_0x7f0a04f7);
            this.LJIILIIL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49__res_0x7f0aca65);
            this.LJIILJJIL = (AdXPlayerGameTimeOverNativeMask) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rym);
            this.LJIILL = (AdXPlayerDownloadGameView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5c1_res_0x7f0acb73);
            this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3p_res_0x7f0a04f8);
            this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3j_res_0x7f0a04f2);
        }
    }
}
