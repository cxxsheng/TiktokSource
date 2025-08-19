package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791790Uv0 {
    @JvmStatic
    public static boolean LIZ(VideoItemParams videoItemParams, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (videoItemParams.getEventType().equals("homepage_hot") || videoItemParams.LJJL() || videoItemParams.LLIIIILZ()) {
            return false;
        }
        Aweme aweme = videoItemParams.getAweme();
        if ((aweme != null && aweme.getAwemeType() == 112) || (viewHolder instanceof InterfaceC791800Uv1)) {
            return false;
        }
        return true;
    }
}
