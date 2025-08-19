package X;

import Y.ACallableS128S0200000_35;
import android.content.Context;
import bolts.Task;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766190vx8 implements InterfaceC1767040vyV {
    public final VECameraCapture LIZ;
    public final InterfaceC1761530vpc LIZIZ;

    @Override // X.InterfaceC1767040vyV
    public final void LIZIZ() {
        C1766180vx7.LIZLLL();
    }

    @Override // X.InterfaceC1767040vyV
    public final void LIZLLL(InterfaceC1758550vko listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C1766180vx7.LJ()) {
            CukaieManifest.LJFF().i("CameraCapturePreOpener:setReal VEPictureSizeCallback");
            C1765320vvj c1765320vvj = C1766180vx7.LIZLLL;
            Intrinsics.checkNotNull(c1765320vvj);
            synchronized (c1765320vvj) {
                c1765320vvj.LJ = listener;
                CukaieManifest.LJFF().i("CameraCapturePreOpener:CameraCapturePreOpener VEPictureSizeCallbackCachePlayBack.setReal");
            }
            C1766180vx7.LIZLLL = null;
            PthreadTimer pthreadTimer = C1766180vx7.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            C1766180vx7.LJ = null;
            return;
        }
        this.LIZ.i = listener;
    }

    @Override // X.InterfaceC1767040vyV
    public final void LIZJ(Cert cert) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCapturePreOpener: open camera ");
        sb.append(C1766180vx7.LJ());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (C1766180vx7.LJ()) {
            return;
        }
        C704300RdB.LIZJ().getClass();
        InterfaceC1761530vpc interfaceC1761530vpc = this.LIZIZ;
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZ("camera_open");
        }
        int iLJJIJ = this.LIZ.LJJIJ(cert);
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CameraCapturePreOpener:ret=");
        sb2.append(iLJJIJ);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1767040vyV
    public final C1766200vx9 setCameraStateListener(VEListener.VECameraStateExtListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C1766180vx7.LJ()) {
            CukaieManifest.LJFF().i("CameraCapturePreOpener:setReal VECameraStateExtListener");
            C1766200vx9 c1766200vx9 = C1766180vx7.LIZJ;
            Intrinsics.checkNotNull(c1766200vx9);
            synchronized (c1766200vx9) {
                c1766200vx9.LIZJ = listener;
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraCapturePreOpener:CameraCapturePreOpener ");
                sb.append(((ArrayList) c1766200vx9.LIZIZ).size());
                sb.append(" VECameraStateExtListenerCachePlayBack.setReal");
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                Task.callInBackground(new ACallableS128S0200000_35(c1766200vx9, listener, 6));
            }
            C1766200vx9 c1766200vx92 = C1766180vx7.LIZJ;
            C1766180vx7.LIZJ = null;
            PthreadTimer pthreadTimer = C1766180vx7.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            C1766180vx7.LJ = null;
            return c1766200vx92;
        }
        this.LIZ.setCameraStateListener(listener);
        return null;
    }

    @Override // X.InterfaceC1767040vyV
    public final void setZoomListener(VERecorder.VECameraZoomListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C1766180vx7.LJ()) {
            CukaieManifest.LJFF().i("CameraCapturePreOpener:setReal VECameraZoomListener");
            C1766300vxJ c1766300vxJ = C1766180vx7.LIZIZ;
            Intrinsics.checkNotNull(c1766300vxJ);
            synchronized (c1766300vxJ) {
                c1766300vxJ.LIZIZ = listener;
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraCapturePreOpener:CameraCapturePreOpener ");
                sb.append(((ArrayList) c1766300vxJ.LIZ).size());
                sb.append(" ZoomListenerCachePlayBack.setReal");
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                Task.callInBackground(new ACallableS128S0200000_35(c1766300vxJ, listener, 7));
            }
            C1766180vx7.LIZIZ = null;
            PthreadTimer pthreadTimer = C1766180vx7.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            C1766180vx7.LJ = null;
            return;
        }
        this.LIZ.setZoomListener(listener);
    }

    public C1766190vx8(VECameraCapture cameraCapture, InterfaceC1761530vpc interfaceC1761530vpc) {
        Intrinsics.checkNotNullParameter(cameraCapture, "cameraCapture");
        this.LIZ = cameraCapture;
        this.LIZIZ = interfaceC1761530vpc;
    }

    @Override // X.InterfaceC1767040vyV
    public final void LIZ(Context context, VECameraSettings settings) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (C1766180vx7.LJ()) {
            return;
        }
        InterfaceC1761530vpc interfaceC1761530vpc = this.LIZIZ;
        if (interfaceC1761530vpc != null) {
            interfaceC1761530vpc.LIZIZ("ve_recorder_init_to_camera_init");
        }
        InterfaceC1761530vpc interfaceC1761530vpc2 = this.LIZIZ;
        String[] strArr = {"camera_init"};
        if (interfaceC1761530vpc2 != null) {
            interfaceC1761530vpc2.LIZ((String[]) Arrays.copyOf(strArr, 1));
        }
        this.LIZ.init(context.getApplicationContext(), settings);
        if (interfaceC1761530vpc2 != null) {
            interfaceC1761530vpc2.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
        }
    }
}
