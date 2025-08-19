package X;

import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0FQY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQY implements Choreographer.FrameCallback, Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AndroidUiDispatcher a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZLLL();
        AndroidUiDispatcher androidUiDispatcher = this.a;
        synchronized (androidUiDispatcher.c) {
            if (androidUiDispatcher.e.isEmpty()) {
                androidUiDispatcher.a.removeFrameCallback(this);
                androidUiDispatcher.h = false;
            }
        }
    }

    public C0FQY(AndroidUiDispatcher androidUiDispatcher) {
        this.a = androidUiDispatcher;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        QmiHandler.removeCallbacks2(this.a.b, this);
        this.a.LIZLLL();
        AndroidUiDispatcher androidUiDispatcher = this.a;
        synchronized (androidUiDispatcher.c) {
            if (!androidUiDispatcher.h) {
                return;
            }
            androidUiDispatcher.h = false;
            List<Choreographer.FrameCallback> list = androidUiDispatcher.e;
            androidUiDispatcher.e = androidUiDispatcher.f;
            androidUiDispatcher.f = list;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).doFrame(j);
            }
            list.clear();
        }
    }
}
