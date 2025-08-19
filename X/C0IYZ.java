package X;

import android.content.Context;
import com.bytedance.bdp.app.interactgame.process.ipc.mini.InteractChildProcessInnerIpcProvider;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IYZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    public C0IYZ(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InteractLaunchInfoPool interactLaunchInfoPool = InteractLaunchInfoPool.LIZ;
        Context context = this.a;
        synchronized (interactLaunchInfoPool) {
            if (ProcessUtil.checkProcessExist(context, InteractLaunchInfoPool.LIZJ().processName)) {
                ((InteractChildProcessInnerIpcProvider) InteractLaunchInfoPool.LIZJ().getBdpIpc().create(InteractChildProcessInnerIpcProvider.class)).preloadSubProcess();
            } else {
                InteractLaunchInfoPool.LJFF(context, InteractLaunchInfoPool.LIZJ());
            }
        }
    }
}
