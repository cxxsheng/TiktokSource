package X;

import Y.ACListenerS561S0100000_39;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19556211Wj implements DownloadListener {
    public final /* synthetic */ C19556011Wh a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ WebView c;
    public final /* synthetic */ AdDownloadEventConfig d;
    public final /* synthetic */ AdDownloadController e;
    public final /* synthetic */ DownloadStatusChangeListener f;

    public C19556211Wj(C19556011Wh c19556011Wh, Context context, SSWebView sSWebView, AdDownloadEventConfig adDownloadEventConfig, AdDownloadController adDownloadController, DownloadStatusChangeListener downloadStatusChangeListener) {
        this.a = c19556011Wh;
        this.b = context;
        this.c = sSWebView;
        this.d = adDownloadEventConfig;
        this.e = adDownloadController;
        this.f = downloadStatusChangeListener;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String url, String userAgent, String str, String str2, long j) throws Resources.NotFoundException, NumberFormatException {
        long jLongValue;
        String strLJIILIIL;
        Boolean value;
        boolean z;
        InterfaceC19557011Wr interfaceC19557011Wr;
        IHostContextDepend iHostContextDepend;
        Application application;
        C1512440pLr c1512440pLrLJ;
        Long value2;
        String value3;
        String strLJIILIIL2;
        String strLJIIIIZZ;
        String strLJIILL;
        String value4;
        long j2;
        int iHashCode;
        InterfaceC1545570qDI interfaceC1545570qDI;
        StringParam stringParamLJII;
        C1512440pLr c1512440pLrLJ2;
        Long value5;
        InterfaceC19556911Wq interfaceC19556911Wq;
        ContextProviderFactory contextProviderFactory = this.a.LIZJ;
        if (contextProviderFactory != null && (interfaceC19556911Wq = (InterfaceC19556911Wq) contextProviderFactory.provideInstance(InterfaceC19556911Wq.class)) != null) {
            this.c.getUrl();
            if (interfaceC19556911Wq.LIZ()) {
                return;
            }
        }
        int i = C1531970prM.LIZ;
        C1548480qHz c1548480qHz = this.a.LJIIZILJ;
        if (c1548480qHz != null && (c1512440pLrLJ2 = c1548480qHz.LJ()) != null && (value5 = c1512440pLrLJ2.getValue()) != null) {
            jLongValue = value5.longValue();
        } else {
            jLongValue = 0;
        }
        C1548480qHz c1548480qHz2 = this.a.LJIIZILJ;
        HashMap map = null;
        String string = null;
        if (c1548480qHz2 != null) {
            strLJIILIIL = c1548480qHz2.LJIILIIL();
        } else {
            strLJIILIIL = null;
        }
        Intrinsics.checkExpressionValueIsNotNull(url, "url");
        JSONObject jSONObjectLIZ = C1531970prM.LIZ(jLongValue, strLJIILIIL, url, this.c.getUrl(), this.c.getUrl());
        C1544560qBf c1544560qBf = this.a.LJ;
        if (c1544560qBf != null) {
            BooleanParam booleanParam = c1544560qBf.LIZLLL;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disableDownloadDialog");
                value = null;
            } else {
                value = booleanParam.getValue();
            }
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(value, Boolean.TRUE) && !TextUtils.isEmpty(url)) {
            z = false;
        } else {
            z = true;
        }
        C1548480qHz c1548480qHz3 = this.a.LJIIZILJ;
        if (c1548480qHz3 != null && (c1512440pLrLJ = c1548480qHz3.LJ()) != null && (value2 = c1512440pLrLJ.getValue()) != null && value2.longValue() > 0) {
            C1548480qHz c1548480qHz4 = this.a.LJIIZILJ;
            if (c1548480qHz4 != null && c1548480qHz4.LJIJ()) {
                if (!z) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.b);
                    builder.setTitle(this.a.LJIIIZ.LJ);
                    builder.setMessage("确认要下载此应用吗？");
                    builder.setPositiveButton("确认", new ACListenerS561S0100000_39(this, 12));
                    Resources resources = this.b.getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.__res_0x7f114fc0);
                    }
                    builder.setNegativeButton(string, new DialogInterface.OnClickListener() { // from class: X.11Wm
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            dialogInterface.dismiss();
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
                    return;
                }
                C19556011Wh c19556011Wh = this.a;
                AdDownloadEventConfig adDownloadEventConfig = this.d;
                AdDownloadController adDownloadController = this.e;
                Context contextLJ = c19556011Wh.LJ();
                if (contextLJ == null) {
                    return;
                }
                TTDownloader tTDownloaderInst = TTDownloader.inst(contextLJ.getApplicationContext());
                C19555711We c19555711We = c19556011Wh.LJIIIZ;
                tTDownloaderInst.action(c19555711We.LJIIJ, c19555711We.LIZ, 2, adDownloadEventConfig, adDownloadController);
                return;
            }
            TTDownloader tTDownloaderInst2 = TTDownloader.inst(this.b.getApplicationContext());
            Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst2, "TTDownloader.inst(context.applicationContext)");
            AdWebViewDownloadManager adWebViewDownloadManager = tTDownloaderInst2.getAdWebViewDownloadManager();
            Context context = this.b;
            C19556011Wh c19556011Wh2 = this.a;
            ContextProviderFactory contextProviderFactory2 = c19556011Wh2.LIZJ;
            C1548480qHz c1548480qHz5 = c19556011Wh2.LJIIZILJ;
            if (c1548480qHz5 != null && (stringParamLJII = c1548480qHz5.LJII()) != null) {
                value3 = stringParamLJII.getValue();
            } else {
                value3 = null;
            }
            C1548480qHz c1548480qHz6 = this.a.LJIIZILJ;
            if (c1548480qHz6 != null) {
                strLJIILIIL2 = c1548480qHz6.LJIILIIL();
            } else {
                strLJIILIIL2 = null;
            }
            C1548480qHz c1548480qHz7 = this.a.LJIIZILJ;
            if (c1548480qHz7 != null) {
                strLJIIIIZZ = c1548480qHz7.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            C1548480qHz c1548480qHz8 = this.a.LJIIZILJ;
            if (c1548480qHz8 != null) {
                strLJIILL = c1548480qHz8.LJIILL();
            } else {
                strLJIILL = null;
            }
            C1548480qHz c1548480qHz9 = this.a.LJIIZILJ;
            if (c1548480qHz9 != null) {
                StringParam stringParam = c1548480qHz9.LJIJI;
                if (stringParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadAppIcon");
                }
                value4 = stringParam.getValue();
                if (value4 == null) {
                    value4 = "";
                }
            } else {
                value4 = null;
            }
            if (contextProviderFactory2 != null && (interfaceC1545570qDI = (InterfaceC1545570qDI) contextProviderFactory2.provideInstance(InterfaceC1545570qDI.class)) != null) {
                interfaceC1545570qDI.LIZ();
            }
            if (!TextUtils.isEmpty(userAgent)) {
                map = new HashMap();
                map.put("User-Agent", userAgent);
            }
            try {
                j2 = Long.parseLong(value3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "createDownloadModelForNativeButton", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                j2 = 0;
            }
            AdDownloadModel.Builder builder2 = new AdDownloadModel.Builder();
            builder2.setAdId(j2);
            builder2.setLogExtra(strLJIILIIL2);
            builder2.setDownloadUrl(url);
            builder2.setAppName(strLJIIIIZZ);
            builder2.setAppIcon(value4);
            builder2.setMimeType(str2);
            builder2.setHeaders(map);
            builder2.setExtra(jSONObjectLIZ);
            QuickAppModel.Builder builder3 = new QuickAppModel.Builder();
            builder3.setOpenUrl(strLJIILL);
            builder2.setQuickAppModel(builder3.build());
            AdDownloadModel adDownloadModelBuild = builder2.build();
            Intrinsics.checkExpressionValueIsNotNull(adDownloadModelBuild, "BridgeAppAd.createDownlo…xt, quickAppUrl, appIcon)");
            adDownloadModelBuild.setDeepLink(new DeepLink("", this.c.getUrl(), ""));
            DownloadController downloadController = this.e;
            DownloadStatusChangeListener downloadStatusChangeListener = this.f;
            ViewGroup viewGroup = this.a.LJIIJ;
            if (viewGroup != null) {
                iHashCode = viewGroup.hashCode();
            } else {
                iHashCode = 0;
            }
            adWebViewDownloadManager.tryStartDownload(context, userAgent, z, adDownloadModelBuild, null, downloadController, downloadStatusChangeListener, iHashCode);
            return;
        }
        ContextProviderFactory contextProviderFactory3 = this.a.LIZJ;
        if (contextProviderFactory3 == null || (interfaceC19557011Wr = (InterfaceC19557011Wr) contextProviderFactory3.provideInstance(InterfaceC19557011Wr.class)) == null) {
            return;
        }
        this.c.getUrl();
        Integer numValueOf = Integer.valueOf(interfaceC19557011Wr.LIZ());
        if (numValueOf == null || numValueOf.intValue() == -1) {
            return;
        }
        if (numValueOf.intValue() == 1) {
            C19556011Wh c19556011Wh3 = this.a;
            String url2 = this.c.getUrl();
            String url3 = this.c.getUrl();
            Intrinsics.checkExpressionValueIsNotNull(userAgent, "userAgent");
            c19556011Wh3.LJFF(url, url2, url3, userAgent);
            return;
        }
        if (numValueOf.intValue() != 2 || (iHostContextDepend = C1544500qBZ.LIZLLL) == null || (application = iHostContextDepend.getApplication()) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
    }
}
