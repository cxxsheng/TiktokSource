package X;

import Y.ACListenerS23S0400000_39;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.11Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19556011Wh extends C1548630qIE {
    public static final String LJIJ = C19556011Wh.class.getSimpleName();
    public final C19555711We LJIIIZ;
    public ViewGroup LJIIJ;
    public TextView LJIIJJI;
    public AdDownloadController LJIIL;
    public AdDownloadEventConfig LJIILIIL;
    public C19556111Wi LJIILJJIL;
    public final C1545410qD2 LJIILL;
    public final C1548500qI1 LJIILLIIL;
    public final C1548480qHz LJIIZILJ;

    public final boolean LJIIIIZZ() {
        Boolean value;
        C1548480qHz c1548480qHz = this.LJIIZILJ;
        if (c1548480qHz != null && c1548480qHz.LJIJ() && !TextUtils.isEmpty(c1548480qHz.LJIIJ()) && !TextUtils.isEmpty(c1548480qHz.LJI())) {
            BooleanParam booleanParam = c1548480qHz.LJIL;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showDownloadStatusBar");
            }
            if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                C1545410qD2 c1545410qD2 = this.LJIILL;
                Boolean value2 = null;
                if (c1545410qD2 != null) {
                    BooleanParam booleanParam2 = c1545410qD2.LJJJJ;
                    if (booleanParam2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
                        value = null;
                    } else {
                        value = booleanParam2.getValue();
                    }
                } else {
                    value = null;
                }
                if (!Intrinsics.areEqual(value, r3)) {
                    C1548500qI1 c1548500qI1 = this.LJIILLIIL;
                    if (c1548500qI1 != null) {
                        BooleanParam booleanParam3 = c1548500qI1.LJJIJLIJ;
                        if (booleanParam3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("hideLynxButton");
                        } else {
                            value2 = booleanParam3.getValue();
                        }
                    }
                    if (!Intrinsics.areEqual(value2, r3)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.C1548630qIE, X.InterfaceC1543920qAd
    public final void LIZIZ(SSWebView sSWebView) {
        AdDownloadController adDownloadController;
        AdDownloadEventConfig adDownloadEventConfig;
        C19556111Wi c19556111Wi;
        Context contextLJ = LJ();
        if (contextLJ != null && (adDownloadController = this.LJIIL) != null && (adDownloadEventConfig = this.LJIILIIL) != null && (c19556111Wi = this.LJIILJJIL) != null && sSWebView != null) {
            sSWebView.setDownloadListener(new C19556211Wj(this, contextLJ, sSWebView, adDownloadEventConfig, adDownloadController, c19556111Wi));
        }
    }

    @Override // X.C1548630qIE, X.InterfaceC1543920qAd
    public final void LIZJ(View view, SSWebView sSWebView) {
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1512440pLr c1512440pLrLJ;
        Long value;
        C1512440pLr c1512440pLrLJ2;
        Long value2;
        Context contextLJ = LJ();
        if (contextLJ != null) {
            AbsDownloadStatusBarProvider absDownloadStatusBarProvider = this.LJII;
            if ((absDownloadStatusBarProvider != null && (objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = absDownloadStatusBarProvider.getStatusBarContainer()) != null) || (objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9q)) != null) {
                C1548480qHz c1548480qHz = this.LJIIZILJ;
                long jLongValue = 0;
                if (c1548480qHz != null && (c1512440pLrLJ = c1548480qHz.LJ()) != null && (value = c1512440pLrLJ.getValue()) != null && value.longValue() > 0) {
                    C1548480qHz c1548480qHz2 = this.LJIIZILJ;
                    if (c1548480qHz2 != null && c1548480qHz2.LJIJ() && !TextUtils.isEmpty(this.LJIIIZ.LJIIJ)) {
                        TTDownloader.inst(contextLJ.getApplicationContext()).unbind(this.LJIIIZ.LJIIJ, objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hashCode());
                    } else {
                        TTDownloader tTDownloaderInst = TTDownloader.inst(contextLJ.getApplicationContext());
                        Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst, "TTDownloader.inst(context.applicationContext)");
                        AdWebViewDownloadManager adWebViewDownloadManager = tTDownloaderInst.getAdWebViewDownloadManager();
                        C1548480qHz c1548480qHz3 = this.LJIIZILJ;
                        if (c1548480qHz3 != null && (c1512440pLrLJ2 = c1548480qHz3.LJ()) != null && (value2 = c1512440pLrLJ2.getValue()) != null) {
                            jLongValue = value2.longValue();
                        }
                        adWebViewDownloadManager.unbind(jLongValue, objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hashCode());
                    }
                }
            }
            this.LJIIJ = null;
            this.LJIIJJI = null;
            this.LJIIL = null;
            this.LJIILIIL = null;
            super.LIZJ(view, sSWebView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.downloadad.api.download.AdDownloadEventConfig, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.11Wi, com.ss.android.download.api.download.DownloadStatusChangeListener] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, com.ss.android.downloadad.api.download.AdDownloadEventConfig, java.lang.Object] */
    @Override // X.C1548630qIE, X.InterfaceC1543920qAd
    public final void LIZ(View view, SSWebView sSWebView) throws NumberFormatException {
        Boolean value;
        long jLongValue;
        long jLongValue2;
        C1512440pLr c1512440pLrLJ;
        Long value2;
        C1512440pLr c1512440pLrLJ2;
        Long value3;
        long j;
        JSONObject jSONObject;
        ViewGroup statusBarContainer;
        TextView statusBarTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final Context contextLJ = LJ();
        if (contextLJ != null) {
            String strLJIILIIL = null;
            try {
                AbsDownloadStatusBarProvider absDownloadStatusBarProvider = this.LJII;
                if (absDownloadStatusBarProvider == null || (statusBarContainer = absDownloadStatusBarProvider.getStatusBarContainer()) == null) {
                    statusBarContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9q);
                }
                this.LJIIJ = statusBarContainer;
                AbsDownloadStatusBarProvider absDownloadStatusBarProvider2 = this.LJII;
                if (absDownloadStatusBarProvider2 == null || (statusBarTextView = absDownloadStatusBarProvider2.getStatusBarTextView()) == null) {
                    statusBarTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9r);
                }
                this.LJIIJJI = statusBarTextView;
                if (!LJIIIIZZ()) {
                    ViewGroup viewGroup = this.LJIIJ;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                    if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
                        ViewGroup viewGroup2 = this.LJIIJ;
                        if (viewGroup2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.v9o);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                    }
                } else {
                    ViewGroup viewGroup3 = this.LJIIJ;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                    IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                    if (iHostContextDepend2 != null && iHostContextDepend2.isDebuggable()) {
                        ViewGroup viewGroup4 = this.LJIIJ;
                        if (viewGroup4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.v9o);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.ad.do.RifleAdDownloadPresenter", "bindDownload", "java/lang/Throwable", ProfileManager.VERSION);
                String TAG = LJIJ;
                Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                C0KZV.LIZIZ(TAG);
            }
            this.LJIIIZ.LIZJ(this.LJIIZILJ, this.LJIILL);
            C19555711We c19555711We = this.LJIIIZ;
            c19555711We.getClass();
            AdDownloadController.Builder builder = new AdDownloadController.Builder();
            builder.setLinkMode(c19555711We.LJIIIZ);
            builder.setDownloadMode(c19555711We.LJIJI);
            builder.setIsEnableBackDialog(true);
            builder.setIsEnableMultipleDownload(c19555711We.LJIILLIIL);
            AdDownloadController adDownloadControllerBuild = builder.build();
            this.LJIIL = adDownloadControllerBuild;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C19555711We c19555711We2 = this.LJIIIZ;
            String str = c19555711We2.LJIIIIZZ;
            AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
            builder2.setClickButtonTag(str);
            builder2.setClickItemTag(str);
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
            builder2.setQuickAppEventTag(str);
            c19555711We2.LJI(builder2);
            ?? Build = builder2.build();
            Intrinsics.checkExpressionValueIsNotNull(Build, "webAppAd.createDetailDow…oadEventForNativeButton()");
            objectRef.element = Build;
            C1548480qHz c1548480qHz = this.LJIIZILJ;
            if (c1548480qHz != null) {
                BooleanParam booleanParam = c1548480qHz.LJJ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("isNativeDownloadNotFormDetail");
                    value = null;
                } else {
                    value = booleanParam.getValue();
                }
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                C19555711We c19555711We3 = this.LJIIIZ;
                c19555711We3.getClass();
                try {
                    jSONObject = new JSONObject();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "createAdLandPageDownloadEventNativeButton", "java/lang/Throwable", ProfileManager.VERSION);
                    C0KZV.LIZIZ("BridgeAppAd");
                    jSONObject = null;
                }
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
                builder3.setExtraEventObject(new C19557211Wt("button", c19555711We3.LIZIZ, c19555711We3.LJIILIIL, c19555711We3.LJIJ, c19555711We3.LJJIJIIJI, jSONObject));
                builder3.setQuickAppEventTag(c19555711We3.LJIIIIZZ);
                c19555711We3.LJFF(builder3);
                ?? Build2 = builder3.build();
                Intrinsics.checkExpressionValueIsNotNull(Build2, "webAppAd.createAdLandPag…wnloadEventNativeButton()");
                objectRef.element = Build2;
            }
            this.LJIILIIL = (AdDownloadEventConfig) objectRef.element;
            ?? r8 = new DownloadStatusChangeListener() { // from class: X.11Wi
                public DownloadModel a;
                public final AbsDownloadStatusChangeListener b;

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onIdle() throws Resources.NotFoundException {
                    String string;
                    TextView textView = this.c.LJIIJJI;
                    if (textView != null) {
                        Resources resources = contextLJ.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.detail_download);
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                    TextView textView2 = this.c.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0852db);
                    }
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onIdle();
                    }
                    LIZ();
                }

                public final void LIZ() {
                    Boolean value4;
                    ViewGroup viewGroup5;
                    C1548480qHz c1548480qHz2 = this.c.LJIIZILJ;
                    if (c1548480qHz2 != null && !TextUtils.isEmpty(c1548480qHz2.LJI())) {
                        C1545410qD2 c1545410qD2 = this.c.LJIILL;
                        Boolean value5 = null;
                        if (c1545410qD2 != null) {
                            BooleanParam booleanParam2 = c1545410qD2.LJJJJ;
                            if (booleanParam2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
                                value4 = null;
                            } else {
                                value4 = booleanParam2.getValue();
                            }
                        } else {
                            value4 = null;
                        }
                        Boolean bool = Boolean.TRUE;
                        if (!Intrinsics.areEqual(value4, bool)) {
                            C1548500qI1 c1548500qI1 = this.c.LJIILLIIL;
                            if (c1548500qI1 != null) {
                                BooleanParam booleanParam3 = c1548500qI1.LJJIJLIJ;
                                if (booleanParam3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("hideLynxButton");
                                } else {
                                    value5 = booleanParam3.getValue();
                                }
                            }
                            if ((!Intrinsics.areEqual(value5, bool)) && (viewGroup5 = this.c.LJIIJ) != null) {
                                viewGroup5.setVisibility(0);
                            }
                        }
                    }
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
                    String string;
                    TextView textView = this.c.LJIIJJI;
                    if (textView != null) {
                        Resources resources = contextLJ.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.detail_download_restart);
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                    TextView textView2 = this.c.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0852da);
                    }
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                    }
                    LIZ();
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
                    String string;
                    TextView textView = this.c.LJIIJJI;
                    if (textView != null) {
                        Resources resources = contextLJ.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.detail_download_install);
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                    TextView textView2 = this.c.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0852db);
                    }
                    TextView textView3 = this.c.LJIIJJI;
                    if (textView3 != null) {
                        textView3.setTextColor(-1);
                    }
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                    }
                    LIZ();
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onInstalled(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
                    String string;
                    TextView textView = this.c.LJIIJJI;
                    if (textView != null) {
                        Resources resources = contextLJ.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.detail_download_open);
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                    TextView textView2 = this.c.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0852db);
                    }
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onInstalled(downloadShortInfo);
                    }
                    LIZ();
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                    this.a = downloadModel;
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onDownloadStart(downloadModel, downloadController);
                    }
                    LIZ();
                }

                {
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener;
                    ContextProviderFactory contextProviderFactory = this.c.LIZJ;
                    if (contextProviderFactory != null) {
                        absDownloadStatusChangeListener = (AbsDownloadStatusChangeListener) contextProviderFactory.provideInstance(AbsDownloadStatusChangeListener.class);
                    } else {
                        absDownloadStatusChangeListener = null;
                    }
                    this.b = absDownloadStatusChangeListener;
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                    TextView textView = this.c.LJIIJJI;
                    if (textView != null) {
                        textView.setBackgroundResource(R.drawable.__res_0x7f0852db);
                    }
                    TextView textView2 = this.c.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setText(contextLJ.getString(R.string.__res_0x7f112641, Integer.valueOf(i)));
                    }
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onDownloadActive(downloadShortInfo, i);
                    }
                    LIZ();
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws Resources.NotFoundException {
                    String string;
                    TextView textView = this.c.LJIIJJI;
                    if (textView != null) {
                        Resources resources = contextLJ.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.detail_resume_download);
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                    TextView textView2 = this.c.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0852db);
                    }
                    AbsDownloadStatusChangeListener absDownloadStatusChangeListener = this.b;
                    if (absDownloadStatusChangeListener != null) {
                        absDownloadStatusChangeListener.onDownloadPaused(downloadShortInfo, i);
                    }
                    LIZ();
                }
            };
            this.LJIILJJIL = r8;
            ViewGroup viewGroup5 = this.LJIIJ;
            if (viewGroup5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS23S0400000_39(this, contextLJ, objectRef, adDownloadControllerBuild, 2));
                C1548480qHz c1548480qHz2 = this.LJIIZILJ;
                long j2 = 0;
                if (c1548480qHz2 != null && c1548480qHz2.LJIJ()) {
                    TTDownloader tTDownloaderInst = TTDownloader.inst(contextLJ.getApplicationContext());
                    int iHashCode = viewGroup5.hashCode();
                    C19555711We c19555711We4 = this.LJIIIZ;
                    c19555711We4.getClass();
                    try {
                        j = Long.parseLong(c19555711We4.LIZIZ);
                    } catch (Exception e) {
                        e = e;
                        j = 0;
                    }
                    try {
                        j2 = Long.parseLong(c19555711We4.LJIJ);
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "createDownloadModelForNativeButton", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        AdDownloadModel.Builder builder4 = new AdDownloadModel.Builder();
                        builder4.setAdId(j);
                        builder4.setExtraValue(j2);
                        builder4.setLogExtra(c19555711We4.LJ());
                        builder4.setDownloadUrl(c19555711We4.LJIIJ);
                        builder4.setPackageName(c19555711We4.LIZLLL);
                        builder4.setAppName(c19555711We4.LJ);
                        builder4.setAppIcon(c19555711We4.LJFF);
                        builder4.setDeepLink(c19555711We4.LJII);
                        builder4.setExtra(c19555711We4.LJIIJJI);
                        QuickAppModel.Builder builder5 = new QuickAppModel.Builder();
                        builder5.setOpenUrl(c19555711We4.LJI);
                        builder4.setQuickAppModel(builder5.build());
                        AdDownloadModel adDownloadModelBuild = builder4.build();
                        adDownloadModelBuild.setSdkMonitorScene("ad_landing_page_bullet");
                        tTDownloaderInst.bind(contextLJ, iHashCode, (DownloadStatusChangeListener) r8, adDownloadModelBuild);
                        LIZIZ(sSWebView);
                    }
                    AdDownloadModel.Builder builder42 = new AdDownloadModel.Builder();
                    builder42.setAdId(j);
                    builder42.setExtraValue(j2);
                    builder42.setLogExtra(c19555711We4.LJ());
                    builder42.setDownloadUrl(c19555711We4.LJIIJ);
                    builder42.setPackageName(c19555711We4.LIZLLL);
                    builder42.setAppName(c19555711We4.LJ);
                    builder42.setAppIcon(c19555711We4.LJFF);
                    builder42.setDeepLink(c19555711We4.LJII);
                    builder42.setExtra(c19555711We4.LJIIJJI);
                    QuickAppModel.Builder builder52 = new QuickAppModel.Builder();
                    builder52.setOpenUrl(c19555711We4.LJI);
                    builder42.setQuickAppModel(builder52.build());
                    AdDownloadModel adDownloadModelBuild2 = builder42.build();
                    adDownloadModelBuild2.setSdkMonitorScene("ad_landing_page_bullet");
                    tTDownloaderInst.bind(contextLJ, iHashCode, (DownloadStatusChangeListener) r8, adDownloadModelBuild2);
                } else {
                    TTDownloader tTDownloaderInst2 = TTDownloader.inst(contextLJ.getApplicationContext());
                    Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst2, "TTDownloader.inst(context.applicationContext)");
                    AdWebViewDownloadManager adWebViewDownloadManager = tTDownloaderInst2.getAdWebViewDownloadManager();
                    C1548480qHz c1548480qHz3 = this.LJIIZILJ;
                    if (c1548480qHz3 != null && (c1512440pLrLJ2 = c1548480qHz3.LJ()) != null && (value3 = c1512440pLrLJ2.getValue()) != null) {
                        jLongValue = value3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (adWebViewDownloadManager.isDownloadInfoExisted(jLongValue)) {
                        TTDownloader tTDownloaderInst3 = TTDownloader.inst(contextLJ.getApplicationContext());
                        Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst3, "TTDownloader.inst(context.applicationContext)");
                        AdWebViewDownloadManager adWebViewDownloadManager2 = tTDownloaderInst3.getAdWebViewDownloadManager();
                        C1548480qHz c1548480qHz4 = this.LJIIZILJ;
                        if (c1548480qHz4 != null && (c1512440pLrLJ = c1548480qHz4.LJ()) != null && (value2 = c1512440pLrLJ.getValue()) != null) {
                            jLongValue2 = value2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        C1548480qHz c1548480qHz5 = this.LJIIZILJ;
                        if (c1548480qHz5 != null) {
                            strLJIILIIL = c1548480qHz5.LJIILIIL();
                        }
                        adWebViewDownloadManager2.bind(contextLJ, jLongValue2, strLJIILIIL, r8, viewGroup5.hashCode());
                    }
                }
            }
            LIZIZ(sSWebView);
        }
    }

    @Override // X.C1548630qIE
    public final void LJII(Context context, String str, String str2, List<? extends HttpHeader> list) {
        AppDownloader appDownloader = AppDownloader.getInstance();
        AppTaskBuilder appTaskBuilder = new AppTaskBuilder(context, str);
        appTaskBuilder.name(str2);
        appTaskBuilder.monitorScene("ad_rifle_download");
        appTaskBuilder.headers(list);
        appDownloader.addDownloadTask(appTaskBuilder);
    }

    public C19556011Wh(Context context, C1545410qD2 c1545410qD2, C1548500qI1 c1548500qI1, C1548480qHz c1548480qHz, AbsDownloadStatusBarProvider absDownloadStatusBarProvider) {
        super(context, c1548480qHz, c1545410qD2, c1548500qI1, absDownloadStatusBarProvider);
        this.LJIILL = c1545410qD2;
        this.LJIILLIIL = c1548500qI1;
        this.LJIIZILJ = c1548480qHz;
        this.LJIIIZ = C1545550qDG.LIZ(this.LIZJ);
    }
}
