package X;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.audio.VEAudioDataInterface;
import com.ss.android.vesdk.internal.jni.TERecMicControlJNI;

/* renamed from: X.0vrn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762880vrn extends AbstractC1762710vrW implements InterfaceC1762900vrp {
    @Override // X.InterfaceC1762900vrp
    public final int LJJI() {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecMicControlJNI.nativeStopAudioStream(j);
    }

    @Override // X.InterfaceC1762900vrp
    public final int LJJIJIL() {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecMicControlJNI.nativeStartAudioStream(j);
    }

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        long j = this.a;
        if (j != 0) {
            TERecMicControlJNI.nativeDestroy(j);
            this.a = 0L;
        }
    }

    public C1762880vrn(long j) {
    }

    @Override // X.InterfaceC1762900vrp
    public final int LJJLIIJ(VEAudioDataInterface vEAudioDataInterface) {
        long nativeHandle = 0;
        if (this.a == 0) {
            return -112;
        }
        if (vEAudioDataInterface != null) {
            nativeHandle = vEAudioDataInterface.getNativeHandle();
        }
        return TERecMicControlJNI.setAudioInputStream(this.a, nativeHandle);
    }

    @Override // X.InterfaceC1762900vrp
    public final int LJJJLL(C1762890vro c1762890vro) {
        if (this.a == 0) {
            return -112;
        }
        c1762890vro.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("useOutPut", c1762890vro.LIZ);
        tEBundleObtain.setBool("useEffectGraph", c1762890vro.LIZIZ);
        tEBundleObtain.setBool("useMicIn", c1762890vro.LIZJ);
        tEBundleObtain.setBool("useBgm", c1762890vro.LIZLLL);
        tEBundleObtain.setBool("enableEarEcho", c1762890vro.LJ);
        tEBundleObtain.setInt("loudness", c1762890vro.LJFF);
        int iNativeSetMicSettings = TERecMicControlJNI.nativeSetMicSettings(this.a, tEBundleObtain.getHandle());
        tEBundleObtain.recycle();
        return iNativeSetMicSettings;
    }
}
