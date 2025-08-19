package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.Callable;

/* renamed from: X.0M4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class CallableC566620M4b implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ FeedItemList c;

    public /* synthetic */ CallableC566620M4b(int i, FeedItemList feedItemList, String str) {
        this.a = i;
        this.b = str;
        this.c = feedItemList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String requestId;
        EventMapBuilder eventMapBuilder;
        LogPbBean logPb;
        int i = this.a;
        String str = this.b;
        FeedItemList feedItemList = this.c;
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("request_type", i);
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            if (feedItemList != null && feedItemList.getItems() != null) {
                eventMapBuilderNewBuilder.appendParam("size", feedItemList.getItems().size());
                eventMapBuilderNewBuilder.appendParam("log_pb", feedItemList.getLogPb());
                eventMapBuilder = eventMapBuilderNewBuilder;
                eventMapBuilder.appendParam("request_id", feedItemList.getRequestId());
                eventMapBuilder.builder();
            } else {
                eventMapBuilderNewBuilder.appendParam("is_empty", "true");
                if (feedItemList != null) {
                    requestId = feedItemList.getRequestId();
                } else {
                    requestId = "";
                }
                eventMapBuilderNewBuilder.appendParam("request_id", requestId);
                eventMapBuilder = eventMapBuilderNewBuilder;
                if (feedItemList == null) {
                    logPb = null;
                } else {
                    logPb = feedItemList.getLogPb();
                }
                eventMapBuilder.appendParam("log_pb", logPb);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_profile_list_response_data", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.AwemeEmptyMonitorUtils", "com.ss.android.ugc.aweme.profile.util.AwemeEmptyMonitorUtils", "lambda$mobResponse$3", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/FeedItemList;)Ljava/lang/Object;", ProfileManager.VERSION);
            if (feedItemList != null) {
                CrashlyticsWrapper.log(4, O.C("response:", C566650M4e.LJ(i)), eventMapBuilder.builder().toString());
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.awe22", "lam18res27", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
