package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.minigame.merge.miniapp.util.VideoFullScreenHelper;
import com.minigame.merge.miniapp.util.VideoUtils;
import com.minigame.merge.miniapp.view.FullScreenVideoLayout;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JPO, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JPO extends WebChromeClient {
    public final C495790JPq LIZ;
    public final BdpAppContext LIZIZ;

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        InterfaceC495850JPw interfaceC495850JPw;
        FragmentActivity currentActivity;
        View view;
        AppBrandLogger.d("tmg_NativeWebViewChromeClient", "onHideCustomView ");
        super.onHideCustomView();
        C495790JPq c495790JPq = this.LIZ;
        VideoFullScreenHelper videoFullScreenHelper = c495790JPq.i;
        if (videoFullScreenHelper != null && (interfaceC495850JPw = c495790JPq.d) != null && (currentActivity = interfaceC495850JPw.getAppContext().getCurrentActivity()) != null && (view = videoFullScreenHelper.LIZJ) != null) {
            VideoUtils.LIZLLL(view, true);
            C496360JRv.LJIJI(1, currentActivity, videoFullScreenHelper.LIZ);
            ((LaunchScheduler) videoFullScreenHelper.LIZ.getService(LaunchScheduler.class)).setSavedScreenOrientation(1);
            FullScreenVideoLayout fullScreenVideoLayoutLIZ = videoFullScreenHelper.LIZ(currentActivity);
            fullScreenVideoLayoutLIZ.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(fullScreenVideoLayoutLIZ);
            videoFullScreenHelper.LIZLLL = VideoFullScreenHelper.ScreenDirection.LANDSCAPE;
            videoFullScreenHelper.LIZJ = null;
            videoFullScreenHelper.LIZIZ = null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
    }

    public C0JPO(C495790JPq c495790JPq, BdpAppContext bdpAppContext) {
        this.LIZ = c495790JPq;
        this.LIZIZ = bdpAppContext;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        AppBrandLogger.d("tmg_NativeWebViewChromeClient", "onProgressChanged ", Integer.valueOf(i));
        if (i >= 99) {
            this.LIZ.g.setVisibility(8);
        } else {
            if (!this.LIZ.g.isShown()) {
                this.LIZ.g.setVisibility(0);
            }
            this.LIZ.g.setProgress(i);
        }
        super.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        FragmentActivity currentActivity;
        int i;
        WebChromeClient.CustomViewCallback customViewCallback2;
        boolean z = true;
        AppBrandLogger.d("tmg_NativeWebViewChromeClient", "onShowCustomView ");
        super.onShowCustomView(view, customViewCallback);
        C495790JPq c495790JPq = this.LIZ;
        if (c495790JPq.i == null) {
            c495790JPq.i = new VideoFullScreenHelper(c495790JPq.getMiniAppContext());
        }
        C495790JPq c495790JPq2 = this.LIZ;
        VideoFullScreenHelper videoFullScreenHelper = c495790JPq2.i;
        videoFullScreenHelper.LIZLLL = VideoFullScreenHelper.ScreenDirection.LANDSCAPE;
        InterfaceC495850JPw interfaceC495850JPw = c495790JPq2.d;
        if (interfaceC495850JPw != null && (currentActivity = interfaceC495850JPw.getAppContext().getCurrentActivity()) != null) {
            if (videoFullScreenHelper.LIZJ != null && (customViewCallback2 = videoFullScreenHelper.LIZIZ) != null) {
                customViewCallback2.onCustomViewHidden();
                return;
            }
            videoFullScreenHelper.LIZIZ = customViewCallback;
            videoFullScreenHelper.LIZJ = view;
            VideoFullScreenHelper.ScreenDirection screenDirection = videoFullScreenHelper.LIZLLL;
            if (screenDirection == VideoFullScreenHelper.ScreenDirection.PORTRAIT) {
                i = 1;
            } else if (screenDirection == VideoFullScreenHelper.ScreenDirection.REVERSE_LANDSCAPE) {
                i = 8;
            } else {
                i = 0;
            }
            C496360JRv.LJIJI(i, currentActivity, videoFullScreenHelper.LIZ);
            ((LaunchScheduler) videoFullScreenHelper.LIZ.getService(LaunchScheduler.class)).setSavedScreenOrientation(i);
            FullScreenVideoLayout fullScreenVideoLayoutLIZ = videoFullScreenHelper.LIZ(currentActivity);
            if (fullScreenVideoLayoutLIZ == null) {
                C473260IaP c473260IaP = new C473260IaP("mp_video_fullscreen_error", null, null, null);
                c473260IaP.LIZ.kv("activityIsNull", Boolean.FALSE);
                if (currentActivity.findViewById(R.id.nsl) != null) {
                    z = false;
                }
                c473260IaP.LIZ.kv("viewStubIsNull", Boolean.valueOf(z));
                c473260IaP.LIZ();
                return;
            }
            fullScreenVideoLayoutLIZ.bringToFront();
            fullScreenVideoLayoutLIZ.addView(view);
            fullScreenVideoLayoutLIZ.setVisibility(0);
            fullScreenVideoLayoutLIZ.requestFocus();
            VideoUtils.LIZLLL(view, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        String url = webView.getUrl();
        String name = getClass().getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        boolean z = false;
        try {
            try {
                BdpFileChooseHandler fileChooseHandler = this.LIZ.getFileChooseHandler();
                if (fileChooseHandler != null) {
                    fileChooseHandler.openFileChooser(valueCallback, fileChooserParams);
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.NativeWebViewChromeClient", "com_minigame_merge_miniapp_component_nativeview_NativeWebViewChromeClient_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(url)) {
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return z;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }
}
