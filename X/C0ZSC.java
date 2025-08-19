package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.feedback.FeedbackManager;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZSC, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZSC extends FeedbackManager {
    public static final /* synthetic */ int j = 0;

    public final FeedbackCard bl1(long j2) {
        Room room;
        FeedbackCard feedbackCard = (FeedbackCard) ((LinkedHashMap) this.g).get(Long.valueOf(j2));
        if (feedbackCard == null) {
            Map<Long, FeedItem> map = this.b;
            if (map != null) {
                FeedItem feedItem = (FeedItem) ((LinkedHashMap) map).get(Long.valueOf(j2));
                if (feedItem != null && (room = feedItem.getRoom()) != null) {
                    return room.mFeedbackCard;
                }
                return null;
            }
            return null;
        }
        return feedbackCard;
    }

    @Override // com.bytedance.android.livesdk.feedback.FeedbackManager, X.C058R
    public final FeedItem zU0(long j2) {
        FeedItem feedItem = (FeedItem) ((LinkedHashMap) this.b).get(Long.valueOf(j2));
        if (feedItem == null) {
            FeedbackCard feedbackCard = (FeedbackCard) ((LinkedHashMap) this.g).get(Long.valueOf(j2));
            if (feedbackCard != null) {
                feedItem = new FeedItem();
                feedItem.feedbackCard = feedbackCard;
                Room room = feedbackCard.room;
                if (room == null) {
                    room = new Room();
                    room.mFeedbackCard = feedbackCard;
                    room.setId(j2);
                }
                feedItem.setRoom(room);
                this.b.put(Long.valueOf(j2), feedItem);
            } else {
                return null;
            }
        }
        return feedItem;
    }

    @Override // com.bytedance.android.livesdk.feedback.FeedbackManager, X.C058R
    public final void iQ0(long j2, Function1<? super FeedItem, Unit> removeAction) {
        Intrinsics.checkNotNullParameter(removeAction, "removeAction");
        FeedItem feedItemRemove = this.b.remove(Long.valueOf(j2));
        if (feedItemRemove != null) {
            if (C0ZS7.LIZ.getValue().booleanValue()) {
                this.g.remove(Long.valueOf(j2));
            }
            removeAction.invoke(feedItemRemove);
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.FeedbackManager, X.C058R
    public final void hM(long j2, FeedItem feedItem) {
        FeedbackCard feedbackCard;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        if (((LinkedHashMap) this.b).get(Long.valueOf(j2)) == null) {
            this.b.put(Long.valueOf(j2), feedItem);
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZ = "LightFeedbackDataManager";
            monitor.LIZJ("saveRoomFeedback");
            monitor.LIZ(Long.valueOf(j2), "roomId");
            Room room = feedItem.getRoom();
            if (room != null) {
                feedbackCard = room.mFeedbackCard;
            } else {
                feedbackCard = null;
            }
            String jSONString = JsonUtil.toJSONString(feedbackCard);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            monitor.LIZ(jSONString, "feedback");
            monitor.LIZLLL();
        }
    }

    @Override // com.bytedance.android.livesdk.feedback.FeedbackManager, X.C058R
    public final void tj(long j2, Function1<? super FeedItem, Unit> insertAction) {
        FeedbackCard feedbackCard;
        Intrinsics.checkNotNullParameter(insertAction, "insertAction");
        FeedItem feedItem = (FeedItem) ((LinkedHashMap) this.b).get(Long.valueOf(j2));
        if (feedItem != null) {
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZ = "LightFeedbackDataManager";
            monitor.LIZJ("insertRoomFeedback");
            monitor.LIZ(Long.valueOf(j2), "roomId");
            Room room = feedItem.getRoom();
            if (room != null) {
                feedbackCard = room.mFeedbackCard;
            } else {
                feedbackCard = null;
            }
            String jSONString = JsonUtil.toJSONString(feedbackCard);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            monitor.LIZ(jSONString, "feedback");
            monitor.LIZLLL();
            insertAction.invoke(feedItem);
        }
    }
}
