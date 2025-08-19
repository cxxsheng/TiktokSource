package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VESize;

/* renamed from: X.0RCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696330RCy {
    public static final /* synthetic */ int LIZ = 0;

    public static PreviewSize LIZ(boolean z) {
        if (z) {
            return new PreviewSize(LIZIZ("camera_aspect_ratio_width", OpenOptimizeTakePhotoMaxW.OPTION_W), LIZIZ("camera_aspect_ratio_height", OpenOptimizeTakePhotoMaxH.OPTION_H));
        }
        return new PreviewSize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
    }

    public static VESize LIZJ(boolean z) {
        if (z) {
            return new VESize(LIZIZ("camera_aspect_ratio_render_width", OpenOptimizeTakePhotoMaxW.OPTION_W), LIZIZ("camera_aspect_ratio_render_height", OpenOptimizeTakePhotoMaxH.OPTION_H));
        }
        return new VESize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
    }

    public static int LIZIZ(String str, int i) {
        return Keva.getRepo("tool_camera_aspect_ratio").getInt(str, i);
    }
}
