package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Biw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300190Biw implements InterfaceC2359281HGx {
    public static final C300190Biw a = new C300190Biw();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    public static void LIZ(Map params) {
        String strLJII;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer numLJI = C309430Bxq.LJI();
        List<Integer> listLIZJ = C309430Bxq.LIZJ();
        int i = TalkRoomLogUtils.LIZJ.LIZ;
        if (numLJI != null) {
            strLJII = C297540Bef.LJII(numLJI, Integer.valueOf(i), listLIZJ);
        } else {
            strLJII = TalkRoomLogUtils.LJIJJLI;
        }
        if (strLJII != null) {
            if (params.get("layout_type") == null) {
                params.put("layout_type", strLJII);
            }
        } else if (params.get("layout_type") == null) {
            params.put("layout_type", LiveAudienceAvatarConfig.DEFAULT);
        }
        if (numLJI == null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio() && params.get("voice_mode") == null) {
                params.put("voice_mode", "head");
            }
        } else if (numLJI.intValue() == 29 && params.get("voice_mode") == null) {
            params.put("voice_mode", "head");
        }
        if (C309430Bxq.LJIILLIIL() || (numLJI != null && (numLJI.intValue() == 2 || numLJI.intValue() == 7))) {
            if (params.get("seat_fit_status") == null) {
                params.put("seat_fit_status", "on");
            }
        } else {
            if (params.get("seat_fit_status") != null) {
                return;
            }
            params.put("seat_fit_status", "off");
        }
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.containsKey("function_type2")) {
            params.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
        }
        if (!params.containsKey("is_from_audience")) {
            if (!VideoRoomPreApplyLinkUtils.INSTANCE.getAudienceRoomOpenFromPreApply() && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            params.put("is_from_audience", str);
        }
        LIZ(params);
    }
}
