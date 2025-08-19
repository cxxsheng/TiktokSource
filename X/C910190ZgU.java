package X;

import com.bytedance.android.live.ai.api.InferResponse;

/* renamed from: X.0ZgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910190ZgU extends InferResponse {
    public final boolean LJFF;
    public final int LJI;

    public C910190ZgU() {
        this(false, false, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C910190ZgU(boolean z, boolean z2, int i) {
        int i2;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        super(z, false, 30);
        this.LJFF = z2;
        this.LJI = i2;
    }
}
