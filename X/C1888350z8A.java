package X;

import com.facebook.common.util.TriState;

/* renamed from: X.0z8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1888350z8A {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TriState.values().length];
        LIZ = iArr;
        try {
            iArr[TriState.YES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[TriState.NO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[TriState.UNSET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
