package X;

import com.facebook.keyframes.model.KFAnimation;

/* renamed from: X.1ERU, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1ERU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KFAnimation.PropertyType.values().length];
        LIZ = iArr;
        try {
            iArr[KFAnimation.PropertyType.ROTATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[KFAnimation.PropertyType.SCALE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[KFAnimation.PropertyType.POSITION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[KFAnimation.PropertyType.X_POSITION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[KFAnimation.PropertyType.Y_POSITION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
