package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147140fqf {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF = -1;
    public int LJI = -1;
    public int LJII = -1;

    public final void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("platform", this.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_video_share_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "onEventVideoRedPacketShareClick", "()V", "0");
    }

    public final void onEventRedPacketToastClick(String refer) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("refer", refer);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "onEventRedPacketToastClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(int i, String position, String expressionTag, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(expressionTag, "expressionTag");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", C1147190fqk.LIZIZ(z));
        eventMapBuilderNewBuilder.appendParam("position", position);
        eventMapBuilderNewBuilder.appendParam("expression", i);
        eventMapBuilderNewBuilder.appendParam("expression_tag", expressionTag);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_redpacket_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "onEventRedPacketPopupClick", "(ZLjava/lang/String;ILjava/lang/String;)V", "0");
    }
}
