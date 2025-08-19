package X;

import com.ss.android.vesdk.internal.jni.TERecScanControlJNI;

/* renamed from: X.0vrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762870vrm extends AbstractC1762710vrW implements InterfaceC1763710vt8 {
    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        long j = this.a;
        if (j != 0) {
            TERecScanControlJNI.nativeDestroy(j);
            this.a = 0L;
        }
    }

    public C1762870vrm(long j) {
    }
}
