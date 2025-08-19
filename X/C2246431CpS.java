package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246431CpS {
    public static Map LIZ() {
        C2246441CpT.a.getClass();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_tag", "local_trigger"), TuplesKt.to("type_tag", "anti_addict"), TuplesKt.to("template_id", String.valueOf(17609L)));
    }

    @JvmStatic
    public static final void LIZIZ(NoticeType noticeType, String clickPosition, String str, String enterMethod) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("notice_type", noticeType.getType()), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("click_position", clickPosition));
        if (str != null) {
            mapMutableMapOf.put("enter_from", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_toast_setting_click", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionMobHelper", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionMobHelper", "reportButtonClickEvent", "(Lcom/ss/android/ugc/aweme/compliance/api/services/antiaddiction/reminder/NoticeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
