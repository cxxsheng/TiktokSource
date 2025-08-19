package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC696340RCz {
    public final PreviewSize LIZ;
    public final VESize LIZIZ;
    public final ICameraController LIZJ;
    public final IMediaController LIZLLL;

    public abstract VEDisplaySettings LIZ(int i, boolean z);

    public abstract VESize LIZIZ(int i);

    public abstract float LIZJ(int i);

    public final void LIZLLL(ShortVideoContext shortVideoContext, int i, boolean z) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        VEDisplaySettings vEDisplaySettingsLIZ = LIZ(i, z);
        this.LIZLLL.LJIIL(vEDisplaySettingsLIZ);
        VESize renderSize = vEDisplaySettingsLIZ.getRenderSize();
        Intrinsics.checkNotNullExpressionValue(renderSize, "getRenderSize(...)");
        Keva.getRepo("tool_camera_aspect_ratio").storeInt("camera_aspect_ratio_render_width", renderSize.width);
        Keva.getRepo("tool_camera_aspect_ratio").storeInt("camera_aspect_ratio_render_height", renderSize.height);
        int i2 = vEDisplaySettingsLIZ.getRenderSize().width;
        int i3 = vEDisplaySettingsLIZ.getRenderSize().height;
        if (i == 270 && C0RD4.LIZJ().LIZIZ()) {
            i2 = vEDisplaySettingsLIZ.getRenderSize().height;
            i3 = vEDisplaySettingsLIZ.getRenderSize().width;
        }
        double d = 16;
        int iRound = ((int) Math.round((i2 * 1.0d) / d)) * 16;
        int iRound2 = ((int) Math.round((i3 * 1.0d) / d)) * 16;
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        cameraComponentModel.d = iRound;
        cameraComponentModel.e = iRound2;
        this.LIZLLL.LIZ(iRound, iRound2);
    }

    public AbstractC696340RCz(PreviewSize previewSize, VESize renderSize, ICameraController cameraController, IMediaController mediaController) {
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Intrinsics.checkNotNullParameter(renderSize, "renderSize");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        this.LIZ = previewSize;
        this.LIZIZ = renderSize;
        this.LIZJ = cameraController;
        this.LIZLLL = mediaController;
    }
}
