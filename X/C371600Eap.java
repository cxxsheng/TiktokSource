package X;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D;

/* renamed from: X.0Eap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C371600Eap {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VelocityTracker1D.Strategy.values().length];
        try {
            iArr[VelocityTracker1D.Strategy.Impulse.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VelocityTracker1D.Strategy.Lsq2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        LIZ = iArr;
    }
}
