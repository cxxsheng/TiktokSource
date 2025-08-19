package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TEFrameSizei;
import java.util.List;

/* renamed from: X.0vzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1767810vzk implements InterfaceC1768170w0K {
    public final /* synthetic */ TECameraServer LIZ;

    public C1767810vzk(TECameraServer tECameraServer) {
        this.LIZ = tECameraServer;
    }

    public final TEFrameSizei LIZ(List<TEFrameSizei> list) {
        InterfaceC628420Oe5 interfaceC628420Oe5 = this.LIZ.mPreviewSizeCallback;
        TEFrameSizei previewSize = null;
        if (interfaceC628420Oe5 != null) {
            try {
                previewSize = interfaceC628420Oe5.getPreviewSize(list);
                return previewSize;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraServer$49", "getPreviewSize", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZIZ("TECameraServer", O.C("select preview size from client err: ", e.getMessage()));
            }
        }
        return previewSize;
    }
}
