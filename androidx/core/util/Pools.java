package androidx.core.util;

/* loaded from: classes8.dex */
public final class Pools {

    public interface Pool<T> {
        T acquire();

        boolean release(T t2);
    }

    public static class SynchronizedPool<T> extends SimplePool<T> {
        public final Object mLock;

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        public T acquire() {
            T t2;
            synchronized (this.mLock) {
                t2 = (T) super.acquire();
            }
            return t2;
        }

        public SynchronizedPool(int i) {
            super(i);
            this.mLock = new Object();
        }

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        public boolean release(T t2) {
            boolean zRelease;
            synchronized (this.mLock) {
                zRelease = super.release(t2);
            }
            return zRelease;
        }
    }

    public static class SimplePool<T> implements Pool<T> {
        public final Object[] mPool;
        public int mPoolSize;

        @Override // androidx.core.util.Pools.Pool
        public T acquire() {
            int i = this.mPoolSize;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.mPool;
            T t2 = (T) objArr[i2];
            objArr[i2] = null;
            this.mPoolSize = i - 1;
            return t2;
        }

        public SimplePool(int i) {
            if (i > 0) {
                this.mPool = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean isInPool(T t2) {
            for (int i = 0; i < this.mPoolSize; i++) {
                if (this.mPool[i] == t2) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(T t2) {
            if (!isInPool(t2)) {
                int i = this.mPoolSize;
                Object[] objArr = this.mPool;
                if (i < objArr.length) {
                    objArr[i] = t2;
                    this.mPoolSize = i + 1;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }
}
