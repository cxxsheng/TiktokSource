package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21379918ew {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 1) {
                return "open";
            }
            if (num.intValue() == 4) {
                return "no_money";
            }
            if (num.intValue() == 3) {
                return "lost";
            }
            return "";
        }
        return "";
    }

    public static void LIZJ(int i, Boolean bool, String buttonName) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", "incentive_redpacket");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "click_system_msg";
                    }
                } else {
                    str = "check_red_packet_detail";
                }
            } else {
                str = "click_im_card";
            }
        } else {
            str = "open_red_packet";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str2 = "cold_free";
        } else {
            str2 = "go_on";
        }
        eventMapBuilderNewBuilder.appendParam("tag", str2);
        eventMapBuilderNewBuilder.appendParam("button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("red_inner_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "reportRedInnerClickEvent", "(ILjava/lang/Boolean;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, String type, String str, long j, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i2);
        eventMapBuilderNewBuilder.appendParam("duration_ms", j);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_im_red_packet_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "reportRedPacketRequestEvent", "(Ljava/lang/String;ZJILjava/lang/String;)V", "0");
    }

    public static void LIZIZ(Boolean bool, Integer num, String str, int i, String buttonName) {
        String str2;
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", "incentive_redpacket");
        eventMapBuilderNewBuilder.appendParam("pop_name", "open_red");
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        String str3 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_start", str2);
        eventMapBuilderNewBuilder.appendParam("red_status", LIZ(num));
        eventMapBuilderNewBuilder.appendParam("bless_word", str);
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null || numValueOf.intValue() != 2) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_assistant", str3);
        eventMapBuilderNewBuilder.appendParam("button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "reportPopClickEvent", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
