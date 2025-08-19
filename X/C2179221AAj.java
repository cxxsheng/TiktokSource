package X;

import rx.Emitter$BackpressureMode;

/* renamed from: X.1AAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179221AAj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Emitter$BackpressureMode.values().length];
        LIZ = iArr;
        try {
            iArr[Emitter$BackpressureMode.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Emitter$BackpressureMode.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Emitter$BackpressureMode.DROP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[Emitter$BackpressureMode.LATEST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
