package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.108v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192402108v {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_cinema");
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", sectionName);
        eventMapBuilderNewBuilder.appendParam("is_login", Boolean.valueOf(AccountProxyService.userService().isLogin()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_episode_order_all_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobOnClickAppointmentAll", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_detail", toast);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_episode_order_all_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobOnClickAppointmentAllToastShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LJI(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_cinema");
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_vajra_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobVajraClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(int i, long j, String appointmentType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(appointmentType, "appointmentType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status_code", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("appointment_type", appointmentType);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cancel", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_limited_time_free_appointment_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobLimitedTimeFreeAppointmentStatus", "(IJLjava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(int i, long j, String appointmentType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(appointmentType, "appointmentType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status_code", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("appointment_type", appointmentType);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cancel", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_new_year_show_appointment_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobNewYearShowAppointmentStatus", "(IJLjava/lang/String;Z)V", "0");
    }

    public static void LJ(int i, String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_detail", str4);
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", str2);
        eventMapBuilderNewBuilder.appendParam("id", str);
        eventMapBuilderNewBuilder.appendParam("data_type", i);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_episode_order_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobOnOrderToast", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String eventName, int i, String str, String str2, String sectionName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_cinema");
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", sectionName);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, str2);
        eventMapBuilderNewBuilder.appendParam("id", str);
        eventMapBuilderNewBuilder.appendParam("data_type", i);
        eventMapBuilderNewBuilder.appendParam("is_login", Boolean.valueOf(AccountProxyService.userService().isLogin()));
        for (Map.Entry entry : params.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobOrderOrCancelAppointment", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
