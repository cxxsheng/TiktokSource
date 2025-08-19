package X;

import com.facebook.common.logging.FLog;
import com.facebook.common.memory.MemoryTrimType;

/* renamed from: X.0zBU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890410zBU implements InterfaceC1890420zBV {
    @Override // X.InterfaceC1890420zBV
    public double getTrimRatio(MemoryTrimType memoryTrimType) {
        int i = C1890910zCI.LIZ[memoryTrimType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4 && i != 5) {
                FLog.wtf("BitmapMemoryCacheTrimStrategy", "unknown trim type: %s", memoryTrimType);
                return 0.0d;
            }
            return 1.0d;
        }
        return MemoryTrimType.OnCloseToDalvikHeapLimit.getSuggestedTrimRatio();
    }
}
