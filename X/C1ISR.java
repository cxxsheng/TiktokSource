package X;

import com.facebook.keyframes.util.VectorCommand;

/* renamed from: X.1ISR, reason: invalid class name */
/* loaded from: classes49.dex */
public /* synthetic */ class C1ISR {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[VectorCommand.ArgFormat.values().length];
        LIZIZ = iArr;
        try {
            iArr[VectorCommand.ArgFormat.RELATIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZIZ[VectorCommand.ArgFormat.ABSOLUTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[VectorCommand.SVGCommand.values().length];
        LIZ = iArr2;
        try {
            iArr2[VectorCommand.SVGCommand.f8167m.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.M.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.q.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.Q.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.c.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.C.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.l.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZ[VectorCommand.SVGCommand.L.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
