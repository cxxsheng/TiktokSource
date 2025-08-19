package androidx.paging;

import X.C1AJ8;
import X.C1AJF;
import androidx.paging.PageResult;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public abstract class PositionalDataSource<T> extends C1AJ8<Integer, T> {

    public static abstract class LoadInitialCallback<T> {
        public abstract void LIZ(int i, List list);

        public abstract void onResult(List<T> list, int i, int i2);
    }

    public static abstract class LoadRangeCallback<T> {
        public abstract void LIZ(List<T> list);
    }

    @Override // X.C1AJ8
    public final boolean LJI() {
        return false;
    }

    public abstract void LJIIJ(LoadInitialParams loadInitialParams, LoadInitialCallback<T> loadInitialCallback);

    public abstract void LJIIJJI(LoadRangeParams loadRangeParams, LoadRangeCallback<T> loadRangeCallback);

    public static class LoadInitialParams {
        public final int LIZ;
        public final int pageSize;

        public LoadInitialParams(int i, int i2) {
            this.LIZ = i;
            this.pageSize = i2;
        }
    }

    public static class LoadRangeParams {
        public final int loadSize;
        public final int startPosition;

        public LoadRangeParams(int i, int i2) {
            this.startPosition = i;
            this.loadSize = i2;
        }
    }

    public final void LJIIIZ(final int i, final int i2, int i3, final Executor executor, final C1AJF<T> c1ajf) {
        LoadRangeCallback<T> loadRangeCallback = new LoadRangeCallback<T>(this, i, i2, executor, c1ajf) { // from class: X.1AJI
            public final C1AJD<T> LIZ;
            public final int LIZIZ;

            @Override // androidx.paging.PositionalDataSource.LoadRangeCallback
            public final void LIZ(List<T> list) {
                if (!this.LIZ.LIZ()) {
                    this.LIZ.LIZIZ(new PageResult<>(list, 0, 0, this.LIZIZ));
                }
            }

            {
                this.LIZ = new C1AJD<>(this, i, executor, c1ajf);
                this.LIZIZ = i2;
            }
        };
        if (i3 == 0) {
            loadRangeCallback.LIZ(Collections.emptyList());
        } else {
            LJIIJJI(new LoadRangeParams(i2, i3), loadRangeCallback);
        }
    }
}
