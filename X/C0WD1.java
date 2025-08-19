package X;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import defpackage.v2;

/* renamed from: X.0WD1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WD1 implements View.OnLongClickListener {
    public final /* synthetic */ WebView a;

    public C0WD1(WebView webView) {
        this.a = webView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, C0WD1.class.getName());
        return LIZ(this, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.webkit.WebView$HitTestResult] */
    public static boolean LIZ(C0WD1 c0wd1, View view) {
        String simpleName;
        String hitTestResult = "c.s.a.new3.ui.we.SSWebSettings$1";
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(c0wd1.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.new3.ui.we.SSWebSettings$1", "com_ss_android_newmedia_ui_webview_SSWebSettings$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        c0wd1.getClass();
        boolean z = false;
        if (view instanceof WebView) {
            WebView webView = (WebView) view;
            try {
                hitTestResult = webView.getHitTestResult();
                if (hitTestResult != 0 && webView.getSettings() != null && (hitTestResult.getType() == 5 || hitTestResult.getType() == 8)) {
                    String extra = hitTestResult.getExtra();
                    Context context = webView.getContext();
                    if (extra != null && context != null && NetworkUtils.LIZJ(extra)) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setItems(new String[]{context.getString(R.string.__res_0x7f11b890)}, new DialogInterfaceOnClickListenerC830750Wbe(c0wd1, context, extra));
                        builder.show();
                        z = true;
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, hitTestResult, "com_ss_android_newmedia_ui_webview_SSWebSettings$1__onLongClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
