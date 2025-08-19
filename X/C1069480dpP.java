package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0dpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069480dpP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Aweme aweme) {
        Long lValueOf;
        if (aweme == null) {
            return;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getShareCount());
        } else {
            lValueOf = null;
        }
        EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("feed_panel_share", aweme.getAid(), i, lValueOf));
    }
}
