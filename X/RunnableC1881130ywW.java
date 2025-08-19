package X;

import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ywW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1881130ywW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FrameHorizontalScrollView a;

    public RunnableC1881130ywW(FrameHorizontalScrollView frameHorizontalScrollView) {
        this.a = frameHorizontalScrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameHorizontalScrollView frameHorizontalScrollView = this.a;
        frameHorizontalScrollView.i = false;
        frameHorizontalScrollView.k = false;
        if (frameHorizontalScrollView.j) {
            frameHorizontalScrollView.j = false;
            InterfaceC1881150ywY frameScrollListener = frameHorizontalScrollView.getFrameScrollListener();
            if (frameScrollListener != null) {
                frameScrollListener.LIZIZ();
            }
        }
    }
}
