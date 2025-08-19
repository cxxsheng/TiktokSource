package X;

import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.vesdk.VEUtils;

/* renamed from: X.0T4B, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4B {
    public static VideoFileInfo LIZ(String str) {
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str);
        if (videoFileInfo == null) {
            return null;
        }
        return EditPageModelExtension.LJIIJ(videoFileInfo);
    }
}
