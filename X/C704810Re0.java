package X;

import com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Re0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704810Re0 implements IRecorderFactory {
    @Override // com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory
    public final IRecorder LIZ(RecorderConfig recoderConfig) {
        Intrinsics.checkNotNullParameter(recoderConfig, "recoderConfig");
        return new RecorderImpl(recoderConfig);
    }
}
