package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.01y1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC547401y1 implements Runnable {
    public static final RunnableC547401y1 a = new RunnableC547401y1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "预加载触发", 0));
    }
}
