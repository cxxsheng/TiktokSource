package X;

import com.facebook.common.memory.MemoryTrimType;

/* renamed from: X.0zCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1890920zCJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MemoryTrimType.values().length];
        LIZ = iArr;
        try {
            iArr[MemoryTrimType.OnCloseToDalvikHeapLimit.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[MemoryTrimType.OnAppBackgrounded.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[MemoryTrimType.OnSystemMemoryCriticallyLowWhileAppInForeground.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[MemoryTrimType.OnSystemLowMemoryWhileAppInForeground.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            LIZ[MemoryTrimType.OnSystemLowMemoryWhileAppInBackground.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
