package X;

import android.util.SparseIntArray;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* renamed from: X.0zAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889710zAM {
    public static C1889730zAO get() {
        int i;
        int i2;
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(1024, 5);
        sparseIntArray.put(2048, 5);
        sparseIntArray.put(4096, 5);
        sparseIntArray.put(8192, 5);
        sparseIntArray.put(16384, 5);
        sparseIntArray.put(32768, 5);
        sparseIntArray.put(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP, 5);
        sparseIntArray.put(131072, 5);
        sparseIntArray.put(262144, 2);
        sparseIntArray.put(524288, 2);
        sparseIntArray.put(1048576, 2);
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            i = 3145728;
        } else if (iMin < 33554432) {
            i = 6291456;
        } else {
            i = 12582912;
        }
        int iMin2 = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin2 < 16777216) {
            i2 = iMin2 / 2;
        } else {
            i2 = (iMin2 / 4) * 3;
        }
        return new C1889730zAO(i, i2, sparseIntArray);
    }
}
