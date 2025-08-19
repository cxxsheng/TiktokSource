package Y;

import X.C0XNL;
import X.C0YUB;
import X.C12EX;
import X.C12P2;
import X.C19592211eH;
import X.C19718311yc;
import X.C19766412Ff;
import X.C19768312Fy;
import X.C19787312Ng;
import X.C19814712Xu;
import X.C21400218iD;
import X.C2196311Aqo;
import X.C2196321Aqp;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverNativeMask;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.FakeProgressHandler;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.test.ResCacheActivity;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S1100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ACListenerS37S0300000_39 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$0(ACListenerS37S0300000_39 aCListenerS37S0300000_39, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS37S0300000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS37S0300000_39.class.getName());
            LIZ$0(aCListenerS37S0300000_39, view);
        }
    }

    public static final void onClick$1(ACListenerS37S0300000_39 aCListenerS37S0300000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS37S0300000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS37S0300000_39.class.getName());
            LIZ$1(aCListenerS37S0300000_39, view);
        }
    }

    public static final void onClick$2(ACListenerS37S0300000_39 aCListenerS37S0300000_39, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS37S0300000_39, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS37S0300000_39.class.getName());
            LIZ$2(aCListenerS37S0300000_39, view);
        }
    }

    public static void LIZ$2(ACListenerS37S0300000_39 aCListenerS37S0300000_39, View view) {
        String simpleName;
        aCListenerS37S0300000_39.getClass();
        HamletCacheManager.LIZ(false);
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(((ResCacheActivity) aCListenerS37S0300000_39.l0).a, "click clearAllCache");
        ResCacheActivity resCacheActivity = (ResCacheActivity) aCListenerS37S0300000_39.l0;
        Button button = (Button) aCListenerS37S0300000_39.l1;
        Intrinsics.checkNotNull(button);
        resCacheActivity.X3(button);
        ResCacheActivity resCacheActivity2 = (ResCacheActivity) aCListenerS37S0300000_39.l0;
        C19787312Ng c19787312Ng = (C19787312Ng) aCListenerS37S0300000_39.l2;
        resCacheActivity2.c.clear();
        resCacheActivity2.initData();
        c19787312Ng.d = resCacheActivity2.c;
        c19787312Ng.notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS37S0300000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.ResCacheActivity$onCreate$4", "com_ss_android_ugc_aweme_hamlet_impl_test_ResCacheActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS37S0300000_39 aCListenerS37S0300000_39, View view) throws JSONException {
        DownloadInfo appDownloadInfo;
        C19766412Ff mAdModel;
        String downloadUrl;
        String downloadUrl2;
        String str;
        String str2;
        String downloadUrl3;
        aCListenerS37S0300000_39.getClass();
        Context context = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String simpleName = null;
        if (!C12EX.LIZLLL(context, ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel())) {
            AdDownloadModel adDownloadModel = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).c;
            if (adDownloadModel != null && (downloadUrl3 = adDownloadModel.getDownloadUrl()) != null) {
                appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getContext(), downloadUrl3);
            } else {
                appDownloadInfo = null;
            }
            C19768312Fy.LJII(GeckoXAdapter.INVALID_BUCKET_ID, ((DmtTextView) ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).LIZ(R.id._16l_res_0x7f0ab6e0)).getText().toString());
            if ((appDownloadInfo == null || appDownloadInfo.getStatus() == -1) && (mAdModel = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel()) != null && mAdModel.LJIJJ && !C12EX.LIZIZ()) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectPut = jSONObject.put("refer", "background").put("log_extra", ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel().LJFF).put("ad_extra_data", new JSONObject().put("click_type", "xplay")).put("has_v3", ProfileManager.VERSION);
                String str3 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel().LJ;
                if (str3 == null) {
                    str3 = "0";
                }
                jSONObjectPut.put("ext_value", str3);
                String str4 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel().LIZJ;
                if (str4 != null) {
                    C19718311yc.LIZ.onV1Event("landing_ad", "click", jSONObject, str4, ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel().LJ);
                }
            } else {
                C0YUB c0yubLJII = C21400218iD.LJII();
                Context context2 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                AdDownloadModel adDownloadModel2 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).c;
                if (adDownloadModel2 != null) {
                    downloadUrl = adDownloadModel2.getDownloadUrl();
                } else {
                    downloadUrl = null;
                }
                if (((C19592211eH) c0yubLJII).LIZ(context2, downloadUrl)) {
                    C0YUB c0yubLJII2 = C21400218iD.LJII();
                    String string = ((DmtTextView) ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).LIZ(R.id._16l_res_0x7f0ab6e0)).getText().toString();
                    C19766412Ff mAdModel2 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel();
                    if (mAdModel2 != null) {
                        str = mAdModel2.LIZJ;
                    } else {
                        str = null;
                    }
                    C19766412Ff mAdModel3 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).getMAdModel();
                    if (mAdModel3 != null) {
                        str2 = mAdModel3.LJFF;
                    } else {
                        str2 = null;
                    }
                    ((C19592211eH) c0yubLJII2).LIZJ(string, str, str2);
                }
                AdDownloadModel adDownloadModel3 = ((AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0).c;
                if (adDownloadModel3 != null) {
                    long id = adDownloadModel3.getId();
                    AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = (AdXPlayerGameTimeOverNativeMask) aCListenerS37S0300000_39.l0;
                    DownloadEventConfig downloadEventConfig = (DownloadEventConfig) aCListenerS37S0300000_39.l1;
                    AdDownloadController adDownloadController = (AdDownloadController) aCListenerS37S0300000_39.l2;
                    TTDownloader tTDownloaderInst = TTDownloader.inst(adXPlayerGameTimeOverNativeMask.getContext());
                    AdDownloadModel adDownloadModel4 = adXPlayerGameTimeOverNativeMask.c;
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
                sb.append(aCListenerS37S0300000_39.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerGameTimeOverNativeMask$initXPlayerDownloadView$1", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerGameTimeOverNativeMask$initXPlayerDownloadView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS37S0300000_39 aCListenerS37S0300000_39, View view) {
        String str;
        C2196311Aqo c2196311AqoLIZ;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS37S0300000_39.l0)) {
            int i = C19814712Xu.LIZ[((LunaDownloadButton) aCListenerS37S0300000_39.l1).n.ordinal()];
            if (i == 6 || i == 8) {
                C12P2.LJFF(true);
                ((LunaDownloadButton) aCListenerS37S0300000_39.l1).LJ(ILunaDownloadButton.DownloadState.PAUSE, null);
            }
            LunaDownloadButton lunaDownloadButton = (LunaDownloadButton) aCListenerS37S0300000_39.l1;
            C2196311Aqo c2196311Aqo = lunaDownloadButton.q;
            if (c2196311Aqo == null || (str = c2196311Aqo.LJIIIIZZ) == null) {
                str = "btn";
            }
            Function1 function1 = (Function1) aCListenerS37S0300000_39.l2;
            if (function1 != null) {
                function1.invoke(String.valueOf(lunaDownloadButton.f9593t));
            }
            LunaDownloadButton lunaDownloadButton2 = (LunaDownloadButton) aCListenerS37S0300000_39.l1;
            lunaDownloadButton2.getClass();
            Lazy lazy = FakeProgressHandler.LIZ;
            String strLIZ = FakeProgressHandler.LIZ(lunaDownloadButton2.f9593t);
            Context context = lunaDownloadButton2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.LJ(R.drawable.__res_0x7f08455b);
            duxAlertDialogBuilder.title(lunaDownloadButton2.getResources().getString(R.string.__res_0x7f112613, strLIZ));
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f112612, new ALambdaS239S1100000_39(lunaDownloadButton2, str, 3));
            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f112611, new ALambdaS239S1100000_39(lunaDownloadButton2, str, 4));
            duxAlertDialogBuilder.show();
            LunaDownloadButton lunaDownloadButton3 = (LunaDownloadButton) aCListenerS37S0300000_39.l1;
            String strValueOf = String.valueOf(lunaDownloadButton3.f9593t);
            C2196311Aqo c2196311Aqo2 = lunaDownloadButton3.q;
            if (c2196311Aqo2 != null) {
                c2196311AqoLIZ = C2196311Aqo.LIZ(c2196311Aqo2);
                C2196321Aqp c2196321Aqp = c2196311AqoLIZ.LIZ;
                if (c2196321Aqp != null) {
                    c2196321Aqp.LJIIJ = str;
                }
            } else {
                c2196311AqoLIZ = null;
            }
            MusicLoggerUtil.LJIJJLI(c2196311AqoLIZ, strValueOf);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS37S0300000_39.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaDownloadButton$bindCancelButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_luna_LunaDownloadButton$bindCancelButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS37S0300000_39(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
