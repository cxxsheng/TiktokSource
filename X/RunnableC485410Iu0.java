package X;

import com.minigame.merge.miniapp.tmatest.TmaTestActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Iu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC485410Iu0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TmaTestActivity a;

    public RunnableC485410Iu0(TmaTestActivity tmaTestActivity) {
        this.a = tmaTestActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.finish();
    }
}
