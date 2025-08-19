package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388050m7E {
    public static final boolean LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "<this>");
        if (MemoriesAweme.Companion.isSubStory(videoItemParams.getAweme())) {
            return true;
        }
        if (!videoItemParams.LJJJLL() && !videoItemParams.LJJJLIIL()) {
            return true;
        }
        return false;
    }
}
