package X;

import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedBarButtonCoexist;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0Vz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819840Vz9 {
    public static List LIZ(QModel qModel) {
        String eventType;
        VideoItemParams videoItemParams;
        if (!((Boolean) SearchFeedBarButtonCoexist.LIZ.getValue()).booleanValue()) {
            return null;
        }
        C1IUN c1iun = C1IUN.LIZJ;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!c1iun.d(eventType)) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(BottomBarName.RELATED_SEARCH.getNameValue());
    }
}
