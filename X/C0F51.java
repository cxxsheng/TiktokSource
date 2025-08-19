package X;

import androidx.compose.ui.state.ToggleableState;

/* renamed from: X.0F51, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0F51 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ToggleableState.values().length];
        try {
            iArr[ToggleableState.On.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ToggleableState.Indeterminate.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ToggleableState.Off.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        LIZ = iArr;
    }
}
