package X;

import com.ss.android.vesdk.VERecorderCommonCallBack;

/* renamed from: X.0vrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1762710vrW implements VERecorderCommonCallBack {
    public long a;

    public abstract void LJJLJLI();

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onError(int i, int i2, double d, String str) {
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public void onInfo(int i, int i2, double d, String str, Object obj) {
    }

    public final void finalize() throws Throwable {
        super.finalize();
        LJJLJLI();
    }
}
