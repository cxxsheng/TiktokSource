package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830160xcJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String noticeType, String tabName) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_type", noticeType);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad.topic.PadTopicTabMobHelper", "com.ss.android.ugc.aweme.pad.topic.PadTopicTabMobHelper", "mobNoticeClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String noticeType, String tabName) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_type", noticeType);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad.topic.PadTopicTabMobHelper", "com.ss.android.ugc.aweme.pad.topic.PadTopicTabMobHelper", "mobNoticeShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
