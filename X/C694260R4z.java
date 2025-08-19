package X;

import Y.AObjectS188S0200000_16;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694260R4z {
    public static final void LIZ(CameraComponentModel videoContext, ICaptureSessionProtoService captureService, C0R56 event, AObjectS188S0200000_16 callback) {
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
        Intrinsics.checkNotNullParameter(captureService, "captureService");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (videoContext.y == 1) {
            captureService.getMediaController().LJFF(new ALambdaS900S0100000_16(captureService, 543));
        }
        if (videoContext.L) {
            String absolutePath = videoContext.j.a.uf().getAbsolutePath();
            IMediaController mediaController = captureService.getMediaController();
            Intrinsics.checkNotNull(absolutePath);
            mediaController.startRecordMp4Async(absolutePath, event.LIZ.value(), callback);
            return;
        }
        String string = event.LIZLLL.getString("record_draft_mp4_path");
        if (string != null && string.length() != 0) {
            captureService.getMediaController().startRecordMp4(string, event.LIZ.value(), callback);
        } else {
            captureService.getMediaController().startRecordAsync(event.LIZ.value(), callback);
        }
    }
}
