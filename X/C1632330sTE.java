package X;

import io.reactivex.internal.util.ErrorMode;

/* renamed from: X.0sTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1632330sTE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ErrorMode.values().length];
        LIZ = iArr;
        try {
            iArr[ErrorMode.BOUNDARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[ErrorMode.END.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
