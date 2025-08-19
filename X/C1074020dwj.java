package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074020dwj {
    public static int LIZ(VideoItemParams videoItemParams) {
        Fragment fragment;
        FragmentActivity activity;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
            Aweme aweme = videoItemParams.getAweme();
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            return c2397141Ilx.LJJJJJL(activity, aweme, eventType);
        }
        return 0;
    }
}
