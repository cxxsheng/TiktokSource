package X;

import com.lynx.animax.base.AnimaXCommand;

/* renamed from: X.0wiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1795470wiM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnimaXCommand.values().length];
        LIZ = iArr;
        try {
            iArr[AnimaXCommand.PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[AnimaXCommand.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[AnimaXCommand.RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[AnimaXCommand.STOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[AnimaXCommand.ON_SHOW.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[AnimaXCommand.ON_HIDE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
