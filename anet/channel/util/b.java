package anet.channel.util;

import anet.channel.status.NetworkStatusHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.a.equals(a.b(NetworkStatusHelper.getStatus()))) {
                return;
            }
            ALog.e("awcn.Inet64Util", "startIpStackDetect double check", null, new Object[0]);
            a.b.put(this.a, Integer.valueOf(a.f()));
        } catch (Throwable unused) {
        }
    }

    public b(String str) {
        this.a = str;
    }
}
