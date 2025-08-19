package X;

/* renamed from: X.0zBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1890700zBx {
    public static AbstractC1890700zBx FRESCO_DEFAULT_STRATEGY = new AbstractC1890700zBx() { // from class: X.0zC7
        @Override // X.AbstractC1890700zBx
        public int AdjustAnimBitmapMemoryCacheSize(int i) {
            return i;
        }

        @Override // X.AbstractC1890700zBx
        public int AdjustBigBitmapMemoryCacheSize(int i) {
            return i;
        }

        @Override // X.AbstractC1890700zBx
        public int AdjustEncodeMemoryCacheSize(int i) {
            return i;
        }

        @Override // X.AbstractC1890700zBx
        public int AdjustNormalBitmapMemoryCacheSize(int i) {
            return i;
        }

        @Override // X.AbstractC1890700zBx
        public int AdjustPrefetchBitmapMemoryCacheSize(int i) {
            return i;
        }
    };
    public static AbstractC1890700zBx LIZ;

    public abstract int AdjustAnimBitmapMemoryCacheSize(int i);

    public abstract int AdjustBigBitmapMemoryCacheSize(int i);

    public abstract int AdjustEncodeMemoryCacheSize(int i);

    public abstract int AdjustNormalBitmapMemoryCacheSize(int i);

    public abstract int AdjustPrefetchBitmapMemoryCacheSize(int i);

    public static AbstractC1890700zBx getStrategy() {
        return LIZ;
    }

    public static void setStrategy(AbstractC1890700zBx abstractC1890700zBx) {
        LIZ = abstractC1890700zBx;
    }
}
