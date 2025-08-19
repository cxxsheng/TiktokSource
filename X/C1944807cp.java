package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.07cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1944807cp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str, String str2, String requestPage, String ktvMidiRecordScene) {
        IRoom value;
        Long lValueOf;
        String string;
        String str3;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(ktvMidiRecordScene, "ktvMidiRecordScene");
        ReadOnlyProperty readOnlyProperty = C668970Q5s.LJLJL;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        String ownerUserIdString = null;
        String str4 = (String) ((Map) readOnlyProperty.getValue(null, kPropertyArr[84])).get("high_score_song_list_schema");
        if (str4 == null) {
            str4 = "sslocal://webcast_lynxview?type=popup&gravity=bottom&rate_height=480&hide_loading=0&show_error=1&radius=12/";
        }
        C07Y1 c07y1 = new C07Y1(str4);
        String str5 = (String) ((Map) readOnlyProperty.getValue(null, kPropertyArr[84])).get("high_score_song_list_url");
        if (str5 == null) {
            str5 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/high_score_song_list/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=linkmiccharge";
        }
        c07y1.LIZIZ("url", str5);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        c07y1LIZLLL.LIZIZ("query_user_name", str);
        c07y1LIZLLL.LIZIZ("query_user_id", str2);
        c07y1LIZLLL.LIZIZ("ktv_midi_record_scene", ktvMidiRecordScene);
        String idString = currentUser.getIdString();
        idString.toString();
        c07y1LIZLLL.LIZIZ("self_user_id", idString);
        c07y1LIZLLL.LIZIZ("request_page", requestPage);
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (room2 = interfaceC1591810rPsLJ.getRoom()) != null && (value2 = room2.getValue()) != null && (string2 = Long.valueOf(value2.getLiveRoomMode()).toString()) != null) {
            c07y1LIZLLL.LIZIZ("live_room_mode", string2);
        }
        c07y1LIZLLL.LIZIZ("play_mode", KtvLoggerHelper.LJJIIZ());
        InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ2 != null && (room = interfaceC1591810rPsLJ2.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (string = Integer.valueOf(linkUserInfoCenter.LIZJ()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("user_cnt", string);
        linkedHashMap.put("action_from", "start");
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (value != null && value.isLiveTypeAudio()) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        linkedHashMap.put("live_type", str3);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }
}
