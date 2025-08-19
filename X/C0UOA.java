package X;

import com.bytedance.salamander.anniex.ManualState;

/* renamed from: X.0UOA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOA {
    public boolean LIZ;
    public final ManualState LIZIZ = ManualState.DEFAULT;

    public final boolean LIZ() {
        boolean z = this.LIZ;
        if (this.LIZIZ.getValue() != ManualState.DEFAULT.getValue()) {
            if (this.LIZIZ.getValue() == ManualState.ON.getValue()) {
                return true;
            }
            return false;
        }
        return z;
    }

    public C0UOA(boolean z) {
        this.LIZ = z;
    }
}
