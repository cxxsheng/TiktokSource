package X;

import com.bytedance.mira.MiraPluginEventListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC458940HsP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        List<MiraPluginEventListener> list = C457700HqP.LIZ().LJII;
        if (list != null && list.size() > 0) {
            Iterator<MiraPluginEventListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onPluginInstallResult(this.a, this.b);
            }
        }
    }

    public RunnableC458940HsP(String str, boolean z) {
        this.a = str;
        this.b = z;
    }
}
