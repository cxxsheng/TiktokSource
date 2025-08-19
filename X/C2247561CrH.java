package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247561CrH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        if (str == null) {
            return "";
        }
        if (TextUtils.equals(str, AccountService.LIZLLL().userService().getCurUserId())) {
            return "anchor";
        }
        return "guest";
    }

    public static String LIZ(Long l) {
        long value = AcquaintanceStatus.Friends.getValue();
        if (l != null && l.longValue() == value) {
            return "friends";
        }
        long value2 = AcquaintanceStatus.Private.getValue();
        if (l != null && l.longValue() == value2) {
            return "private";
        }
        long value3 = AcquaintanceStatus.Couples.getValue();
        if (l == null || l.longValue() != value3) {
            long value4 = AcquaintanceStatus.Bosom.getValue();
            if (l != null && l.longValue() == value4) {
                return "double";
            }
            return "";
        }
        return "double";
    }

    public static void LIZJ(FamiliarInviteReportParam reportParam) {
        Intrinsics.checkNotNullParameter(reportParam, "reportParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) reportParam.LIZ());
        eventMapBuilderNewBuilder.appendParam("anchor_id", reportParam.LIZJ);
        eventMapBuilderNewBuilder.appendParam("room_id", reportParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("from_user_id", reportParam.LJIJ);
        eventMapBuilderNewBuilder.appendParam("live_type", reportParam.LJ);
        eventMapBuilderNewBuilder.appendParam("function_type", reportParam.LJFF);
        eventMapBuilderNewBuilder.appendParam("invitation_type", reportParam.LJI);
        eventMapBuilderNewBuilder.appendParam("invite_type", reportParam.LJI);
        eventMapBuilderNewBuilder.appendParam("mp_id", reportParam.LJIJJLI);
        eventMapBuilderNewBuilder.appendParam("action_type", reportParam.LJIIIZ);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        String str = reportParam.LIZ;
        if (str == null) {
            str = "livesdk_anchor_audience_connection_instation_push_click";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, mapBuilder, "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "onCallingClick", "(Lcom/ss/android/ugc/aweme/invite/model/FamiliarInviteReportParam;)V", "0");
    }
}
