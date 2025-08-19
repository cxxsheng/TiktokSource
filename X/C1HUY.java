package X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.1HUY, reason: invalid class name */
/* loaded from: classes48.dex */
public final /* synthetic */ class C1HUY implements Runnable {
    public final /* synthetic */ CountDownLatch a;

    public /* synthetic */ C1HUY(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.countDown();
    }
}
