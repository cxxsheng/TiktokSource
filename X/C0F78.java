package X;

import androidx.compose.animation.EnterExitState;

/* renamed from: X.0F78, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0F78 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EnterExitState.values().length];
        try {
            iArr[EnterExitState.Visible.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnterExitState.PreEnter.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnterExitState.PostExit.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        LIZ = iArr;
    }
}
