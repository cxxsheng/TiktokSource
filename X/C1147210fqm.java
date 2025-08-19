package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147210fqm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, String groupId, String type, String clickArea, String str) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", groupId);
        eventMapBuilder.appendParam("type", type);
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("show_page", str);
        eventMapBuilder.appendParam("click_area", clickArea);
        eventMapBuilder.appendParam("coins", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobDeletePopupClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZ(int i, int i2, String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("failure_reason", str);
        eventMapBuilder.appendParam("button_type", str2);
        eventMapBuilder.appendParam("to_position", str3);
        eventMapBuilder.appendParam("pop_type", i2);
        eventMapBuilder.appendParam("key", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobClickEvent", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, String str, Long l, String str2, int i2, String str3, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            l = null;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        if ((i3 & 32) != 0) {
            str3 = null;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("type", str);
        eventMapBuilder.appendParam("duration", l);
        eventMapBuilder.appendParam("failure_reason", str2);
        eventMapBuilder.appendParam("pop_type", i2);
        eventMapBuilder.appendParam("key", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_popup_resource", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobResourceEvent", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, Integer num, Long l, String str, String str2, String str3, boolean z) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("duration", l);
        eventMapBuilder.appendParam("error_code", num);
        eventMapBuilder.appendParam("failure_reason", str);
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("pop_type", i2);
        eventMapBuilder.appendParam("key", str3);
        eventMapBuilder.appendParam("is_compensate", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_popup_request", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobRequestEvent", "(ILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V", "0");
    }

    public static void LJ(int i, String str, Long l, String str2, Integer num, int i2, String str3, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            l = null;
        }
        if ((i3 & 16) != 0) {
            num = 0;
        }
        if ((i3 & 64) != 0) {
            str3 = null;
        }
        if ((i3 & 128) != 0) {
            z = false;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("failure_reason", str);
        eventMapBuilder.appendParam("duration", l);
        eventMapBuilder.appendParam("current_tab", str2);
        eventMapBuilder.appendParam("is_retry", num);
        eventMapBuilder.appendParam("pop_type", i2);
        eventMapBuilder.appendParam("key", str3);
        eventMapBuilder.appendParam("is_compensate", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_popup_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "com.ss.android.ugc.aweme.goldbooster.popup.activity.DialogMobHelper", "mobShowEvent", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Z)V", "0");
    }
}
