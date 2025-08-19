package X;

import com.lynx.animax.ability.Event;

/* renamed from: X.1IOL, reason: invalid class name */
/* loaded from: classes49.dex */
public /* synthetic */ class C1IOL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Event.values().length];
        LIZ = iArr;
        try {
            iArr[Event.COMPLETION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Event.START.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Event.REPEAT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[Event.CANCEL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[Event.READY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZ[Event.ERROR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZ[Event.UPDATE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZ[Event.FPS.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZ[Event.COMPOSITION_READY.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZ[Event.TAP_LAYERS.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LIZ[Event.FIRST_FRAME.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
