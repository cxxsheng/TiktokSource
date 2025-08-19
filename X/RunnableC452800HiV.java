package X;

import Y.ARunnableS346S0100000_10;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.example.ug.explore.api.widget.guide.configsystem.TSysActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0HiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC452800HiV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TSysActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        ARunnableS346S0100000_10 aRunnableS346S0100000_10 = new ARunnableS346S0100000_10(this, 4);
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            aRunnableS346S0100000_10.run();
        } else {
            TimonTransmit.android_view_View_post(this.a.a, aRunnableS346S0100000_10);
        }
    }

    public RunnableC452800HiV(TSysActivity tSysActivity) {
        this.a = tSysActivity;
    }
}
