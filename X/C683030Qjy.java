package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VEMediaParser;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683030Qjy {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(C1880570yvc resource, C756160Ted metaInfo, String creationId) {
        int i;
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        String string = resource.toString();
        if (SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false)) {
            i = 1080;
        } else {
            i = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        VEMediaParser vEMediaParser = new VEMediaParser();
        vEMediaParser.init(string);
        Bitmap videoFrame = vEMediaParser.getVideoFrame(0, i, (int) (metaInfo.LIZIZ * (i / metaInfo.LIZ)), true);
        vEMediaParser.release();
        if (videoFrame != null) {
            C0SDR c0sdr = C0SDR.LIZ;
            File file = new File(C0SDR.LIZJ(creationId));
            if (C542850LAq.LJIIJ(100, Bitmap.CompressFormat.JPEG, videoFrame, file)) {
                if (!videoFrame.isRecycled()) {
                    videoFrame.recycle();
                }
                return Uri.fromFile(file);
            }
            return null;
        }
        return null;
    }
}
