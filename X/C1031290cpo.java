package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031290cpo {
    public static int LIZIZ;
    public static final C1031290cpo LIZ = new C1031290cpo();
    public static int LIZJ = -1;

    public static void LIZ(Object obj, VideoItemParams videoItemParams) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (videoItemParams.LJJIJIIJIL() != null) {
            String strOptString = videoItemParams.LJJIJIIJIL().optString("request_id");
            if (!TextUtils.isEmpty(strOptString) && (aweme = videoItemParams.getAweme()) != null) {
                aweme.setRequestId(strOptString);
            }
        }
        if (videoItemParams.mOnInternalEventListener != null && videoItemParams.getAweme() != null && (obj instanceof Integer)) {
            videoItemParams.mOnInternalEventListener.onInternalEvent(new C21629419e5(((Integer) obj).intValue(), videoItemParams.getAweme()));
        }
    }
}
