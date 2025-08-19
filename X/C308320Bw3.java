package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Bw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308320Bw3 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (C0Q1B.LIZ(2) != null) {
            String strLIZ = C0Q1B.LIZ(2);
            if (strLIZ == null) {
                return "";
            }
            return strLIZ;
        }
        if (C308510BwM.LJI(null)) {
            return "https://p3-webcast.douyinpic.com/img/webcast/790cc1846778234a9e87c38bc38be527.png~tplv-obj.image";
        }
        return "https://p6-webcast.douyinpic.com/img/webcast/425a524914422ad929a14066090ef97c.png~tplv-obj.image";
    }

    public static String LIZJ() {
        if (C0Q1B.LIZ(3) != null) {
            String strLIZ = C0Q1B.LIZ(3);
            if (strLIZ == null) {
                return "";
            }
            return strLIZ;
        }
        return "https://p3-webcast.douyinpic.com/img/webcast/7e93881a73b694e52872aacd90829022.png~tplv-obj.image";
    }

    public static String LIZIZ() {
        String strLIZJ = C0Q1B.LIZJ();
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            String strLIZJ2 = C0Q1B.LIZJ();
            Intrinsics.checkNotNull(strLIZJ2);
            return strLIZJ2;
        }
        return LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS.INSTANCE.getValue().LIZ();
    }

    public static void LIZLLL(C07Y1 c07y1) {
        IRoom value;
        String ownerUserIdString;
        String string;
        String str;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        Long lValueOf = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (string = Integer.valueOf(linkUserInfoCenter.LIZJ()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("user_cnt", string);
        linkedHashMap.put("action_from", "start");
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (value != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c07y1.LIZIZ((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
