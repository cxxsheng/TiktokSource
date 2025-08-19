package X;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19rN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21711819rN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TTWebSdk.QuickAppHandler a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ C21710819rD c;

    /* JADX WARN: Type inference failed for: r6v0, types: [X.19rI] */
    @Override // java.lang.Runnable
    public final void run() {
        TTWebSdk.QuickAppHandler quickAppHandler = this.a;
        WebView webView = this.b;
        final ?? r6 = new ValueCallback<TTWebSdk.QuickAppHandler.QuickAppAction>() { // from class: X.19rI
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction quickAppAction) {
                RunnableC21711819rN runnableC21711819rN = this.LIZ;
                runnableC21711819rN.c.LIZIZ(runnableC21711819rN.b, quickAppAction);
            }
        };
        quickAppHandler.getClass();
        try {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(webView.getContext()).create();
            alertDialogCreate.setMessage(webView.getContext().getString(R.string.__res_0x7f11507a));
            alertDialogCreate.setButton(-1, webView.getContext().getString(R.string.__res_0x7f110480), new DialogInterface.OnClickListener() { // from class: X.19rO
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    r6.onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED);
                }
            });
            alertDialogCreate.setButton(-2, webView.getContext().getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.19rP
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    r6.onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_CANCEL);
                }
            });
            alertDialogCreate.setButton(-3, webView.getContext().getString(R.string.__res_0x7f118403), new DialogInterface.OnClickListener() { // from class: X.19rQ
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    r6.onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_COMPLAIN);
                }
            });
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialogCreate, new DialogInterface.OnCancelListener() { // from class: X.19rR
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    r6.onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED);
                }
            });
            alertDialogCreate.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
            C21704119q8.LIZLLL("quick app alert dialog");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebContext$QuickAppHandlerImpl", "allowJumpQuickApp", "java/lang/Exception", ProfileManager.VERSION);
            r6.onReceiveValue(TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("quick app dialog exception: ");
            sb.append(e.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public RunnableC21711819rN(C21710819rD c21710819rD, TTWebSdk.QuickAppHandler quickAppHandler, WebView webView) {
        this.c = c21710819rD;
        this.a = quickAppHandler;
        this.b = webView;
    }
}
