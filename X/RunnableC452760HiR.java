package X;

import Y.ARunnableS346S0100000_10;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.example.ug.explore.api.widget.guide.configsystem.TSysActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0HiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC452760HiR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TSysActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        if (!C452290Hhg.LIZJ().LJFF.LJFF()) {
            C452290Hhg.LIZJ().LJFF.LIZJ();
            ARunnableS346S0100000_10 aRunnableS346S0100000_10 = new ARunnableS346S0100000_10(this, 3);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                aRunnableS346S0100000_10.run();
            } else {
                TimonTransmit.android_view_View_post(this.a.a, aRunnableS346S0100000_10);
            }
        }
    }

    public RunnableC452760HiR(TSysActivity tSysActivity) {
        this.a = tSysActivity;
    }
}
