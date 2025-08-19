package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.ttvideoengine.model.VideoModel;

/* renamed from: X.13at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080813at {
    public static IPlayerExperiment LIZ() {
        return SimPlayerConfigCenter.instance().LIZ();
    }

    public static boolean LIZIZ(VideoModel videoModel) {
        if (videoModel.getCodecs() == null) {
            return false;
        }
        for (String str : videoModel.getCodecs()) {
            if (TextUtils.equals(str, "bytevc1")) {
                return true;
            }
        }
        return false;
    }
}
