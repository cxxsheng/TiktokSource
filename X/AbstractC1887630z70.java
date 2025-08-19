package X;

/* renamed from: X.0z70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1887630z70 {
    public static AbstractC1887630z70 FRESCO_DEFAULT_STRATEGY = new AbstractC1887630z70() { // from class: X.0z71
        @Override // X.AbstractC1887630z70
        public boolean isEnableAnimatedOOMOpt() {
            return true;
        }

        @Override // X.AbstractC1887630z70
        public boolean isEnablePostProcessorOOMOpt() {
            return true;
        }

        @Override // X.AbstractC1887630z70
        public void optMemoryWhenAnimatedOOM() {
        }

        @Override // X.AbstractC1887630z70
        public void optMemoryWhenOOM() {
        }

        @Override // X.AbstractC1887630z70
        public void optMemoryWhenPostProcessorOOM() {
        }
    };
    public static AbstractC1887630z70 LIZ;

    public abstract boolean isEnableAnimatedOOMOpt();

    public boolean isEnableOOMOpt() {
        return true;
    }

    public abstract boolean isEnablePostProcessorOOMOpt();

    public abstract void optMemoryWhenAnimatedOOM();

    public abstract void optMemoryWhenOOM();

    public abstract void optMemoryWhenPostProcessorOOM();

    public static AbstractC1887630z70 getStrategy() {
        return LIZ;
    }

    public static void setStrategy(AbstractC1887630z70 abstractC1887630z70) {
        LIZ = abstractC1887630z70;
    }
}
