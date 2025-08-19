package X;

import com.ss.android.vesdk.internal.jni.TERecMotionPhotoControlJNI;

/* renamed from: X.0vrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762860vrl extends AbstractC1762710vrW implements InterfaceC1761500vpZ {
    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        long j = this.a;
        if (j != 0) {
            TERecMotionPhotoControlJNI.destroy(j);
            this.a = 0L;
        }
    }

    @Override // X.InterfaceC1761500vpZ
    public final int getCurrentDuration() {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecMotionPhotoControlJNI.getCurrentDuration(j);
    }

    @Override // X.InterfaceC1761500vpZ
    public final int refreshMotionPhoto() {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecMotionPhotoControlJNI.refreshMotionPhoto(j);
    }

    public C1762860vrl(long j) {
    }

    @Override // X.InterfaceC1761500vpZ
    public final int LJJLIIIJ(int i) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecMotionPhotoControlJNI.flush(j, i);
    }
}
