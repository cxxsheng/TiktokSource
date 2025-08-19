package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578900r53 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String tabName, String showArea, String createType, String isOwner, String subType, String channelId, String createAppId) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(showArea, "showArea");
        Intrinsics.checkNotNullParameter(createType, "createType");
        Intrinsics.checkNotNullParameter(isOwner, "isOwner");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(createAppId, "createAppId");
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_message_red_dot_reach", MapsKt__MapsKt.mapOf(TuplesKt.to("tab_name", tabName), TuplesKt.to("show_type", showArea), TuplesKt.to("create_type", createType), TuplesKt.to("is_creator", isOwner), TuplesKt.to("sub_create_type", subType), TuplesKt.to("channel_id", channelId), TuplesKt.to("create_app_id", createAppId)), C274780Aj3.class, Room.class);
    }

    @JvmStatic
    public static final void LIZ(String showType, boolean z, boolean z2, boolean z3, String createType, String subCreateType, String channelId, String createAppId) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(createType, "createType");
        Intrinsics.checkNotNullParameter(subCreateType, "subCreateType");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(createAppId, "createAppId");
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("tab_name", "private_chat");
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_red", obj);
        pairArr[2] = TuplesKt.to("show_type", showType);
        pairArr[3] = TuplesKt.to("create_type", createType);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_creator", obj2);
        pairArr[5] = TuplesKt.to("sub_create_type", subCreateType);
        pairArr[6] = TuplesKt.to("channel_id", channelId);
        pairArr[7] = TuplesKt.to("create_app_id", createAppId);
        if (!z3) {
            str = "0";
        }
        pairArr[8] = TuplesKt.to("join_status", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_message_tab_show", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, Room.class);
    }
}
