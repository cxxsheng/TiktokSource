package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0alm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951910alm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Integer num, Long l, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("impl_type", str);
        eventMapBuilderNewBuilder.appendParam("card_type", str2);
        eventMapBuilderNewBuilder.appendParam("load_result", num);
        eventMapBuilderNewBuilder.appendParam("load_time", l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_message_card_load_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.messagecard.utils.EnterpriseCardMobUtils", "com.ss.android.ugc.aweme.enterprise.messagecard.utils.EnterpriseCardMobUtils", "mobEnterpriseMessageCardLoadTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "0");
    }
}
