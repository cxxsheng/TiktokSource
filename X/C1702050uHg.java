package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1702050uHg {
    public static final String LIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String str2 = (String) aweme.getOtherParam("ML_VIDEO_ORIGIN_TYPE");
        if (str2 == null) {
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct == null || (str = chanFeedVideoStruct.type) == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return str;
        }
        return str2;
    }

    public static final String LIZIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String str2 = (String) aweme.getOtherParam("ML_VIDEO_TRANS_TYPE");
        if (str2 == null) {
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct == null || (str = chanFeedVideoStruct.type) == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return str;
        }
        return str2;
    }

    public static final void LIZJ(Aweme aweme, String value) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        aweme.putOtherParams("ML_VIDEO_TRANS_TYPE", value);
    }
}
