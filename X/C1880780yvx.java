package X;

import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* renamed from: X.0yvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880780yvx {
    public static C1884880z2Z LIZ(Throwable th) {
        C1884880z2Z c1884880z2Z = new C1884880z2Z();
        c1884880z2Z.LIZJ(th);
        return c1884880z2Z;
    }

    public static <T> T LIZIZ(DataSource<T> dataSource) throws Throwable {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final C1880770yvw c1880770yvw = new C1880770yvw();
        final C1880770yvw c1880770yvw2 = new C1880770yvw();
        dataSource.subscribe(new DataSubscriber<T>() { // from class: X.0yvv
            @Override // com.facebook.datasource.DataSubscriber
            public final void onProgressUpdate(DataSource<T> dataSource2) {
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<T> dataSource2) {
                countDownLatch.countDown();
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onFailure(DataSource<T> dataSource2) {
                try {
                    c1880770yvw2.LIZ = (T) dataSource2.getFailureCause();
                } finally {
                    countDownLatch.countDown();
                }
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onNewResult(DataSource<T> dataSource2) {
                if (!dataSource2.isFinished()) {
                    return;
                }
                try {
                    c1880770yvw.LIZ = dataSource2.getResult();
                } finally {
                    countDownLatch.countDown();
                }
            }
        }, new Executor() { // from class: X.0yvy
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        });
        countDownLatch.await();
        T t2 = c1880770yvw2.LIZ;
        if (t2 == null) {
            return c1880770yvw.LIZ;
        }
        throw ((Throwable) t2);
    }
}
