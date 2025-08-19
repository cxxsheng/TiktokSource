package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087Q, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087Q {
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();

    public static void LIZ(Aweme aweme, InterfaceC1659530tB6 feedContext, String str, Integer num, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (aweme == null) {
            return;
        }
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        HashMap<? extends String, ? extends String> mapLIZ = null;
        if (feedEventCardInfo != null) {
            str3 = feedEventCardInfo.extra;
        } else {
            str3 = null;
        }
        try {
            mapLIZ = C596802Eh.LIZ(str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.bul11.bul19", "rloresme", "java/lang/Exception", ProfileManager.VERSION);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("schema", str);
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str2);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("enter_from", feedContext.getFeedParamP().getEventType());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
        if (str != null) {
            Long l = (Long) ((LinkedHashMap) LIZ).get(aweme.getAid());
            if (l != null) {
                eventMapBuilderNewBuilder.appendParam("load_duration", System.currentTimeMillis() - l.longValue());
            }
            Long l2 = (Long) ((LinkedHashMap) LIZIZ).get(aweme.getAid());
            if (l2 != null) {
                eventMapBuilderNewBuilder.appendParam("visible_load_duration", System.currentTimeMillis() - l2.longValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_lynx_holder_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderMobAgent", "com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderMobAgent", "reportLoadResultMessage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
