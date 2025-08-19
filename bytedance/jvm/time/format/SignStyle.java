package bytedance.jvm.time.format;

/* loaded from: classes49.dex */
public enum SignStyle {
    NORMAL,
    ALWAYS,
    NEVER,
    NOT_NEGATIVE,
    EXCEEDS_PAD;

    public boolean parse(boolean z, boolean z2, boolean z3) {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 4) {
                return true;
            }
            if (z2 || z3) {
                return false;
            }
            return true;
        }
        if (z && z2) {
            return false;
        }
        return true;
    }
}
