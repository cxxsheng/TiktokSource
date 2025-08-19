package X;

import com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Ability__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Crypt__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Domain__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.request.ModifyShelfRequest;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetEntranceResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetMicroAppOpenInfoResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilityGetMemoryResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilityGetStatusResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilitySetMemoryResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilityUpdateStatusResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.ModifyShelfResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.PresetCard;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.PresetCardList;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.UpdateShelfCardStatusResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppBanner;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppSearchEntranceResponse;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.live.openplatform.impl.openapi.api.response.FollowStatusResponse_FollowInfo__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.openapi.api.response.FollowStatusResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenRoomInfoResponse_RoomInfo__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenRoomInfoResponse__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenUserInfoResponse_UserInfo__ProtoDecoder;
import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenUserInfoResponse__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0oNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475210oNo extends AbstractC21246917ya {
    public static final C2417909Ss LJ = new AbstractC21247017yb(0) { // from class: X.09Ss
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1475210oNo.LJFF;
        }
    };
    public static final C1475210oNo LJFF = new C1475210oNo();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1475220oNp.class, C1475380oO5.class, C1475180oNl.class, C1475330oO0.class, C1475490oOG.class, C1475460oOD.class, C1475360oO3.class, C1475420oO9.class, C1475310oNy.class, C1475280oNv.class, C1475410oO8.class, C1473970oLo.class, C1475400oO7.class, C1471200oHL.class, C2494409jH.class, ModifyShelfRequest.class, C2585209xv.class, GetEntranceResponse.class, C2555409t7.class, GetMicroAppOpenInfoResponse.class, PresetCardList.class, PresetCard.class, GetPresetCardResponse.class, C1472910oK6.class, ModifyShelfResponse.class, C2503309ki.class, C2503509kk.class, C2489509iU.class, UpdateShelfCardStatusResponse.class, MiniAppBanner.class, MiniAppEntranceCell.class, MiniAppEntranceResponse.class, C0A66.class, MiniAppSearchEntranceResponse.class, C268910AZa.class, GetShelfInfoResponse.class, C2503709km.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.open.api.GetBootConfigResponse.Data", "webcast.open.api.GetBootConfigResponse.Data.RoomCrypt", "webcast.open.api.GetBootConfigResponse.Data.Ability", "webcast.open.api.GetBootConfigResponse.Data.Domain", "webcast.open.api.GetRoomInfoResponse.Data", "webcast.open.api.GetRoomInfoResponse.Data.RoomInfo", "webcast.open.api.GetFollowAnchorStatusResponse.Data", "webcast.open.api.GetFollowAnchorStatusResponse.Data.FollowInfo", "webcast.open.api.GetMineInfoResponse.Data", "webcast.open.api.GetMineInfoResponse.Data.UserInfo", "webcast.api.stamp.MemroyAbilityUpdateSatusResponse.Data", "webcast.api.stamp.MemroyAbilityGetMemroyResponse.Data", "webcast.api.stamp.MemroyAbilitySetMemoryResponse.Data", "webcast.api.stamp.MemoryAbilityGetStatusResponse.Data", "webcast.api.stamp.GetMicroAppOpenInfoRequest", "webcast.api.stamp.ModifyShelfRequest", "webcast.api.stamp.CheckSellingPointResponse.Data", "webcast.api.stamp.GetEntranceResponse.Data", "webcast.api.stamp.GetIconBackGroundResponse.Data", "webcast.api.stamp.GetMicroAppOpenInfoResponse.Data", "webcast.api.stamp.PresetCardList", "webcast.api.stamp.PresetCard", "webcast.api.stamp.GetPresetCardResponse.Data", "open.private.im_api.GetPrivateMsgTabInfoResponse.Data", "webcast.api.stamp.ModifyShelfResponse.Data", "webcast.api.stamp.PreAppStartResponse.Data", "webcast.api.stamp.RemoveShelfResponse.Data", "open.private.im_api.UpdatePrivateMsgTabStatusResponse.Data", "webcast.api.stamp.UpdateShelfCardStatusResponse.Data", "webcast.api.stamp.MicroappBanner", "webcast.api.stamp.MicroappInteractEntranceCell", "webcast.api.stamp.MicroappInteractEntranceResponse.Data", "webcast.api.stamp.MicroappGroupProperty", "webcast.api.stamp.MicroappSearchEntranceResponse.Data", "open.private.im_api.ShowPrivateMsgEntranceResponse.Data", "webcast.api.stamp.GetShelfInfoResponse.Data", "webcast.api.stamp.VisitShelfResponse.Data"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        BootConfigResponse__ProtoDecoder.Companion.getClass();
        BootConfigResponse_Crypt__ProtoDecoder.Companion.getClass();
        BootConfigResponse_Ability__ProtoDecoder.Companion.getClass();
        BootConfigResponse_Domain__ProtoDecoder.Companion.getClass();
        OpenRoomInfoResponse__ProtoDecoder.Companion.getClass();
        OpenRoomInfoResponse_RoomInfo__ProtoDecoder.Companion.getClass();
        FollowStatusResponse__ProtoDecoder.Companion.getClass();
        FollowStatusResponse_FollowInfo__ProtoDecoder.Companion.getClass();
        OpenUserInfoResponse__ProtoDecoder.Companion.getClass();
        OpenUserInfoResponse_UserInfo__ProtoDecoder.Companion.getClass();
        MemoryAbilityUpdateStatusResponse__ProtoDecoder.Companion.getClass();
        MemoryAbilityGetMemoryResponse__ProtoDecoder.Companion.getClass();
        MemoryAbilitySetMemoryResponse__ProtoDecoder.Companion.getClass();
        MemoryAbilityGetStatusResponse__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1475220oNp.class, BootConfigResponse__ProtoDecoder.META), TuplesKt.to(C1475380oO5.class, BootConfigResponse_Crypt__ProtoDecoder.META), TuplesKt.to(C1475180oNl.class, BootConfigResponse_Ability__ProtoDecoder.META), TuplesKt.to(C1475330oO0.class, BootConfigResponse_Domain__ProtoDecoder.META), TuplesKt.to(C1475490oOG.class, OpenRoomInfoResponse__ProtoDecoder.META), TuplesKt.to(C1475460oOD.class, OpenRoomInfoResponse_RoomInfo__ProtoDecoder.META), TuplesKt.to(C1475360oO3.class, FollowStatusResponse__ProtoDecoder.META), TuplesKt.to(C1475420oO9.class, FollowStatusResponse_FollowInfo__ProtoDecoder.META), TuplesKt.to(C1475310oNy.class, OpenUserInfoResponse__ProtoDecoder.META), TuplesKt.to(C1475280oNv.class, OpenUserInfoResponse_UserInfo__ProtoDecoder.META), TuplesKt.to(C1475410oO8.class, MemoryAbilityUpdateStatusResponse__ProtoDecoder.META), TuplesKt.to(C1473970oLo.class, MemoryAbilityGetMemoryResponse__ProtoDecoder.META), TuplesKt.to(C1475400oO7.class, MemoryAbilitySetMemoryResponse__ProtoDecoder.META), TuplesKt.to(C1471200oHL.class, MemoryAbilityGetStatusResponse__ProtoDecoder.META), TuplesKt.to(C2494409jH.class, C2494409jH.d), TuplesKt.to(ModifyShelfRequest.class, ModifyShelfRequest.f6022m), TuplesKt.to(C2585209xv.class, C2585209xv.e), TuplesKt.to(GetEntranceResponse.class, GetEntranceResponse.c), TuplesKt.to(C2555409t7.class, C2555409t7.d), TuplesKt.to(GetMicroAppOpenInfoResponse.class, GetMicroAppOpenInfoResponse.c), TuplesKt.to(PresetCardList.class, PresetCardList.f), TuplesKt.to(PresetCard.class, PresetCard.h), TuplesKt.to(GetPresetCardResponse.class, GetPresetCardResponse.k), TuplesKt.to(C1472910oK6.class, C1472910oK6.h), TuplesKt.to(ModifyShelfResponse.class, ModifyShelfResponse.c), TuplesKt.to(C2503309ki.class, C2503309ki.b), TuplesKt.to(C2503509kk.class, C2503509kk.b), TuplesKt.to(C2489509iU.class, C2489509iU.d), TuplesKt.to(UpdateShelfCardStatusResponse.class, UpdateShelfCardStatusResponse.c), TuplesKt.to(MiniAppBanner.class, MiniAppBanner.f), TuplesKt.to(MiniAppEntranceCell.class, MiniAppEntranceCell.k), TuplesKt.to(MiniAppEntranceResponse.class, MiniAppEntranceResponse.g), TuplesKt.to(C0A66.class, C0A66.g), TuplesKt.to(MiniAppSearchEntranceResponse.class, MiniAppSearchEntranceResponse.c), TuplesKt.to(C268910AZa.class, C268910AZa.f1347m), TuplesKt.to(GetShelfInfoResponse.class, GetShelfInfoResponse.d), TuplesKt.to(C2503709km.class, C2503709km.b));
    }
}
