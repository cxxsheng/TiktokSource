package X;

import com.lynx.react.bridge.mapbuffer.MapBuffer;

/* renamed from: X.1EmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2295371EmC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MapBuffer.DataType.values().length];
        LIZ = iArr;
        try {
            iArr[MapBuffer.DataType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[MapBuffer.DataType.DOUBLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[MapBuffer.DataType.ARRAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[MapBuffer.DataType.NULL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[MapBuffer.DataType.LONG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[MapBuffer.DataType.INT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZ[MapBuffer.DataType.BOOL.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
