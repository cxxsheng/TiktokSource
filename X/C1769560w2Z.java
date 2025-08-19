package X;

import android.hardware.Camera;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.bpea.entry.api.camera.Camera2Entry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769560w2Z extends BdpBpeaServiceImpl implements BdpBpeaCameraService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService
    public final void closeCamera2(CameraDevice cameraDevice, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            Camera2Entry.Companion.close(cameraDevice, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaCameraServiceImpl", "closeCamera2", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaCameraServiceImpl_closeCamera2", tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService
    public final Camera openCamera(int i, String str) {
        TokenCert tokenCertWith;
        Camera cameraOpen = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            cameraOpen = Camera1Entry.Companion.open(i, tokenCertWith);
            return cameraOpen;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaCameraServiceImpl", "opcam", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaCameraServiceImpl_openCamera", tokenCertWith, e);
            return cameraOpen;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService
    public final void releaseCamera(Camera camera, String str) {
        TokenCert tokenCertWith;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        if (camera != null) {
            try {
                Camera1Entry.Companion.release(camera, tokenCertWith);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaCameraServiceImpl", "releaseCamera", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1804870wxW.LIZ.onEvent("BdpBpeaCameraServiceImpl_releaseCamera", tokenCertWith, e);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService
    public final void openCamera2(CameraManager cameraManager, String cameraId, CameraDevice.StateCallback callback, Handler handler, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            Camera2Entry.Companion.openCamera(cameraManager, cameraId, callback, handler, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaCameraServiceImpl", "openCamera2", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW c1804870wxW = C1804870wxW.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpBpeaCameraServiceImpl");
            sb.append("_openCamera2");
            c1804870wxW.onEvent(StringBuilderCache.release(sb), tokenCertWith, e);
        }
    }
}
