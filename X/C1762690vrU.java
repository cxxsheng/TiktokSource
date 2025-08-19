package X;

import com.ss.android.vesdk.VEDuetLayout;
import com.ss.android.vesdk.internal.jni.TERecDuetControlJNI;

/* renamed from: X.0vrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762690vrU extends AbstractC1762710vrW implements InterfaceC1762020vqP {
    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        long j = this.a;
        if (j != 0) {
            TERecDuetControlJNI.nativeDestroy(j);
            this.a = 0L;
        }
    }

    public C1762690vrU(long j) {
    }

    @Override // X.InterfaceC1762020vqP
    public final void LJJJJJ(int i) {
        TERecDuetControlJNI.nativeSetImageDuration(this.a, i);
    }

    @Override // X.InterfaceC1762020vqP
    public final void setLoop(boolean z) {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecDuetControlJNI.nativeSetLoop(j, true);
    }

    @Override // X.InterfaceC1762020vqP
    public final void setSpeed(float f) {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecDuetControlJNI.nativeSetSpeed(j, f);
    }

    @Override // X.InterfaceC1762020vqP
    public final void LJJLIIIJL(VEDuetLayout vEDuetLayout) {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecDuetControlJNI.nativeSetDuetLayout(j, vEDuetLayout.ordinal());
    }

    @Override // X.InterfaceC1762020vqP
    public final int LJJLIIIJLJLI(String str, String str2, String str3) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecDuetControlJNI.nativeSet(j, str, str2, str3);
    }
}
