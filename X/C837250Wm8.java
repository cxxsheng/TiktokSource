package X;

import android.hardware.Camera;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wm8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837250Wm8 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Camera camera, Cert cert) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        try {
            Camera1Entry.Companion.release(camera, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.bp.cam38", "rel", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1EWE.LIZLLL("CameraUtils", null, e);
        }
    }
}
