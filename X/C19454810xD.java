package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19454810xD {
    public static final C19454810xD LIZ = new C19454810xD();

    public final void LIZ(FamiliarInviteReportParam familiarInviteReportParam) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) familiarInviteReportParam.LIZ());
        eventMapBuilderNewBuilder.appendParam("anchor_id", familiarInviteReportParam.LIZJ);
        eventMapBuilderNewBuilder.appendParam("room_id", familiarInviteReportParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("from_user_id", familiarInviteReportParam.LJIJ);
        eventMapBuilderNewBuilder.appendParam("show_type", familiarInviteReportParam.LJIJI);
        eventMapBuilderNewBuilder.appendParam("function_type", familiarInviteReportParam.LJFF);
        eventMapBuilderNewBuilder.appendParam("chat_user_type", familiarInviteReportParam.LJIJJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_chat_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "onIMMsgClick", "(Lcom/ss/android/ugc/aweme/invite/model/FamiliarInviteReportParam;)V", "0");
    }

    public final void LIZIZ(FamiliarInviteReportParam familiarInviteReportParam) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) familiarInviteReportParam.LIZ());
        eventMapBuilderNewBuilder.appendParam("anchor_id", familiarInviteReportParam.LIZJ);
        eventMapBuilderNewBuilder.appendParam("room_id", familiarInviteReportParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("from_user_id", familiarInviteReportParam.LJIJ);
        eventMapBuilderNewBuilder.appendParam("show_type", familiarInviteReportParam.LJIJI);
        eventMapBuilderNewBuilder.appendParam("function_type", familiarInviteReportParam.LJFF);
        eventMapBuilderNewBuilder.appendParam("chat_user_type", familiarInviteReportParam.LJIJJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_chat_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "onIMMsgShow", "(Lcom/ss/android/ugc/aweme/invite/model/FamiliarInviteReportParam;)V", "0");
    }

    public final void LIZJ(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.length() != 0 && !map.isEmpty()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "report", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
        }
    }
}
