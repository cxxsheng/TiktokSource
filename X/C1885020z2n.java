package X;

import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.internal.Supplier;
import com.facebook.datasource.AbstractDataSource;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import java.util.List;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0z2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1885020z2n<T> extends AbstractDataSource<T> {
    public int LJI;
    public DataSource<T> LJII;
    public DataSource<T> LJIIIIZZ;
    public final /* synthetic */ FirstAvailableDataSourceSupplier LJIIIZ;

    public final synchronized DataSource<T> LJI() {
        return this.LJIIIIZZ;
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    public final synchronized T getResult() {
        T result;
        DataSource<T> dataSourceLJI = LJI();
        if (dataSourceLJI != null) {
            result = dataSourceLJI.getResult();
        } else {
            result = null;
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean hasResult() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.facebook.datasource.DataSource r0 = r1.LJI()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto Lf
            boolean r0 = r0.hasResult()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            monitor-exit(r1)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1885020z2n.hasResult():boolean");
    }

    public final Supplier<DataSource<T>> LJFF() {
        if (!isClosed() && this.LJI <= this.LJIIIZ.mDataSourceSuppliers.size()) {
            return this.LJIIIZ.mDataSourceSuppliers.get(this.LJI - 1);
        }
        return null;
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.DataSource
    public final boolean close() {
        synchronized (this) {
            if (!super.close()) {
                return false;
            }
            DataSource<T> dataSource = this.LJII;
            this.LJII = null;
            DataSource<T> dataSource2 = this.LJIIIIZZ;
            this.LJIIIIZZ = null;
            if (dataSource2 != null) {
                dataSource2.close();
            }
            if (dataSource != null) {
                dataSource.close();
                return true;
            }
            return true;
        }
    }

    public final boolean LJIIIZ() {
        DataSource<T> dataSource;
        synchronized (this) {
            dataSource = null;
            if (!isClosed() && this.LJI < this.LJIIIZ.mDataSourceSuppliers.size()) {
                List<Supplier<DataSource<T>>> list = this.LJIIIZ.mDataSourceSuppliers;
                int i = this.LJI;
                this.LJI = i + 1;
                Supplier<DataSource<T>> supplier = list.get(i);
                if (supplier != null) {
                    dataSource = supplier.get();
                }
            }
        }
        if (LJIIIIZZ(dataSource)) {
            if (dataSource != null) {
                dataSource.subscribe(new DataSubscriber<T>() { // from class: X.0z2q
                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onCancellation(DataSource<T> dataSource2) {
                    }

                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onFailure(DataSource<T> dataSource2) {
                        this.LIZ.LJII(dataSource2);
                    }

                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onProgressUpdate(DataSource<T> dataSource2) {
                        this.LIZ.setProgress(Math.max(this.LIZ.getProgress(), dataSource2.getProgress()));
                    }

                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onNewResult(DataSource<T> dataSource2) {
                        DataSource<T> dataSource3;
                        if (dataSource2.hasResult()) {
                            C1885020z2n c1885020z2n = this.LIZ;
                            c1885020z2n.getClass();
                            boolean zIsFinished = dataSource2.isFinished();
                            synchronized (c1885020z2n) {
                                if (dataSource2 == c1885020z2n.LJII && dataSource2 != (dataSource3 = c1885020z2n.LJIIIIZZ)) {
                                    if (dataSource3 != null && !zIsFinished) {
                                        dataSource3 = null;
                                    } else {
                                        c1885020z2n.LJIIIIZZ = dataSource2;
                                    }
                                    if (dataSource3 != null) {
                                        dataSource3.close();
                                    }
                                }
                            }
                            if (dataSource2 == c1885020z2n.LJI()) {
                                c1885020z2n.LIZLLL(null, dataSource2.isFinished());
                                return;
                            }
                            return;
                        }
                        if (dataSource2.isFinished()) {
                            this.LIZ.LJII(dataSource2);
                        }
                    }
                }, CallerThreadExecutor.getInstance());
                return true;
            }
            return false;
        }
        if (dataSource != null) {
            dataSource.close();
            return false;
        }
        return false;
    }

    public C1885020z2n(FirstAvailableDataSourceSupplier firstAvailableDataSourceSupplier) {
        this.LJIIIZ = firstAvailableDataSourceSupplier;
        if (!LJIIIZ()) {
            LIZJ(new RuntimeException("No data source supplier or supplier returned null."));
        }
    }

    public final synchronized boolean LJIIIIZZ(DataSource<T> dataSource) {
        if (isClosed()) {
            return false;
        }
        this.LJII = dataSource;
        return true;
    }

    public final void LJII(DataSource<T> dataSource) {
        synchronized (this) {
            if (!isClosed() && dataSource == this.LJII) {
                this.LJII = null;
                if (dataSource != LJI() && dataSource != null) {
                    dataSource.close();
                }
                if (dataSource.getFailureCause() instanceof OutOfMemoryError) {
                    LIZJ(dataSource.getFailureCause());
                }
                if (!LJIIIZ()) {
                    LIZJ(dataSource.getFailureCause());
                }
            }
        }
    }
}
