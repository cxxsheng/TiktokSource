package X;

import androidx.fragment.app.SpecialEffectsController;

/* renamed from: X.1E9K, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1E9K {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SpecialEffectsController.Operation.State.values().length];
        LIZ = iArr;
        try {
            iArr[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
