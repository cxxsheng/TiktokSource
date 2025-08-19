package X;

import Y.ACListenerS23S0400000_39;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19555911Wg extends C1548570qI8 {
    public static final String LJIILLIIL = C19555911Wg.class.getSimpleName();
    public final C1545420qD3 LJII;
    public final C1548510qI2 LJIIIIZZ;
    public final C1548490qI0 LJIIIZ;
    public final C11WX LJIIJ;
    public ViewGroup LJIIJJI;
    public TextView LJIIL;
    public AdDownloadController LJIILIIL;
    public AdDownloadEventConfig LJIILJJIL;
    public C19556411Wl LJIILL;

    public final boolean LJ() {
        C1548490qI0 c1548490qI0 = this.LJIIIZ;
        if (c1548490qI0 == null || TextUtils.isEmpty(c1548490qI0.LJII())) {
            return false;
        }
        BooleanParam booleanParam = c1548490qI0.LJIJ;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showDownloadStatusBar");
            booleanParam = null;
        }
        Boolean value = booleanParam.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            return false;
        }
        C1545420qD3 c1545420qD3 = this.LJII;
        if (c1545420qD3 != null) {
            BooleanParam booleanParam2 = c1545420qD3.LJJIZ;
            if (booleanParam2 != null) {
                if (Intrinsics.areEqual(booleanParam2.getValue(), bool)) {
                    return false;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
            }
        }
        C1548510qI2 c1548510qI2 = this.LJIIIIZZ;
        if (c1548510qI2 != null) {
            BooleanParam booleanParam3 = c1548510qI2.LJJIJLIJ;
            if (booleanParam3 != null) {
                if (Intrinsics.areEqual(booleanParam3.getValue(), bool)) {
                    return false;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("hideLynxButton");
            }
        }
        return true;
    }

    @Override // X.InterfaceC1543880qAZ
    public final void LIZIZ(final SSWebView sSWebView) {
        final AdDownloadController adDownloadController;
        final AdDownloadEventConfig adDownloadEventConfig;
        final C19556411Wl c19556411Wl;
        final Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL != null && (adDownloadController = this.LJIILIIL) != null && (adDownloadEventConfig = this.LJIILJJIL) != null && (c19556411Wl = this.LJIILL) != null && sSWebView != null) {
            sSWebView.setDownloadListener(new DownloadListener() { // from class: X.11Wk
                /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
                @Override // android.webkit.DownloadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onDownloadStart(java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, long r32) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 481
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19556311Wk.onDownloadStart(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long):void");
                }
            });
        }
    }

    @Override // X.InterfaceC1543880qAZ
    public final void LIZJ(View containerView) {
        C1512440pLr c1512440pLrLIZLLL;
        Long value;
        C1512440pLr c1512440pLrLIZLLL2;
        Long value2;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            return;
        }
        C1548490qI0 c1548490qI0 = this.LJIIIZ;
        long jLongValue = 0;
        if (c1548490qI0 != null && (c1512440pLrLIZLLL = c1548490qI0.LIZLLL()) != null && (value = c1512440pLrLIZLLL.getValue()) != null && value.longValue() > 0) {
            C1548490qI0 c1548490qI02 = this.LJIIIZ;
            if (c1548490qI02 != null && c1548490qI02.LJIILIIL() && !TextUtils.isEmpty(this.LJIIJ.LJIIJ)) {
                TTDownloader.inst(contextLIZLLL.getApplicationContext()).unbind(this.LJIIJ.LJIIJ, hashCode());
            } else {
                AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(contextLIZLLL.getApplicationContext()).getAdWebViewDownloadManager();
                C1548490qI0 c1548490qI03 = this.LJIIIZ;
                if (c1548490qI03 != null && (c1512440pLrLIZLLL2 = c1548490qI03.LIZLLL()) != null && (value2 = c1512440pLrLIZLLL2.getValue()) != null) {
                    jLongValue = value2.longValue();
                }
                adWebViewDownloadManager.unbind(jLongValue, hashCode());
            }
        }
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, com.ss.android.downloadad.api.download.AdDownloadEventConfig, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, com.ss.android.downloadad.api.download.AdDownloadEventConfig, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.11Wl, com.ss.android.download.api.download.DownloadStatusChangeListener] */
    @Override // X.InterfaceC1543880qAZ
    public final void LIZ(View containerView, SSWebView sSWebView) throws NumberFormatException {
        boolean z;
        long jLongValue;
        String strLJIIIZ;
        C1512440pLr c1512440pLrLIZLLL;
        Long value;
        C1512440pLr c1512440pLrLIZLLL2;
        Long value2;
        long j;
        int iIntValue;
        boolean zBooleanValue;
        int iIntValue2;
        String value3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        final Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            return;
        }
        try {
            this.LJIIJJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.ybb);
            this.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.ybc);
            if (!LJ()) {
                ViewGroup viewGroup = this.LJIIJJI;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
                    ViewGroup viewGroup2 = this.LJIIJJI;
                    if (viewGroup2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ya__res_0x7f0a9efa);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                }
            } else {
                ViewGroup viewGroup3 = this.LJIIJJI;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                }
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 != null && iHostContextDepend2.isDebuggable()) {
                    ViewGroup viewGroup4 = this.LJIIJJI;
                    if (viewGroup4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.ya__res_0x7f0a9efa);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sif.web.SifAdDownloadPresenter", "bindDownload", "java/lang/Throwable", ProfileManager.VERSION);
            String TAG = LJIILLIIL;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            SifLogger.e(TAG, "set download view failed", th);
        }
        C11WX c11wx = this.LJIIJ;
        C1545420qD3 c1545420qD3 = this.LJII;
        C1548490qI0 c1548490qI0 = this.LJIIIZ;
        if (c1548490qI0 != null) {
            c11wx.LIZIZ = String.valueOf(c1548490qI0.LIZLLL().getValue());
            c11wx.LJIJ = c1548490qI0.LJIIIIZZ();
            c11wx.LJIILIIL = c1548490qI0.LJIIIZ();
            c11wx.LIZLLL = c1548490qI0.LJI();
            c11wx.LJIIJ = c1548490qI0.LJII();
            c11wx.LJ = c1548490qI0.LJFF();
            c11wx.LJFF = c1548490qI0.LJ();
            StringParam stringParam = c1548490qI0.LJIIZILJ;
            if (stringParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadAppExtra");
                stringParam = null;
            }
            stringParam.getValue();
            IntegerParam integerParam = c1548490qI0.LJJIII;
            if (integerParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadMode");
                integerParam = null;
            }
            Integer value4 = integerParam.getValue();
            if (value4 != null) {
                iIntValue = value4.intValue();
            } else {
                iIntValue = 0;
            }
            c11wx.LJIJI = iIntValue;
            BooleanParam booleanParam = c1548490qI0.LJJIJIIJI;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
                booleanParam = null;
            }
            Boolean value5 = booleanParam.getValue();
            if (value5 != null) {
                zBooleanValue = value5.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c11wx.LJIILLIIL = zBooleanValue;
            c11wx.LJI = c1548490qI0.LJIIJJI();
            IntegerParam integerParam2 = c1548490qI0.LJJIIJ;
            if (integerParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkMode");
                integerParam2 = null;
            }
            Integer value6 = integerParam2.getValue();
            if (value6 != null) {
                iIntValue2 = value6.intValue();
            } else {
                iIntValue2 = 0;
            }
            c11wx.LJIIIZ = iIntValue2;
            if (c1545420qD3 != null) {
                StringParam stringParam2 = c1545420qD3.LJJ;
                if (stringParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bundleWebTitle");
                    stringParam2 = null;
                }
                value3 = stringParam2.getValue();
            } else {
                value3 = null;
            }
            StringParam stringParam3 = c1548490qI0.LJJIIZ;
            if (stringParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bundleOpenUrl");
                stringParam3 = null;
            }
            String value7 = stringParam3.getValue();
            StringParam stringParam4 = c1548490qI0.LJJIIZI;
            if (stringParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bundleWebUrl");
                stringParam4 = null;
            }
            c11wx.LJII = new DeepLink(value7, stringParam4.getValue(), value3);
            StringParam stringParam5 = c1548490qI0.LJJIIJZLJL;
            if (stringParam5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appAdEvent");
                stringParam5 = null;
            }
            String value8 = stringParam5.getValue();
            String str = "";
            if (value8 == null) {
                value8 = "";
            }
            c11wx.LJIIIIZZ = value8;
            try {
                StringParam stringParam6 = c1548490qI0.LJJIJIL;
                if (stringParam6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackUrlList");
                    stringParam6 = null;
                }
                String value9 = stringParam6.getValue();
                if (value9 != null) {
                    str = value9;
                }
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        ((LinkedList) c11wx.LJJIJ).add(JSONArrayProtectorUtils.getString(jSONArray, i));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sif.web.SifAdDownloadPresenter", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sif.web.SifAdDownloadPresenter", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
            }
            try {
                String mId = c11wx.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(mId, "mId");
                c11wx.LIZ = Long.parseLong(mId);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.sif.web.SifAdDownloadPresenter", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C11WX c11wx2 = this.LJIIJ;
        c11wx2.getClass();
        AdDownloadController.Builder builder = new AdDownloadController.Builder();
        builder.setLinkMode(c11wx2.LJIIIZ);
        builder.setDownloadMode(c11wx2.LJIJI);
        builder.setIsEnableBackDialog(true);
        builder.setIsEnableMultipleDownload(c11wx2.LJIILLIIL);
        AdDownloadController adDownloadControllerBuild = builder.build();
        this.LJIILIIL = adDownloadControllerBuild;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = this.LJIIJ.LJIIIIZZ;
        AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
        builder2.setClickButtonTag(str2);
        builder2.setClickItemTag(str2);
        builder2.setClickStartLabel("click_start_detail");
        builder2.setClickPauseLabel("click_pause_detail");
        builder2.setClickContinueLabel("click_continue_detail");
        builder2.setClickInstallLabel("click_install_detail");
        builder2.setClickOpenLabel("click_open_detail");
        builder2.setStorageDenyLabel("storage_deny_detail");
        builder2.setDownloadScene(1);
        builder2.setIsEnableClickEvent(false);
        builder2.setIsEnableNoChargeClickEvent(true);
        builder2.setIsEnableV3Event(false);
        builder2.setQuickAppEventTag(str2);
        ?? Build = builder2.build();
        Intrinsics.checkNotNullExpressionValue(Build, "webAppAd.createDetailDow…oadEventForNativeButton()");
        objectRef.element = Build;
        C1548490qI0 c1548490qI02 = this.LJIIIZ;
        if (c1548490qI02 != null) {
            BooleanParam booleanParam2 = c1548490qI02.LJIJI;
            if (booleanParam2 != null) {
                if (Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE)) {
                    C11WX c11wx3 = this.LJIIJ;
                    c11wx3.getClass();
                    JSONObject jSONObject = new JSONObject();
                    AdDownloadEventConfig.Builder builder3 = new AdDownloadEventConfig.Builder();
                    builder3.setClickButtonTag("landing_ad");
                    builder3.setClickItemTag("landing_ad");
                    builder3.setClickStartLabel("click_start");
                    builder3.setClickPauseLabel("click_pause");
                    builder3.setClickContinueLabel("click_continue");
                    builder3.setClickInstallLabel("click_install");
                    builder3.setClickOpenLabel("click_open");
                    builder3.setStorageDenyLabel("storage_deny");
                    builder3.setDownloadScene(1);
                    builder3.setIsEnableClickEvent(false);
                    builder3.setIsEnableNoChargeClickEvent(true);
                    builder3.setIsEnableV3Event(false);
                    builder3.setExtraEventObject(new C934550aJm("button", c11wx3.LIZIZ, c11wx3.LJIILIIL, c11wx3.LJIJ, c11wx3.LJJIJ, jSONObject));
                    builder3.setQuickAppEventTag(c11wx3.LJIIIIZZ);
                    ?? Build2 = builder3.build();
                    Intrinsics.checkNotNullExpressionValue(Build2, "webAppAd.createAdLandPag…wnloadEventNativeButton()");
                    objectRef.element = Build2;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("isNativeDownloadNotFormDetail");
            }
        }
        this.LJIILJJIL = (AdDownloadEventConfig) objectRef.element;
        ?? r5 = new DownloadStatusChangeListener() { // from class: X.11Wl
            public DownloadModel a;
            public final AbsDownloadStatusChangeListener b;

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() throws Resources.NotFoundException {
                String string;
                TextView textView = this.c.LJIIL;
                if (textView != null) {
                    Resources resources = contextLIZLLL.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.detail_download);
                    } else {
                        string = null;
                    }
                    textView.setText(string);
                }
                TextView textView2 = this.c.LJIIL;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.__res_0x7f085bad);
                }
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onIdle();
                }
                LIZ();
            }

            public final void LIZ() {
                C19555911Wg c19555911Wg = this.c;
                if (c19555911Wg.LJIIIZ != null) {
                    C1545420qD3 c1545420qD32 = c19555911Wg.LJII;
                    if (c1545420qD32 != null) {
                        BooleanParam booleanParam3 = c1545420qD32.LJJIZ;
                        if (booleanParam3 != null) {
                            if (Intrinsics.areEqual(booleanParam3.getValue(), Boolean.TRUE)) {
                                return;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
                        }
                    }
                    C1548510qI2 c1548510qI2 = c19555911Wg.LJIIIIZZ;
                    if (c1548510qI2 != null) {
                        BooleanParam booleanParam4 = c1548510qI2.LJJIJLIJ;
                        if (booleanParam4 != null) {
                            if (Intrinsics.areEqual(booleanParam4.getValue(), Boolean.TRUE)) {
                                return;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("hideLynxButton");
                        }
                    }
                    ViewGroup viewGroup5 = c19555911Wg.LJIIJJI;
                    if (viewGroup5 != null) {
                        viewGroup5.setVisibility(0);
                    }
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = this.c.LJIIL;
                if (textView != null) {
                    Resources resources = contextLIZLLL.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.detail_download_restart);
                    } else {
                        string = null;
                    }
                    textView.setText(string);
                }
                TextView textView2 = this.c.LJIIL;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.__res_0x7f085bac);
                }
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onDownloadFailed(shortInfo);
                }
                LIZ();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = this.c.LJIIL;
                if (textView != null) {
                    Resources resources = contextLIZLLL.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.detail_download_install);
                    } else {
                        string = null;
                    }
                    textView.setText(string);
                }
                TextView textView2 = this.c.LJIIL;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.__res_0x7f085bad);
                }
                TextView textView3 = this.c.LJIIL;
                if (textView3 != null) {
                    textView3.setTextColor(-1);
                }
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onDownloadFinished(shortInfo);
                }
                LIZ();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = this.c.LJIIL;
                if (textView != null) {
                    Resources resources = contextLIZLLL.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.detail_download_open);
                    } else {
                        string = null;
                    }
                    textView.setText(string);
                }
                TextView textView2 = this.c.LJIIL;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.__res_0x7f085bad);
                }
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onInstalled(shortInfo);
                }
                LIZ();
            }

            {
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener;
                ContextProviderFactory contextProviderFactory = this.c.LJI;
                if (contextProviderFactory != null) {
                    absDownloadStatusChangeListener = (AbsDownloadStatusChangeListener) contextProviderFactory.provideInstance(AbsDownloadStatusChangeListener.class);
                } else {
                    absDownloadStatusChangeListener = null;
                }
                this.b = absDownloadStatusChangeListener;
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                this.a = downloadModel;
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onDownloadStart(downloadModel, downloadController);
                }
                LIZ();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo shortInfo, int i2) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = this.c.LJIIL;
                if (textView != null) {
                    textView.setBackgroundResource(R.drawable.__res_0x7f085bad);
                }
                TextView textView2 = this.c.LJIIL;
                if (textView2 != null) {
                    textView2.setText(contextLIZLLL.getString(R.string.__res_0x7f112641, Integer.valueOf(i2)));
                }
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onDownloadActive(shortInfo, i2);
                }
                LIZ();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo shortInfo, int i2) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = this.c.LJIIL;
                if (textView != null) {
                    Resources resources = contextLIZLLL.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.detail_resume_download);
                    } else {
                        string = null;
                    }
                    textView.setText(string);
                }
                TextView textView2 = this.c.LJIIL;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.__res_0x7f085bad);
                }
                AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                if (absDownloadStatusChangeListener != null) {
                    absDownloadStatusChangeListener.onDownloadPaused(shortInfo, i2);
                }
                LIZ();
            }
        };
        this.LJIILL = r5;
        ViewGroup viewGroup5 = this.LJIIJJI;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS23S0400000_39(this, contextLIZLLL, objectRef, adDownloadControllerBuild, 1));
        }
        C1548490qI0 c1548490qI03 = this.LJIIIZ;
        if (c1548490qI03 != null && c1548490qI03.LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        long jLongValue2 = 0;
        if (z) {
            TTDownloader tTDownloaderInst = TTDownloader.inst(contextLIZLLL.getApplicationContext());
            int iHashCode = hashCode();
            C11WX c11wx4 = this.LJIIJ;
            c11wx4.getClass();
            try {
                j = Long.parseLong(c11wx4.LIZIZ);
                try {
                    jLongValue2 = Long.parseLong(c11wx4.LJIJ);
                } catch (NumberFormatException e4) {
                    e = e4;
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.mo.BridgeAppAd", "createDownloadModelForNativeButton", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    if (e.getMessage() != null) {
                        e.getMessage();
                    }
                    AdDownloadModel.Builder builder4 = new AdDownloadModel.Builder();
                    builder4.setAdId(j);
                    builder4.setExtraValue(jLongValue2);
                    builder4.setLogExtra(c11wx4.LIZLLL());
                    builder4.setDownloadUrl(c11wx4.LJIIJ);
                    builder4.setPackageName(c11wx4.LIZLLL);
                    builder4.setAppName(c11wx4.LJ);
                    builder4.setAppIcon(c11wx4.LJFF);
                    builder4.setDeepLink(c11wx4.LJII);
                    builder4.setExtra(c11wx4.LJIIJJI);
                    QuickAppModel.Builder builder5 = new QuickAppModel.Builder();
                    builder5.setOpenUrl(c11wx4.LJI);
                    builder4.setQuickAppModel(builder5.build());
                    AdDownloadModel adDownloadModelBuild = builder4.build();
                    adDownloadModelBuild.setSdkMonitorScene("ad_landing_page_bullet");
                    tTDownloaderInst.bind(contextLIZLLL, iHashCode, (DownloadStatusChangeListener) r5, adDownloadModelBuild);
                    LIZIZ(sSWebView);
                }
            } catch (NumberFormatException e5) {
                e = e5;
                j = 0;
            }
            AdDownloadModel.Builder builder42 = new AdDownloadModel.Builder();
            builder42.setAdId(j);
            builder42.setExtraValue(jLongValue2);
            builder42.setLogExtra(c11wx4.LIZLLL());
            builder42.setDownloadUrl(c11wx4.LJIIJ);
            builder42.setPackageName(c11wx4.LIZLLL);
            builder42.setAppName(c11wx4.LJ);
            builder42.setAppIcon(c11wx4.LJFF);
            builder42.setDeepLink(c11wx4.LJII);
            builder42.setExtra(c11wx4.LJIIJJI);
            QuickAppModel.Builder builder52 = new QuickAppModel.Builder();
            builder52.setOpenUrl(c11wx4.LJI);
            builder42.setQuickAppModel(builder52.build());
            AdDownloadModel adDownloadModelBuild2 = builder42.build();
            adDownloadModelBuild2.setSdkMonitorScene("ad_landing_page_bullet");
            tTDownloaderInst.bind(contextLIZLLL, iHashCode, (DownloadStatusChangeListener) r5, adDownloadModelBuild2);
        } else {
            AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(contextLIZLLL.getApplicationContext()).getAdWebViewDownloadManager();
            C1548490qI0 c1548490qI04 = this.LJIIIZ;
            if (c1548490qI04 != null && (c1512440pLrLIZLLL2 = c1548490qI04.LIZLLL()) != null && (value2 = c1512440pLrLIZLLL2.getValue()) != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            if (adWebViewDownloadManager.isDownloadInfoExisted(jLongValue)) {
                AdWebViewDownloadManager adWebViewDownloadManager2 = TTDownloader.inst(contextLIZLLL.getApplicationContext()).getAdWebViewDownloadManager();
                C1548490qI0 c1548490qI05 = this.LJIIIZ;
                if (c1548490qI05 != null && (c1512440pLrLIZLLL = c1548490qI05.LIZLLL()) != null && (value = c1512440pLrLIZLLL.getValue()) != null) {
                    jLongValue2 = value.longValue();
                }
                C1548490qI0 c1548490qI06 = this.LJIIIZ;
                if (c1548490qI06 != null) {
                    strLJIIIZ = c1548490qI06.LJIIIZ();
                } else {
                    strLJIIIZ = null;
                }
                adWebViewDownloadManager2.bind(contextLIZLLL, jLongValue2, strLJIIIZ, r5, hashCode());
            }
        }
        LIZIZ(sSWebView);
    }

    public C19555911Wg(Context context, C1545420qD3 c1545420qD3, C1548510qI2 c1548510qI2, C1548490qI0 c1548490qI0) {
        super(context, c1548490qI0, c1545420qD3, c1548510qI2);
        this.LJII = c1545420qD3;
        this.LJIIIIZZ = c1548510qI2;
        this.LJIIIZ = c1548490qI0;
        this.LJIIJ = new C11WX(0);
    }
}
