package X;

import android.graphics.Rect;
import android.net.Uri;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1163004a1 {
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("标清", "高清", "超清", "蓝光", "原画", "超高清");

    @JvmStatic
    public static final boolean LIZLLL() {
        Integer value;
        C1147204Tz c1147204Tz = new SSettingKey<Integer>() { // from class: X.04Tz
        };
        if (c1147204Tz == null || (value = c1147204Tz.getValue()) == null || value.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static int LIZJ(DataCenter dataCenter) {
        Room room;
        StreamUrl streamUrl;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null && (streamUrl = room.getStreamUrl()) != null) {
            return streamUrl.streamOrientation;
        }
        return 2;
    }

    @JvmStatic
    public static final String LIZ(long j, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_room").buildUpon();
        String strValueOf = String.valueOf(j);
        if (strValueOf == null) {
            strValueOf = "";
        }
        builderBuildUpon.appendQueryParameter("room_id", strValueOf);
        builderBuildUpon.appendQueryParameter("enter_from_merge", "screen_share_to_pad");
        builderBuildUpon.appendQueryParameter("enter_method", "share");
        for (Pair<String, ? extends Object> pair : params) {
            Object second = pair.getSecond();
            if (second != null) {
                builderBuildUpon.appendQueryParameter(pair.getFirst(), second.toString());
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static int LIZIZ(RoomContext roomContext, DataCenter dataCenter) {
        int i;
        InterfaceC1163104a2 value;
        Rect rectLIZ;
        InterfaceC1163104a2 value2;
        ILivePlayerClient currentClient;
        int iLIZJ = C1621630sBy.LIZJ(484.0f);
        int i2 = 0;
        if ((LIZJ(dataCenter) == 2 || (roomContext != null && roomContext.Go1() && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && currentClient.isVideoHorizontal())) && roomContext != null) {
            InterfaceC1702406ep<InterfaceC1163104a2> interfaceC1702406epIm1 = roomContext.Im1();
            Rect rectLIZJ = null;
            if (interfaceC1702406epIm1 != null && (value2 = interfaceC1702406epIm1.getValue()) != null) {
                rectLIZJ = value2.LIZJ();
            }
            InterfaceC1702406ep<InterfaceC1163104a2> interfaceC1702406epIm12 = roomContext.Im1();
            if (interfaceC1702406epIm12 != null && (value = interfaceC1702406epIm12.getValue()) != null && (rectLIZ = value.LIZ()) != null) {
                i = rectLIZ.bottom;
            } else {
                i = 0;
            }
            if (rectLIZJ != null) {
                i2 = rectLIZJ.bottom;
            }
            iLIZJ = i - i2;
        }
        if (iLIZJ < C1621630sBy.LIZJ(360.0f)) {
            return C1621630sBy.LIZJ(360.0f);
        }
        return iLIZJ;
    }
}
