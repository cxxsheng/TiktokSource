package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693230u3S {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(VideoItemParams model) {
        String seriesTabInsertType;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!TextUtils.equals(model.getEventType(), "homepage_playlet_stream") && !TextUtils.equals(model.getEventType(), "playlet_center_page_stream")) {
            return false;
        }
        Aweme aweme = model.getAweme();
        if (aweme != null) {
            seriesTabInsertType = aweme.getSeriesTabInsertType();
        } else {
            seriesTabInsertType = null;
        }
        if (!TextUtils.equals(seriesTabInsertType, "this_episode") && !TextUtils.equals(seriesTabInsertType, "next_episode")) {
            return false;
        }
        return true;
    }
}
