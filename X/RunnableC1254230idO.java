package X;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0idO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1254230idO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    public RunnableC1254230idO(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.a, "流量海关：跳出行为未匹配任何规则票据，被拦截", 0));
    }
}
