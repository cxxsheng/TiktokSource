package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0N96, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N96 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public C0N96(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ALog.e("MallCTPager", this.a);
    }
}
