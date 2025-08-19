package X;

import android.view.Surface;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.internal.jni.TERecPlayControlJNI;
import com.ss.android.vesdk.model.VEPrePlayParams;

/* renamed from: X.0vqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762270vqo extends AbstractC1762710vrW implements InterfaceC1761390vpO {
    @Override // X.InterfaceC1761390vpO
    public final void LJIIIIZZ() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecPlayControlJNI.nativeStartFollowingShotPreview(j);
    }

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        long j = this.a;
        if (j != 0) {
            TERecPlayControlJNI.nativeDestroy(j);
            this.a = 0L;
        }
    }

    public C1762270vqo(long j) {
    }

    @Override // X.InterfaceC1761390vpO
    public final int LJJLIL(VEPrePlayParams vEPrePlayParams) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleLJII = C1759740vmj.LJII(vEPrePlayParams);
        int iStartPrePlay = TERecPlayControlJNI.startPrePlay(this.a, tEBundleLJII.getHandle());
        tEBundleLJII.recycle();
        return iStartPrePlay;
    }

    @Override // X.InterfaceC1761390vpO
    public final int LJIIJ(VEVolumeParam vEVolumeParam) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("trackId", null);
        tEBundleObtain.setInt("trackIndex", vEVolumeParam.a);
        tEBundleObtain.setFloat("bgmPlayVolume", vEVolumeParam.b);
        tEBundleObtain.setBool("enhanceSysPlayVolume", vEVolumeParam.c);
        int iNativeSetVolume = TERecPlayControlJNI.nativeSetVolume(this.a, tEBundleObtain.getHandle());
        tEBundleObtain.recycle();
        return iNativeSetVolume;
    }

    @Override // X.InterfaceC1761390vpO
    public final int LJJIL(String str, long j) {
        long j2 = this.a;
        if (j2 == 0) {
            return -112;
        }
        return TERecPlayControlJNI.nativeInitFollowingShotWindow(j2, str, 0L, j);
    }

    @Override // X.InterfaceC1761390vpO
    public final int LJJLIIIJILLIZJL(C1761490vpY c1761490vpY, C1759630vmY c1759630vmY) {
        TEBundle tEBundleObtain;
        long handle = 0;
        if (this.a == 0) {
            return -112;
        }
        if (c1761490vpY != null) {
            tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setBool("Sync", c1761490vpY.LIZ);
            tEBundleObtain.setBool("RebuildTimeline", false);
            handle = tEBundleObtain.getHandle();
        } else {
            tEBundleObtain = null;
        }
        int iStopPrePlay = TERecPlayControlJNI.stopPrePlay(this.a, handle, c1759630vmY);
        if (tEBundleObtain != null) {
            tEBundleObtain.recycle();
        }
        return iStopPrePlay;
    }

    @Override // X.InterfaceC1761390vpO
    public final void LJIIIZ(Surface surface, int i, int i2, boolean z) {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecPlayControlJNI.nativeNotifyFollowShotSurfaceChanged(j, surface, i, i2, z);
    }
}
