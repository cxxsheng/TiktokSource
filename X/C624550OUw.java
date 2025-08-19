package X;

import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624550OUw implements InterfaceC624370OUe {
    public final C2346411GmK LIZ;
    public final C0OV6 LIZIZ;

    @Override // X.InterfaceC624370OUe
    public final String LIZ() {
        return this.LIZIZ.LJJIIZI();
    }

    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
    public final String broadcastId() {
        return this.LIZ.Zk1().getValue();
    }

    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
    public final String broadcastSecId() {
        return this.LIZ.al1().getValue();
    }

    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
    public final String roomId() {
        return this.LIZ.pl1().getValue();
    }

    @Override // X.InterfaceC624370OUe
    public final boolean isAnchor() {
        C2346411GmK c2346411GmK = this.LIZ;
        return ((Boolean) ((InterfaceC1702506eq) c2346411GmK.c.LIZ(c2346411GmK, C2346411GmK.G[0])).getValue()).booleanValue();
    }

    @Override // X.InterfaceC624370OUe
    public final String LIZIZ() {
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            String strLJJIZ = this.LIZIZ.LJJIZ();
            if (strLJJIZ == null) {
                return "0";
            }
            return strLJJIZ;
        }
        if (this.LIZIZ.LJIL()) {
            return this.LIZIZ.LJJIZ();
        }
        return this.LIZIZ.LJJIZ();
    }

    @Override // X.InterfaceC624370OUe
    public final String getGroupId() {
        if (this.LIZIZ.LJIL()) {
            LiveRoomParams liveRoomParamsLJJJIL = this.LIZIZ.LJJJIL();
            if (liveRoomParamsLJJJIL == null) {
                return null;
            }
            return liveRoomParamsLJJJIL.getGroupId();
        }
        LiveRoomParams liveRoomParamsLJJJIL2 = this.LIZIZ.LJJJIL();
        if (liveRoomParamsLJJJIL2 == null) {
            return null;
        }
        return liveRoomParamsLJJJIL2.getGroupId();
    }

    @Override // X.InterfaceC624370OUe
    public final String LIZJ(String carrierType) throws JSONException {
        Map<String, String> map;
        Map<String, String> mapEmptyMap;
        JSONObject entranceInfo;
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        JSONObject entranceInfo2 = null;
        String ecomSceneId = null;
        if (ECLiveABUtils.INSTANCE.getFIX_LIVE_ROOM_ENTRANCE_INFO().booleanValue()) {
            ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
            LiveRoomParams liveRoomParamsLJJJIL = this.LIZIZ.LJJJIL();
            if (liveRoomParamsLJJJIL != null && (entranceInfo = liveRoomParamsLJJJIL.getEntranceInfo()) != null) {
                map = StringExtensionsKt.toMap(entranceInfo);
            } else {
                map = null;
            }
            LiveRoomParams liveRoomParamsLJJJIL2 = this.LIZIZ.LJJJIL();
            if (liveRoomParamsLJJJIL2 == null || (mapEmptyMap = liveRoomParamsLJJJIL2.getEcomLiveParamsEventParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            LiveRoomParams liveRoomParamsLJJJIL3 = this.LIZIZ.LJJJIL();
            if (liveRoomParamsLJJJIL3 != null) {
                ecomSceneId = liveRoomParamsLJJJIL3.getEcomSceneId();
            }
            eCEventUtilsV2.getClass();
            return ECEventUtilsV2.LIZIZ(carrierType, null, null, ecomSceneId, map, mapEmptyMap);
        }
        if (this.LIZIZ.LJIL()) {
            LiveRoomParams liveRoomParamsLJJJIL4 = this.LIZIZ.LJJJIL();
            if (liveRoomParamsLJJJIL4 != null) {
                entranceInfo2 = liveRoomParamsLJJJIL4.getEntranceInfo();
            }
            return String.valueOf(entranceInfo2);
        }
        ECEventUtilsV2.LIZ.getClass();
        return ECEventUtilsV2.LIZ(carrierType);
    }

    public C624550OUw(C2346411GmK ecContext, C0OV6 c0ov6) {
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        this.LIZ = ecContext;
        this.LIZIZ = c0ov6 == null ? ControllerCenter.LIZLLL(null, null) : c0ov6;
    }
}
