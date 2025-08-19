package X;

import com.facebook.common.logging.FLog;

/* renamed from: X.0zC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1890770zC4 {
    public int LIZ;
    public int LIZIZ;

    public void reset() {
        this.LIZ = 0;
        this.LIZIZ = 0;
        C1889150z9S.setUsedBytes(0);
    }

    public void increment(int i) {
        this.LIZ++;
        int i2 = this.LIZIZ + i;
        this.LIZIZ = i2;
        C1889150z9S.setUsedBytes(i2);
    }

    public void decrement(int i) {
        int i2;
        int i3 = this.LIZIZ;
        if (i3 >= i && (i2 = this.LIZ) > 0) {
            this.LIZ = i2 - 1;
            this.LIZIZ = i3 - i;
        } else {
            FLog.wtf("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZ));
        }
        C1889150z9S.setUsedBytes(this.LIZIZ);
    }
}
