package X;

import androidx.fragment.app.SpecialEffectsController;

/* renamed from: X.1E9F, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1E9F {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[SpecialEffectsController.Operation.LifecycleImpact.values().length];
        LIZIZ = iArr;
        try {
            iArr[SpecialEffectsController.Operation.LifecycleImpact.ADDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZIZ[SpecialEffectsController.Operation.LifecycleImpact.REMOVING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZIZ[SpecialEffectsController.Operation.LifecycleImpact.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[SpecialEffectsController.Operation.State.values().length];
        LIZ = iArr2;
        try {
            iArr2[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[SpecialEffectsController.Operation.State.GONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZ[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
