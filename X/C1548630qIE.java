package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qIE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1548630qIE extends C1548610qIC {
    public static final String LJIIIIZZ = C1548670qII.class.getSimpleName();

    public final Context LJ() {
        Context context = this.LIZLLL;
        if (context == null) {
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null) {
                return iHostContextDepend.getApplicationContext();
            }
            return null;
        }
        return context;
    }

    @Override // X.InterfaceC1543920qAd
    public void LIZIZ(final SSWebView sSWebView) {
        if (sSWebView != null) {
            sSWebView.setDownloadListener(new DownloadListener() { // from class: X.0qIF
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String url, String userAgent, String str, String str2, long j) {
                    C1548630qIE c1548630qIE = this;
                    Intrinsics.checkExpressionValueIsNotNull(url, "url");
                    String url2 = sSWebView.getUrl();
                    String url3 = sSWebView.getUrl();
                    Intrinsics.checkExpressionValueIsNotNull(userAgent, "userAgent");
                    c1548630qIE.LJFF(url, url2, url3, userAgent);
                }
            });
        }
    }

    @Override // X.InterfaceC1543920qAd
    public void LIZJ(View view, SSWebView sSWebView) {
        if (sSWebView != null) {
            sSWebView.setDownloadListener(null);
        }
    }

    @Override // X.InterfaceC1543920qAd
    public void LIZ(View view, SSWebView sSWebView) {
        ViewGroup statusBarContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        try {
            AbsDownloadStatusBarProvider absDownloadStatusBarProvider = this.LJII;
            if (absDownloadStatusBarProvider == null || (statusBarContainer = absDownloadStatusBarProvider.getStatusBarContainer()) == null) {
                statusBarContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9q);
            }
            if (statusBarContainer != null) {
                statusBarContainer.setVisibility(8);
            }
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
                if (statusBarContainer == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statusBarContainer, R.id.v9o);
                }
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.web.RifleDownloadPresenter", "bindDownload", "java/lang/Throwable", ProfileManager.VERSION);
            String TAG = LJIIIIZZ;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            C0KZV.LIZIZ(TAG);
        }
        LIZIZ(sSWebView);
    }

    public final void LJFF(final String str, final String str2, final String str3, final String str4) {
        Boolean value;
        final Context contextLJ = LJ();
        if (contextLJ != null) {
            C1544560qBf c1544560qBf = this.LJ;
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
            if (!Intrinsics.areEqual(value, Boolean.TRUE) && !TextUtils.isEmpty(str)) {
                AlertDialog.Builder builder = new AlertDialog.Builder(contextLJ);
                builder.setTitle(str);
                builder.setMessage(R.string.__res_0x7f1176c1);
                builder.setNegativeButton(R.string.__res_0x7f114fc0, (DialogInterface.OnClickListener) null);
                builder.setPositiveButton(R.string.__res_0x7f114fc2, new DialogInterface.OnClickListener() { // from class: X.0qIH
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        this.LIZLLL(contextLJ, str, str2, str3, str4);
                    }
                });
                builder.show();
                return;
            }
            LIZLLL(contextLJ, str, str2, str3, str4);
        }
    }

    public final void LJI(String str, String str2, String str3, String str4) {
        Context contextLJ;
        JSONObject jSONObjectLIZ = C1531970prM.LIZ(0L, null, str, str2, str3);
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        String lastPathSegment = uri.getLastPathSegment();
        if (!TextUtils.isEmpty(lastPathSegment)) {
            try {
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    String strOptString = jSONObjectLIZ.optString("label");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "eventJson.optString(\"label\")");
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("ext_json");
                    Intrinsics.checkExpressionValueIsNotNull(jSONObjectOptJSONObject, "eventJson.optJSONObject(\"ext_json\")");
                    if (!TextUtils.isEmpty(strOptString) && (contextLJ = LJ()) != null) {
                        iAppLogDepend.onEventV1(contextLJ, "app_download", "wap_stat", strOptString, "0", 0L, jSONObjectOptJSONObject);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.web.RifleDownloadPresenter", "startWebViewDownload", "java/lang/Throwable", ProfileManager.VERSION);
                String TAG = LJIIIIZZ;
                Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                C0KZV.LIZIZ(TAG);
            }
            Context contextLJ2 = LJ();
            if (contextLJ2 != null) {
                LJII(contextLJ2, str, lastPathSegment, CollectionsKt__CollectionsKt.arrayListOf(new HttpHeader("User-Agent", str4)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[PHI: r0
      0x0039: PHI (r0v22 java.lang.String) = (r0v11 java.lang.String), (r0v27 java.lang.String) binds: [B:34:0x00b0, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJII(android.content.Context r10, java.lang.String r11, java.lang.String r12, java.util.List<? extends com.ss.android.socialbase.downloader.model.HttpHeader> r13) {
        /*
            r9 = this;
            com.ss.android.socialbase.downloader.model.DownloadTask r2 = com.ss.android.socialbase.downloader.downloader.BaseDownloader.with(r10)
            r2.url(r11)
            r2.name(r12)
            java.lang.String r0 = "ad_rifle_download"
            r2.monitorScene(r0)
            com.bytedance.ies.android.rifle.utils.RifleUtils r0 = com.bytedance.ies.android.rifle.utils.RifleUtils.LIZLLL
            r0.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r8 = 0
            java.lang.String r1 = ""
            r3 = 29
            if (r0 < r3) goto L44
            android.content.pm.ApplicationInfo r0 = r10.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            if (r0 < r3) goto L44
            java.lang.String r0 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r10, r0)
            boolean r0 = com.bytedance.ies.android.rifle.utils.RifleUtils.LIZJ(r3)
            if (r0 == 0) goto Lb3
            if (r3 == 0) goto L3a
            java.lang.String r0 = r3.getAbsolutePath()
            if (r0 == 0) goto L3a
        L39:
            r1 = r0
        L3a:
            r2.savePath(r1)
            r2.extraHeaders(r13)
            r2.download()
            return
        L44:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            X.0HjH r0 = com.bytedance.ies.android.rifle.settings.RifleSettingManager.LIZJ
            r0.getClass()
            com.bytedance.ies.android.rifle.settings.RifleSettingManager r0 = X.C453280HjH.LIZ()
            X.0q5w r0 = r0.LIZ()
            if (r0 == 0) goto L98
            boolean r3 = r0.LIZJ()
            r0 = 1
            if (r3 != r0) goto L98
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.Exception -> L64
            goto L71
        L64:
            r7 = move-exception
            java.lang.String r6 = "c.b.ie.a.rif.ut.RifleUtils"
            java.lang.String r4 = "getExternalDownloadPath"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r4, r3, r0)
            r3 = r1
        L71:
            java.lang.String r0 = "mounted"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L7f
            java.lang.String r0 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r8 = android.os.Environment.getExternalStoragePublicDirectory(r0)
        L7f:
            r5.element = r8
            if (r8 == 0) goto L98
            com.bytedance.ies.android.rifle.utils.RifleUtils r0 = com.bytedance.ies.android.rifle.utils.RifleUtils.LIZLLL
            r0.getClass()
            boolean r0 = com.bytedance.ies.android.rifle.utils.RifleUtils.LIZJ(r8)
            if (r0 == 0) goto L98
            java.lang.String r1 = r8.getAbsolutePath()
            java.lang.String r0 = "it.absolutePath"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            goto L3a
        L98:
            java.lang.String r0 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r10, r0)
            r5.element = r0
            boolean r0 = com.bytedance.ies.android.rifle.utils.RifleUtils.LIZJ(r0)
            if (r0 == 0) goto Lb3
            T r0 = r5.element
            java.io.File r0 = (java.io.File) r0
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.getAbsolutePath()
            if (r0 == 0) goto L3a
            goto L39
        Lb3:
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r10)
            java.lang.String r0 = "context.filesDir"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.String r0 = "context.filesDir.absolutePath"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1548630qIE.LJII(android.content.Context, java.lang.String, java.lang.String, java.util.List):void");
    }

    public C1548630qIE(Context context, C1544560qBf c1544560qBf, BDXWebKitModel bDXWebKitModel, BDXLynxKitModel bDXLynxKitModel, AbsDownloadStatusBarProvider absDownloadStatusBarProvider) {
        super(context, c1544560qBf, bDXWebKitModel, bDXLynxKitModel, absDownloadStatusBarProvider);
    }

    public final void LIZLLL(Context context, final String str, final String str2, final String str3, final String str4) {
        if (!(context instanceof Activity)) {
            return;
        }
        if (C524940KbZ.LIZ(context)) {
            LJI(str, str2, str3, str4);
            return;
        }
        C0KSG.LIZ.getClass();
        C0KSG.LIZJ((Activity) context, new C0JYF() { // from class: X.0qIG
            @Override // X.C0JYF
            public final void LIZ(String[] strArr) {
            }

            @Override // X.C0JYF
            public final void onAllGranted() {
                this.LIZ.LJI(str, str2, str3, str4);
            }
        }, "android.permission.WRITE_EXTERNAL_STORAGE");
    }
}
