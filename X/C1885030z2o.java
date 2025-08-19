package X;

import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.datasource.AbstractDataSource;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0z2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1885030z2o<T> extends AbstractDataSource<T> {
    public ArrayList<DataSource<T>> LJI;
    public int LJII;
    public int LJIIIIZZ;
    public AtomicInteger LJIIIZ;
    public Throwable LJIIJ;
    public final /* synthetic */ C1885010z2m LJIIJJI;

    public final synchronized DataSource<T> LJIIIIZZ() {
        return LJII(this.LJII);
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    public final synchronized T getResult() {
        T result;
        if (this.LJIIJJI.LIZIZ) {
            LJFF();
        }
        DataSource<T> dataSourceLJIIIIZZ = LJIIIIZZ();
        if (dataSourceLJIIIIZZ != null) {
            result = dataSourceLJIIIIZZ.getResult();
        } else {
            result = null;
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean hasResult() {
        /*
            r1 = this;
            monitor-enter(r1)
            X.0z2m r0 = r1.LJIIJJI     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto La
            r1.LJFF()     // Catch: java.lang.Throwable -> L1b
        La:
            com.facebook.datasource.DataSource r0 = r1.LJIIIIZZ()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L18
            boolean r0 = r0.hasResult()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            monitor-exit(r1)
            return r0
        L1b:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1885030z2o.hasResult():boolean");
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    public final boolean close() {
        if (this.LJIIJJI.LIZIZ) {
            LJFF();
        }
        synchronized (this) {
            if (!super.close()) {
                return false;
            }
            ArrayList<DataSource<T>> arrayList = this.LJI;
            this.LJI = null;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    DataSource<T> dataSource = arrayList.get(i);
                    if (dataSource != null) {
                        dataSource.close();
                    }
                }
                return true;
            }
            return true;
        }
    }

    public final void LJFF() {
        if (this.LJIIIZ != null) {
            return;
        }
        synchronized (this) {
            if (this.LJIIIZ == null) {
                this.LJIIIZ = new AtomicInteger(0);
                int size = this.LJIIJJI.LIZ.size();
                this.LJIIIIZZ = size;
                this.LJII = size;
                this.LJI = new ArrayList<>(size);
                for (final int i = 0; i < size; i++) {
                    DataSource<T> dataSource = this.LJIIJJI.LIZ.get(i).get();
                    this.LJI.add(dataSource);
                    dataSource.subscribe(new DataSubscriber<T>(i) { // from class: X.0z2p
                        public final int LIZ;

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onCancellation(DataSource<T> dataSource2) {
                        }

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onFailure(DataSource<T> dataSource2) {
                            this.LIZIZ.LJIIIZ(this.LIZ, dataSource2);
                        }

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onProgressUpdate(DataSource<T> dataSource2) {
                            if (this.LIZ == 0) {
                                this.LIZIZ.setProgress(dataSource2.getProgress());
                            }
                        }

                        @Override // com.facebook.datasource.DataSubscriber
                        public final void onNewResult(DataSource<T> dataSource2) {
                            Throwable th;
                            boolean z;
                            int i2;
                            if (dataSource2.hasResult()) {
                                C1885030z2o c1885030z2o = this.LIZIZ;
                                int i3 = this.LIZ;
                                c1885030z2o.getClass();
                                boolean zIsFinished = dataSource2.isFinished();
                                synchronized (c1885030z2o) {
                                    int i4 = c1885030z2o.LJII;
                                    if (dataSource2 == c1885030z2o.LJII(i3) && i3 != c1885030z2o.LJII) {
                                        if (c1885030z2o.LJIIIIZZ() == null || (zIsFinished && i3 < c1885030z2o.LJII)) {
                                            c1885030z2o.LJII = i3;
                                            i2 = i3;
                                        } else {
                                            i2 = i4;
                                        }
                                        while (i4 > i2) {
                                            DataSource<T> dataSourceLJI = c1885030z2o.LJI(i4);
                                            if (dataSourceLJI != null) {
                                                dataSourceLJI.close();
                                            }
                                            i4--;
                                        }
                                    }
                                }
                                if (dataSource2 == c1885030z2o.LJIIIIZZ()) {
                                    if (i3 == 0 && dataSource2.isFinished()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c1885030z2o.LIZLLL(null, z);
                                }
                                if (c1885030z2o.LJIIIZ.incrementAndGet() == c1885030z2o.LJIIIIZZ && (th = c1885030z2o.LJIIJ) != null) {
                                    c1885030z2o.LIZJ(th);
                                    return;
                                }
                                return;
                            }
                            if (dataSource2.isFinished()) {
                                this.LIZIZ.LJIIIZ(this.LIZ, dataSource2);
                            }
                        }

                        {
                            this.LIZ = i;
                        }
                    }, CallerThreadExecutor.getInstance());
                    if (dataSource.hasResult()) {
                        break;
                    }
                }
            }
        }
    }

    public C1885030z2o(C1885010z2m c1885010z2m) {
        this.LJIIJJI = c1885010z2m;
        if (!c1885010z2m.LIZIZ) {
            LJFF();
        }
    }

    public final synchronized DataSource<T> LJI(int i) {
        DataSource<T> dataSource;
        ArrayList<DataSource<T>> arrayList = this.LJI;
        dataSource = null;
        if (arrayList != null && i < arrayList.size()) {
            dataSource = this.LJI.set(i, null);
        }
        return dataSource;
    }

    public final synchronized DataSource<T> LJII(int i) {
        DataSource<T> dataSource;
        ArrayList<DataSource<T>> arrayList = this.LJI;
        if (arrayList != null && i < arrayList.size()) {
            dataSource = this.LJI.get(i);
        } else {
            dataSource = null;
        }
        return dataSource;
    }

    public final void LJIIIZ(int i, DataSource<T> dataSource) {
        DataSource<T> dataSourceLJI;
        Throwable th;
        synchronized (this) {
            if (dataSource != LJIIIIZZ()) {
                if (dataSource == LJII(i)) {
                    dataSourceLJI = LJI(i);
                } else {
                    dataSourceLJI = dataSource;
                }
                if (dataSourceLJI != null) {
                    dataSourceLJI.close();
                }
            }
        }
        if (i == 0) {
            this.LJIIJ = dataSource.getFailureCause();
        }
        if (this.LJIIIZ.incrementAndGet() == this.LJIIIIZZ && (th = this.LJIIJ) != null) {
            LIZJ(th);
        }
    }
}
