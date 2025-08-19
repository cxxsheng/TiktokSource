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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import org.json.JSONException;

/* renamed from: X.0Vvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractActivityC817640Vvb extends Activity implements InterfaceC811030Vkw, InterfaceC469850INw {
    public WebView a;
    public C0VKN b;
    public AlertDialog c;
    public RelativeLayout d;
    public RelativeLayout e;
    public FrameLayout f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public HandlerC469840INv k;

    @Override // X.InterfaceC811030Vkw
    public final void LIZ(C810990Vks c810990Vks) {
    }

    @Override // X.InterfaceC811030Vkw
    public final void LIZJ() {
    }

    public abstract void LIZLLL();

    public abstract void LJ();

    public View LJFF(ViewGroup viewGroup) {
        return null;
    }

    public abstract void LJI();

    public View LJII(ViewGroup viewGroup) {
        return null;
    }

    public abstract boolean LJIIIIZZ(Intent intent, InterfaceC811030Vkw interfaceC811030Vkw);

    public abstract boolean LJIIIZ();

    public abstract void LJIIJJI(C0VKN c0vkn, C810990Vks c810990Vks);

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public final boolean isDestroyed() {
        try {
            return super.isDestroyed();
        } catch (Throwable unused) {
            return this.i;
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        LJIIJ(-2);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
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
        HandlerC469840INv handlerC469840INv = this.k;
        if (handlerC469840INv != null) {
            QmiHandler.removeMessages2(handlerC469840INv, 100);
        }
    }

    public final void LJIIJ(int i) {
        C810990Vks c810990Vks = new C810990Vks();
        c810990Vks.LIZLLL = "";
        c810990Vks.LIZ = i;
        c810990Vks.LJ = null;
        LJIIJJI(this.b, c810990Vks);
        finish();
    }

    @Override // X.InterfaceC811030Vkw
    public final void LIZIZ(C0VKN c0vkn) {
        this.b = c0vkn;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LJ();
        sb.append("api.snssdk.com");
        sb.append("/oauth/authorize/callback/");
        c0vkn.LJFF = StringBuilderCache.release(sb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, this.b.LJIIIIZZ);
    }

    @Override // X.InterfaceC469850INw
    public final void handleMsg(Message message) throws Throwable {
        if (message.what == 100 && !isFinishing() && !isDestroyed()) {
            C817650Vvc.LIZ(this.f, 8);
            WebView webView = this.a;
            if (webView != null && webView.getVisibility() == 0) {
                return;
            }
            this.j = true;
            LJIIL(-13);
        }
    }

    public final void LJIIL(int i) throws Throwable {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null && alertDialog.isShowing()) {
            return;
        }
        if (this.c == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "tt_bd_open_network_error_dialog", "layout", getPackageName()), null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "bd_open_tv_confirm", "id", getPackageName())), new ACListenerS7S0101000_2(i, this, 65));
            this.c = new AlertDialog.Builder(this).setCancelable(false).setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).create();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0240  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractActivityC817640Vvb.onCreate(android.os.Bundle):void");
    }
}
