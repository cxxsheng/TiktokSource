package androidx.recyclerview.widget;

import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import java.util.concurrent.Executor;

/* loaded from: classes45.dex */
public final class AsyncDifferConfig<T> {
    public final Executor LIZ;
    public final Executor mBackgroundThreadExecutor;
    public final DiffUtil.ItemCallback<T> mDiffCallback;

    public Executor getBackgroundThreadExecutor() {
        return this.mBackgroundThreadExecutor;
    }

    public DiffUtil.ItemCallback<T> getDiffCallback() {
        return this.mDiffCallback;
    }

    /* loaded from: classes14.dex */
    public static final class Builder<T> {
        public static final Object LIZLLL = new Object();
        public static Executor LJ = null;
        public Executor LIZ;
        public Executor LIZIZ;
        public final DiffUtil.ItemCallback<T> LIZJ;

        public AsyncDifferConfig<T> build() {
            if (this.LIZIZ == null) {
                synchronized (LIZLLL) {
                    if (LJ == null) {
                        LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2);
                    }
                }
                this.LIZIZ = LJ;
            }
            return new AsyncDifferConfig<>(this.LIZJ, this.LIZ, this.LIZIZ);
        }

        public Builder<T> setBackgroundThreadExecutor(Executor executor) {
            this.LIZIZ = executor;
            return this;
        }

        public Builder(DiffUtil.ItemCallback<T> itemCallback) {
            this.LIZJ = itemCallback;
        }
    }

    public AsyncDifferConfig(DiffUtil.ItemCallback itemCallback, Executor executor, Executor executor2) {
        this.LIZ = executor;
        this.mBackgroundThreadExecutor = executor2;
        this.mDiffCallback = itemCallback;
    }
}
