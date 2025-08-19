package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576760r1b {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        WRDSSettingItem<IntercomChangeSyncData> wRDSSettingItemAl1;
        IntercomChangeSyncData intercomChangeSyncDataLIZJ;
        C1580630r7q c1580630r7qLJFF = C1578090r3k.LJFF();
        if (c1580630r7qLJFF != null && (wRDSSettingItemAl1 = c1580630r7qLJFF.al1()) != null && (intercomChangeSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null && intercomChangeSyncDataLIZJ.isInIntercom()) {
            return true;
        }
        return false;
    }

    public static Map LIZ(IBaseLiveMessage iBaseLiveMessage) {
        IPublicScreenMessage iPublicScreenMessage;
        String userId;
        String str;
        IBaseUser userInMessage;
        if (iBaseLiveMessage instanceof IPublicScreenMessage) {
            iPublicScreenMessage = (IPublicScreenMessage) iBaseLiveMessage;
        } else {
            iPublicScreenMessage = null;
        }
        String str2 = "";
        if (iPublicScreenMessage == null || (userInMessage = iPublicScreenMessage.getUserInMessage()) == null || (userId = userInMessage.getUserId()) == null) {
            userId = "";
        }
        if (iBaseLiveMessage instanceof InterfaceC1586800rHn) {
            str2 = "private_chat";
            str = "reply";
        } else {
            str = "create";
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("comment_user_id", userId), TuplesKt.to("msg_type", str2), TuplesKt.to("event_user_type", str));
    }

    public static void LIZJ(String commentId, String function_level, String function_list, Map extra) {
        String str;
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(function_level, "function_level");
        Intrinsics.checkNotNullParameter(function_list, "function_list");
        Intrinsics.checkNotNullParameter(extra, "extra");
        HashMap map = new HashMap();
        map.putAll(extra);
        map.put("comment_id", commentId);
        if (LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_comment_connected", str);
        map.put("function_level", function_level);
        map.put("function_list", function_list);
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService == null || (liveOntologyRecord = iMiddlewareLiveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map.put("drawer_page", enterFromMerge);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_message_function_show", map, new C274780Aj3(), IRoom.class);
    }
}
