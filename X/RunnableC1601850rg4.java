package X;

import com.bytedance.live.zdanmaku.DanmakuController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: X.0rg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1601850rg4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1601800rfz a;

    public RunnableC1601850rg4(C1601800rfz c1601800rfz) {
        this.a = c1601800rfz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DanmakuController<T> danmakuController = this.a.LJI;
        ((LinkedList) danmakuController.LJ).clear();
        ((LinkedBlockingDeque) danmakuController.LIZJ).clear();
    }
}
