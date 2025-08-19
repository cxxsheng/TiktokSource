package X;

import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ko3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532680Ko3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final VEUtils.VEVideoFileInfo LIZ(String strInVideo) {
        Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(strInVideo);
        if (videoFileInfo != null && videoFileInfo.rotation % 180 != 0) {
            int i = videoFileInfo.height;
            videoFileInfo.height = videoFileInfo.width;
            videoFileInfo.width = i;
        }
        return videoFileInfo;
    }
}
