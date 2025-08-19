package X;

import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import org.json.JSONObject;

/* renamed from: X.0OZJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZJ implements IExternalCameraControl {
    public IExternalCameraControl.ExternalCameraListener LIZ;

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl
    public final void NoticeSetting(JSONObject jSONObject) {
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl
    public final void unregisterControl() {
        this.LIZ = null;
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl
    public final void registerControl(IExternalCameraControl.ExternalCameraListener externalCameraListener) {
        this.LIZ = externalCameraListener;
    }
}
