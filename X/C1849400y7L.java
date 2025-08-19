package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849400y7L {
    public static int LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return 0;
        }
        int i = aweme.shareBtnRecallType;
        C968700bCr c968700bCr = C968710bCs.LIZ;
        if (ImDebugShareBtnSetting.LIZ() > 0) {
            return ImDebugShareBtnSetting.LIZ();
        }
        return i;
    }
}
