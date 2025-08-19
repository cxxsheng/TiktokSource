package X;

import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.utils.RomUtils;

/* renamed from: X.1HmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2372031HmY {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[CapabilityType.values().length];
        LIZIZ = iArr;
        try {
            iArr[CapabilityType.CPU_FREQ_MAX.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZIZ[CapabilityType.GPU_FREQ_MAX.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZIZ[CapabilityType.BUS_FREQ_MAX.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZIZ[CapabilityType.UFS_FREQ_MAX.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZIZ[CapabilityType.CPU_FREQ_MIN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            LIZIZ[CapabilityType.GPU_FREQ_MIN.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            LIZIZ[CapabilityType.BUS_FREQ_MIN.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            LIZIZ[CapabilityType.UFS_FREQ_MIN.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            LIZIZ[CapabilityType.CPU_AFFINITY.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LIZIZ[CapabilityType.TASK_PRIORITY.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LIZIZ[CapabilityType.PRESET_SCENE.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            LIZIZ[CapabilityType.THUMB_FETCH.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            LIZIZ[CapabilityType.VIBRATE_ENHANCE.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            LIZIZ[CapabilityType.NETWORK_ENHANCE.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        int[] iArr2 = new int[RomUtils.a.values().length];
        LIZ = iArr2;
        try {
            iArr2[RomUtils.a.SS.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            LIZ[RomUtils.a.CHRY.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            LIZ[RomUtils.a.OP.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            LIZ[RomUtils.a.VO.ordinal()] = 4;
        } catch (NoSuchFieldError unused18) {
        }
    }
}
