package X;

import bolts.Task;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14FR, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14FR {
    public boolean LIZIZ(C1672530tW4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    public void LIZJ(CommonFeedTagManager ability, LabelCandidate labelCandidate, C1050920dLT blockChangedModel) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        Intrinsics.checkNotNullParameter(blockChangedModel, "blockChangedModel");
    }

    public void LIZLLL(CommonFeedTagManager ability, C19422910s4 event) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJ(CommonFeedTagManager ability, FollowStatus status) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(status, "status");
    }

    public void LJI(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
    }

    public abstract void LJII(CommonFeedTagManager commonFeedTagManager, LabelCandidate labelCandidate);

    public void LJIIIIZZ(CommonFeedTagManager ability, String str) {
        Intrinsics.checkNotNullParameter(ability, "ability");
    }

    public void LJIIIZ(VideoItemParams videoItemParams) {
    }

    public abstract TemplateTagView LJIIJ(CommonFeedTagManager commonFeedTagManager, LabelCandidate labelCandidate);

    public Map LJIIJJI(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        return null;
    }

    public abstract boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate);

    public C03UT LIZ() {
        return new C03UT();
    }

    public void LJFF(CommonFeedTagManager ability, final LabelCandidate labelCandidate) {
        VideoItemParams videoItemParamsLIZIZ;
        String str;
        Map<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        if (ability.LIZ().LIZIZ() && (videoItemParamsLIZIZ = ability.LIZIZ()) != null) {
            final Aweme aweme = videoItemParamsLIZIZ.getAweme();
            final String eventType = videoItemParamsLIZIZ.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            Map mapLJIIJJI = LJIIJJI(ability, labelCandidate);
            if (aweme != null) {
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                StaticLabelInfo staticLabelInfo = labelCandidate.staticLabel;
                if (staticLabelInfo != null) {
                    str = staticLabelInfo.trackingInfo;
                } else {
                    str = null;
                }
                C440101gi c440101giLIZIZ = C20274314Eo.LIZIZ(str);
                if (c440101giLIZIZ != null && (mapLIZ = c440101giLIZIZ.LIZ()) != null) {
                    linkedHashMap.putAll(mapLIZ);
                }
                if (mapLJIIJJI != null) {
                    linkedHashMap.putAll(mapLJIIJJI);
                }
                Task.callInBackground(new Callable() { // from class: X.01gk
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_show", (Map<String, String>) C20274314Eo.LIZ(eventType, aweme, labelCandidate, linkedHashMap), "com.ss.android.ugc.aweme.feed.tag.template.utils.TemplateTagTracker", "com.ss.android.ugc.aweme.feed.tag.template.utils.TemplateTagTracker$reportTagShow$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
