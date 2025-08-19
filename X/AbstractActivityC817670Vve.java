package X;

import Y.ACListenerS7S0101000_2;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import org.json.JSONException;

/* renamed from: X.0Vve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractActivityC817670Vve extends Activity implements InterfaceC811120Vl5, C0IO0 {
    public WebView a;
    public SendAuth$Request b;
    public AlertDialog c;
    public RelativeLayout d;
    public RelativeLayout e;
    public FrameLayout f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public AbstractActivityC817670Vve k;
    public HandlerC469880INz l;

    public abstract String LIZ();

    public abstract String LIZIZ();

    public View LIZJ(ViewGroup viewGroup) {
        return null;
    }

    public abstract String LIZLLL();

    public abstract boolean LJ(Intent intent, InterfaceC811120Vl5 interfaceC811120Vl5);

    public abstract boolean LJFF();

    public abstract void LJII(SendAuth$Request sendAuth$Request, SendAuth$Response sendAuth$Response);

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        LJI(-2);
    }

    @Override // android.app.Activity
    public final boolean isDestroyed() {
        try {
            return super.isDestroyed();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdopen.im.BaseBDWebAuthorizeActivity", "isDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
            return this.i;
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdopen.im.BaseBDWebAuthorizeActivity", "com_bytedance_sdk_account_bdopen_impl_BaseBDWebAuthorizeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.i = true;
        WebView webView = this.a;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
            }
            this.a.stopLoading();
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.a, null);
        }
        HandlerC469880INz handlerC469880INz = this.l;
        if (handlerC469880INz != null) {
            QmiHandler.removeMessages2(handlerC469880INz, 100);
        }
    }

    public final void LJI(int i) {
        SendAuth$Response sendAuth$Response = new SendAuth$Response();
        sendAuth$Response.authCode = "";
        sendAuth$Response.errorCode = i;
        sendAuth$Response.LIZ = null;
        LJII(this.b, sendAuth$Response);
        finish();
    }

    @Override // X.C0IO0
    public final void handleMsg(Message message) {
        if (message.what == 100 && !isFinishing() && !isDestroyed()) {
            C817680Vvf.LIZ(this.f, 8);
            WebView webView = this.a;
            if (webView != null && webView.getVisibility() == 0) {
                return;
            }
            this.j = true;
            LJIIIIZZ(-13);
        }
    }

    public final void LJIIIIZZ(int i) {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null && alertDialog.isShowing()) {
            return;
        }
        if (this.c == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "bd_open_network_error_dialog", "layout", getPackageName()), null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "bd_open_tv_confirm", "id", getPackageName())), new ACListenerS7S0101000_2(i, this, 67));
            this.c = new AlertDialog.Builder(this).setCancelable(false).setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).create();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0206  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractActivityC817670Vve.onCreate(android.os.Bundle):void");
    }
}
