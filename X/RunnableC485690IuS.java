package X;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC485690IuS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ IpcBaseCallback b;

    @Override // java.lang.Runnable
    public final void run() {
        C485620IuL.LIZLLL().getLocalPhoneNumber(this.a, this.b);
    }

    public RunnableC485690IuS(String str, IpcBaseCallback ipcBaseCallback) {
        this.a = str;
        this.b = ipcBaseCallback;
    }
}
