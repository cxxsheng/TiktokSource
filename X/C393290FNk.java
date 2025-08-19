package X;

import androidx.compose.ui.window.SecureFlagPolicy;

/* renamed from: X.0FNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final /* synthetic */ class C393290FNk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SecureFlagPolicy.values().length];
        try {
            iArr[SecureFlagPolicy.SecureOff.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SecureFlagPolicy.SecureOn.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SecureFlagPolicy.Inherit.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        LIZ = iArr;
    }
}
