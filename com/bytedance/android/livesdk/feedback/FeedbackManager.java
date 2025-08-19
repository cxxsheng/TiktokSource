package com.bytedance.android.livesdk.feedback;

import X.C058R;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.Condition;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class FeedbackManager extends C1627510sLS implements C058R {
    public static final /* synthetic */ int i = 0;
    public String e;
    public final CompositeDisposable h;
    public final Map<Long, FeedItem> b = new LinkedHashMap();
    public final List<Long> c = new ArrayList();
    public final Map<Long, FeedItem> d = new LinkedHashMap();
    public final Map<Long, FeedbackCard> f = new LinkedHashMap();
    public final Map<Long, FeedbackCard> g = new LinkedHashMap();

    public FeedbackManager() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.h = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new Action() { // from class: com.bytedance.android.livesdk.feedback.FeedbackManager.1
            @Override // io.reactivex.functions.Action
            public final void run() {
                if (!FeedbackManager.this.c.isEmpty()) {
                    IFeedbackApi iFeedbackApi = (IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class);
                    FeedbackManager feedbackManager = FeedbackManager.this;
                    String str = feedbackManager.e;
                    if (str == null) {
                        str = "";
                    }
                    Observable<C941030aUE<Object>> observableFeedbackUnreadRequest = iFeedbackApi.feedbackUnreadRequest(str, CollectionsKt___CollectionsKt.joinToString$default(feedbackManager.c, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    observableFeedbackUnreadRequest.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(93), 77), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(94), 77));
                }
                FeedbackManager.this.h.dispose();
            }
        }), compositeDisposable);
    }

    public FeedItem zU0(long j) {
        return (FeedItem) ((LinkedHashMap) this.b).get(Long.valueOf(j));
    }

    public final void Zk1(long j, FeedbackCard feedbackCard) {
        Intrinsics.checkNotNullParameter(feedbackCard, "feedbackCard");
        this.g.put(Long.valueOf(j), feedbackCard);
    }

    public void hM(long j, FeedItem feedItem) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        this.b.put(Long.valueOf(j), feedItem);
    }

    public void iQ0(long j, Function1<? super FeedItem, Unit> removeAction) {
        Intrinsics.checkNotNullParameter(removeAction, "removeAction");
        Object obj = ((LinkedHashMap) this.d).get(Long.valueOf(j));
        if (obj != 0) {
            removeAction.invoke(obj);
        }
        this.d.remove(Long.valueOf(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void tj(long j, Function1<? super FeedItem, Unit> insertAction) {
        Intrinsics.checkNotNullParameter(insertAction, "insertAction");
        Object obj = ((LinkedHashMap) this.b).get(Long.valueOf(j));
        if (obj != 0) {
            insertAction.invoke(obj);
            this.d.put(Long.valueOf(j), obj);
        }
        this.b.remove(Long.valueOf(j));
    }

    public final void al1(long j, Bundle bundle) {
        String string;
        Integer num;
        List<Long> list;
        if (bundle != null && (string = bundle.getString("live_preview_feedback_data", null)) != null) {
            try {
                FeedbackCard feedbackCard = (FeedbackCard) GsonHelper.get().fromJson(string, FeedbackCard.class);
                if (feedbackCard != null) {
                    feedbackCard.setFromPreview(true);
                    Condition condition = feedbackCard.condition;
                    if (condition != null && (list = condition.actionIds) != null && list.contains(99L)) {
                        this.f.put(Long.valueOf(j), feedbackCard);
                        return;
                    }
                    FeedItem feedItem = new FeedItem();
                    Integer num2 = feedbackCard.feedbackType;
                    if ((num2 != null && num2.intValue() == 1) || ((num = feedbackCard.feedbackType) != null && num.intValue() == 2)) {
                        feedItem.feedbackCard = feedbackCard;
                        feedItem.type = 21;
                    } else {
                        Room room = new Room();
                        room.mFeedbackCard = feedbackCard;
                        room.setId(j);
                        feedItem.setRoom(room);
                        feedItem.type = 1;
                    }
                    hM(j, feedItem);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.fee372", "sapre4fee", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("FeedbackManager", "parse preview feedback data fail", e);
            }
        }
    }
}
