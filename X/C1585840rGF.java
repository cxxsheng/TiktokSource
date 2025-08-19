package X;

import android.net.Uri;
import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IPinMessage;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.ItemShareMessage;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0rGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585840rGF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C1578470r4M event) {
        ItemShareMessage itemShareMessage;
        ShareItemStyle shareItemStyle;
        Intrinsics.checkNotNullParameter(event, "event");
        IBaseLiveMessage iBaseLiveMessage = event.LIZ;
        String str = null;
        if ((iBaseLiveMessage instanceof ItemShareMessage) && (itemShareMessage = (ItemShareMessage) iBaseLiveMessage) != null && (shareItemStyle = itemShareMessage.itemStyle) != null) {
            str = shareItemStyle.itemType;
        }
        return Intrinsics.areEqual(str, "micro_app");
    }

    public static boolean LIZJ(C1578470r4M event) {
        IPinMessage iPinMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        IBaseLiveMessage iBaseLiveMessage = event.LIZ;
        String messageMethod = null;
        if ((iBaseLiveMessage instanceof IChatMessage) && (iPinMessage = (IPinMessage) iBaseLiveMessage) != null) {
            messageMethod = iPinMessage.getMessageMethod();
        }
        return Intrinsics.areEqual(messageMethod, "WebcastVideoShareMessage");
    }

    public static boolean LIZIZ(String str) {
        Uri uri;
        String host;
        if (str == null) {
            return false;
        }
        String host2 = null;
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.ut.pso1", "ismicappsc", "java/lang/Throwable", ProfileManager.VERSION);
            uri = null;
        }
        if (uri == null) {
            host = null;
        } else {
            host = uri.getHost();
        }
        if (!Intrinsics.areEqual(host, "microapp")) {
            if (uri != null) {
                host2 = uri.getHost();
            }
            if (!Intrinsics.areEqual(host2, "microgame")) {
                return false;
            }
        }
        return true;
    }

    public static void LIZLLL(String str) throws JSONException {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (str == null) {
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        String liveRoomEnterFromMerge = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
        Intrinsics.checkNotNullExpressionValue(liveRoomEnterFromMerge, "getLiveRoomEnterFromMerge(...)");
        Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str, "live_other", liveRoomEnterFromMerge, "comment_card", "comment_card", LaunchParamConstant$Scene.LIZJ, false);
        if (pairLIZ == null) {
            return;
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("mp_click", pairLIZ.getSecond(), Room.class);
        C1606010rmm.LIZIZ.LJIJJ().openMiniApp(pairLIZ.getFirst(), null);
    }
}
