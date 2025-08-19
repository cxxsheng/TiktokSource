package Y;

import X.C0XNL;
import X.C0YUB;
import X.C11WX;
import X.C12EX;
import X.C1512440pLr;
import X.C1548480qHz;
import X.C1548490qI0;
import X.C19555711We;
import X.C19555911Wg;
import X.C19556011Wh;
import X.C19592211eH;
import X.C19718311yc;
import X.C19766412Ff;
import X.C19768312Fy;
import X.C21400218iD;
import X.InterfaceC19720911z2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadGameView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ACListenerS23S0400000_39 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS23S0400000_39 aCListenerS23S0400000_39, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS23S0400000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0400000_39.class.getName());
            LIZ$0(aCListenerS23S0400000_39, view);
        }
    }

    public static final void onClick$2(ACListenerS23S0400000_39 aCListenerS23S0400000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS23S0400000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS23S0400000_39.class.getName());
            LIZ$1(aCListenerS23S0400000_39, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS23S0400000_39 aCListenerS23S0400000_39, View view) {
        long jLongValue;
        C1512440pLr c1512440pLrLJ;
        Long value;
        C1512440pLr c1512440pLrLJ2;
        Long value2;
        String simpleName;
        C1548480qHz c1548480qHz = ((C19556011Wh) aCListenerS23S0400000_39.l0).LJIIZILJ;
        if (c1548480qHz != null && c1548480qHz.LJIJ()) {
            TTDownloader tTDownloaderInst = TTDownloader.inst(((Context) aCListenerS23S0400000_39.l1).getApplicationContext());
            C19555711We c19555711We = ((C19556011Wh) aCListenerS23S0400000_39.l0).LJIIIZ;
            tTDownloaderInst.action(c19555711We.LJIIJ, c19555711We.LIZ, 2, (AdDownloadEventConfig) ((Ref.ObjectRef) aCListenerS23S0400000_39.l2).element, (AdDownloadController) aCListenerS23S0400000_39.l3);
        } else {
            TTDownloader tTDownloaderInst2 = TTDownloader.inst(((Context) aCListenerS23S0400000_39.l1).getApplicationContext());
            Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst2, "TTDownloader.inst(context.applicationContext)");
            AdWebViewDownloadManager adWebViewDownloadManager = tTDownloaderInst2.getAdWebViewDownloadManager();
            C1548480qHz c1548480qHz2 = ((C19556011Wh) aCListenerS23S0400000_39.l0).LJIIZILJ;
            long jLongValue2 = 0;
            if (c1548480qHz2 != null && (c1512440pLrLJ2 = c1548480qHz2.LJ()) != null && (value2 = c1512440pLrLJ2.getValue()) != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            if (adWebViewDownloadManager.isDownloadInfoExisted(jLongValue)) {
                TTDownloader tTDownloaderInst3 = TTDownloader.inst(((Context) aCListenerS23S0400000_39.l1).getApplicationContext());
                Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst3, "TTDownloader.inst(context.applicationContext)");
                AdWebViewDownloadManager adWebViewDownloadManager2 = tTDownloaderInst3.getAdWebViewDownloadManager();
                C1548480qHz c1548480qHz3 = ((C19556011Wh) aCListenerS23S0400000_39.l0).LJIIZILJ;
                if (c1548480qHz3 != null && (c1512440pLrLJ = c1548480qHz3.LJ()) != null && (value = c1512440pLrLJ.getValue()) != null) {
                    jLongValue2 = value.longValue();
                }
                adWebViewDownloadManager2.action(jLongValue2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0400000_39.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.RifleAdDownloadPresenter$bindDownload$$inlined$let$lambda$1", "com_bytedance_ies_android_rifle_initializer_ad_download_RifleAdDownloadPresenter$bindDownload$$inlined$let$lambda$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS23S0400000_39 aCListenerS23S0400000_39, View view) {
        long jLongValue;
        C1512440pLr c1512440pLrLIZLLL;
        Long value;
        C1512440pLr c1512440pLrLIZLLL2;
        Long value2;
        C19555911Wg this$0 = (C19555911Wg) aCListenerS23S0400000_39.l0;
        Context context = (Context) aCListenerS23S0400000_39.l1;
        Ref.ObjectRef adDownloadEventConfig = (Ref.ObjectRef) aCListenerS23S0400000_39.l2;
        AdDownloadController adDownloadController = (AdDownloadController) aCListenerS23S0400000_39.l3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(adDownloadEventConfig, "$adDownloadEventConfig");
        C1548490qI0 c1548490qI0 = this$0.LJIIIZ;
        if (c1548490qI0 != null && c1548490qI0.LJIILIIL()) {
            TTDownloader tTDownloaderInst = TTDownloader.inst(context.getApplicationContext());
            C11WX c11wx = this$0.LJIIJ;
            tTDownloaderInst.action(c11wx.LJIIJ, c11wx.LIZ, 2, (DownloadEventConfig) adDownloadEventConfig.element, adDownloadController);
            return;
        }
        AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(context.getApplicationContext()).getAdWebViewDownloadManager();
        C1548490qI0 c1548490qI02 = this$0.LJIIIZ;
        long jLongValue2 = 0;
        if (c1548490qI02 != null && (c1512440pLrLIZLLL2 = c1548490qI02.LIZLLL()) != null && (value2 = c1512440pLrLIZLLL2.getValue()) != null) {
            jLongValue = value2.longValue();
        } else {
            jLongValue = 0;
        }
        if (!adWebViewDownloadManager.isDownloadInfoExisted(jLongValue)) {
            return;
        }
        AdWebViewDownloadManager adWebViewDownloadManager2 = TTDownloader.inst(context.getApplicationContext()).getAdWebViewDownloadManager();
        C1548490qI0 c1548490qI03 = this$0.LJIIIZ;
        if (c1548490qI03 != null && (c1512440pLrLIZLLL = c1548490qI03.LIZLLL()) != null && (value = c1512440pLrLIZLLL.getValue()) != null) {
            jLongValue2 = value.longValue();
        }
        adWebViewDownloadManager2.action(jLongValue2);
    }

    public static void LIZ$0(ACListenerS23S0400000_39 aCListenerS23S0400000_39, View view) throws JSONException {
        DownloadInfo appDownloadInfo;
        C19766412Ff c19766412Ff;
        String downloadUrl;
        String downloadUrl2;
        String str;
        String str2;
        String downloadUrl3;
        aCListenerS23S0400000_39.getClass();
        Context context = ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String simpleName = null;
        if (!C12EX.LIZLLL(context, (C19766412Ff) aCListenerS23S0400000_39.l1)) {
            AdDownloadModel adDownloadModel = ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).d;
            if (adDownloadModel != null && (downloadUrl3 = adDownloadModel.getDownloadUrl()) != null) {
                appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).getContext(), downloadUrl3);
            } else {
                appDownloadInfo = null;
            }
            String str3 = "0";
            C19768312Fy.LJII("0", ((TextView) ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).LIZ(R.id._3c_res_0x7f0a04eb)).getText().toString());
            if ((appDownloadInfo == null || appDownloadInfo.getStatus() == -1) && (c19766412Ff = (C19766412Ff) aCListenerS23S0400000_39.l1) != null && c19766412Ff.LJIJJ && !C12EX.LIZIZ()) {
                InterfaceC19720911z2 callback$ad_xplayer_impl_release = ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).getCallback$ad_xplayer_impl_release();
                if (callback$ad_xplayer_impl_release != null) {
                    callback$ad_xplayer_impl_release.LIZ(0);
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectPut = jSONObject.put("refer", "button").put("log_extra", ((C19766412Ff) aCListenerS23S0400000_39.l1).LJFF).put("ad_extra_data", new JSONObject().put("click_type", "xplay")).put("has_v3", ProfileManager.VERSION);
                String str4 = ((C19766412Ff) aCListenerS23S0400000_39.l1).LJ;
                if (str4 != null) {
                    str3 = str4;
                }
                jSONObjectPut.put("ext_value", str3);
                C19766412Ff c19766412Ff2 = (C19766412Ff) aCListenerS23S0400000_39.l1;
                String str5 = c19766412Ff2.LIZJ;
                if (str5 != null) {
                    C19718311yc.LIZ.onV1Event("landing_ad", "click", jSONObject, str5, c19766412Ff2.LJ);
                }
            } else {
                C0YUB c0yubLJII = C21400218iD.LJII();
                Context context2 = ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                AdDownloadModel adDownloadModel2 = ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).d;
                if (adDownloadModel2 != null) {
                    downloadUrl = adDownloadModel2.getDownloadUrl();
                } else {
                    downloadUrl = null;
                }
                if (((C19592211eH) c0yubLJII).LIZ(context2, downloadUrl)) {
                    C0YUB c0yubLJII2 = C21400218iD.LJII();
                    String string = ((TextView) ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).LIZ(R.id._3c_res_0x7f0a04eb)).getText().toString();
                    C19766412Ff c19766412Ff3 = (C19766412Ff) aCListenerS23S0400000_39.l1;
                    if (c19766412Ff3 != null) {
                        str = c19766412Ff3.LIZJ;
                        str2 = c19766412Ff3.LJFF;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    ((C19592211eH) c0yubLJII2).LIZJ(string, str, str2);
                }
                AdDownloadModel adDownloadModel3 = ((AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0).d;
                if (adDownloadModel3 != null) {
                    long id = adDownloadModel3.getId();
                    AdXPlayerDownloadGameView adXPlayerDownloadGameView = (AdXPlayerDownloadGameView) aCListenerS23S0400000_39.l0;
                    DownloadEventConfig downloadEventConfig = (DownloadEventConfig) aCListenerS23S0400000_39.l2;
                    AdDownloadController adDownloadController = (AdDownloadController) aCListenerS23S0400000_39.l3;
                    TTDownloader tTDownloaderInst = TTDownloader.inst(adXPlayerDownloadGameView.getContext());
                    AdDownloadModel adDownloadModel4 = adXPlayerDownloadGameView.d;
                    if (adDownloadModel4 != null) {
                        downloadUrl2 = adDownloadModel4.getDownloadUrl();
                    } else {
                        downloadUrl2 = null;
                    }
                    tTDownloaderInst.action(downloadUrl2, id, 2, downloadEventConfig, adDownloadController);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS23S0400000_39.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerDownloadGameView$initXPlayerDownloadView$1", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerDownloadGameView$initXPlayerDownloadView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS23S0400000_39(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
