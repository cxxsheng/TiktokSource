package X;

import com.bytedance.android.live.broadcastgame.api.model.EntranceItem__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.api.model.EntranceItems__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.api.model.GroupProperty;
import com.bytedance.android.live.broadcastgame.api.model.InteractArea;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2;
import com.bytedance.android.live.broadcastgame.api.model.InteractWidget;
import com.bytedance.android.live.broadcastgame.api.model.RoomInteractPanelData;
import com.bytedance.android.live.broadcastgame.api.model.SearchEntranceResponse;
import com.bytedance.android.live.broadcastgame.api.model.response.EntranceInfoResponse_EntranceInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.api.model.response.EntranceInfoResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppIntroPanelFinishedResponse__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0ADe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263230ADe extends AbstractC21246917ya {
    public static final C09TV LJ = new AbstractC21247017yb(0) { // from class: X.09TV
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C263230ADe.LJFF;
        }
    };
    public static final C263230ADe LJFF = new C263230ADe();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C263250ADg.class, MiniAppEntrancePermissionResponse.class, MiniAppEntrancePermissionResponse.PermissionThresholdInfo.class, C263270ADi.class, C263290ADk.class, C263330ADo.class, C263350ADq.class, C1463530o4y.class, C09YJ.class, InteractEntranceCell.class, GroupProperty.class, C261090A4y.class, InteractEntranceResponseV2.class, SearchEntranceResponse.class, C0A2T.class, C2477809gb.class, C2456309d8.class, C263200ADb.class, C2441309ai.class, C2501709kS.class, RoomInteractPanelData.class, InteractArea.class, InteractWidget.class, C2448509bs.class, C09YZ.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.game.api.EntranceResponse.Data", "webcast.api.stamp.MicroAppEntrancePermissionResponse.Data", "webcast.api.stamp.PermissionThresholdInfo", "webcast.api.stamp.EntranceInfoResponse.Data", "webcast.api.stamp.EntranceInfoResponse.Data.EntranceInfo", "webcast.api.stamp.IntroPanelFinishedResponse.Data", "webcast.game.api.EntranceResponse.EntranceItem", "webcast.api.room.RoomInteractData", "webcast.api.room.RoomInteractEntranceResponse.GroupProperty", "webcast.api.stamp.InteractEntranceCell", "webcast.api.stamp.GroupProperty", "webcast.api.stamp.GroupProperty.Selector", "webcast.api.stamp.InteractEntranceResponse.Data", "webcast.api.stamp.SearchEntranceResponse.Data", "webcast.api.stamp.RightButton", "webcast.api.stamp.InteractLabel", "webcast.api.stamp.HighLightLabel", "webcast.api.stamp.HighLightDesc", "webcast.game.api.StartGameResponse.ResponseData", "webcast.game.api.StopGameResponse.ResponseData", "webcast.api.room.RoomInteractPanelData", "webcast.api.room.InteractArea", "webcast.data.InteractWidget", "webcast.data.InteractWidgetLabel", "webcast.api.room.BroadcastInfo"});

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
        EntranceItems__ProtoDecoder.Companion.getClass();
        MiniAppEntrancePermissionResponse__ProtoDecoder.Companion.getClass();
        MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder.Companion.getClass();
        EntranceInfoResponse__ProtoDecoder.Companion.getClass();
        EntranceInfoResponse_EntranceInfo__ProtoDecoder.Companion.getClass();
        MiniAppIntroPanelFinishedResponse__ProtoDecoder.Companion.getClass();
        EntranceItem__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C263250ADg.class, EntranceItems__ProtoDecoder.META), TuplesKt.to(MiniAppEntrancePermissionResponse.class, MiniAppEntrancePermissionResponse__ProtoDecoder.META), TuplesKt.to(MiniAppEntrancePermissionResponse.PermissionThresholdInfo.class, MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder.META), TuplesKt.to(C263270ADi.class, EntranceInfoResponse__ProtoDecoder.META), TuplesKt.to(C263290ADk.class, EntranceInfoResponse_EntranceInfo__ProtoDecoder.META), TuplesKt.to(C263330ADo.class, MiniAppIntroPanelFinishedResponse__ProtoDecoder.META), TuplesKt.to(C263350ADq.class, EntranceItem__ProtoDecoder.META), TuplesKt.to(C1463530o4y.class, C1463530o4y.f3378t), TuplesKt.to(C09YJ.class, C09YJ.d), TuplesKt.to(InteractEntranceCell.class, InteractEntranceCell.x), TuplesKt.to(GroupProperty.class, GroupProperty.h), TuplesKt.to(C261090A4y.class, C261090A4y.e), TuplesKt.to(InteractEntranceResponseV2.class, InteractEntranceResponseV2.i), TuplesKt.to(SearchEntranceResponse.class, SearchEntranceResponse.c), TuplesKt.to(C0A2T.class, C0A2T.e), TuplesKt.to(C2477809gb.class, C2477809gb.c), TuplesKt.to(C2456309d8.class, C2456309d8.d), TuplesKt.to(C263200ADb.class, C263200ADb.e), TuplesKt.to(C2441309ai.class, C2441309ai.c), TuplesKt.to(C2501709kS.class, C2501709kS.b), TuplesKt.to(RoomInteractPanelData.class, RoomInteractPanelData.e), TuplesKt.to(InteractArea.class, InteractArea.c), TuplesKt.to(InteractWidget.class, InteractWidget.n), TuplesKt.to(C2448509bs.class, C2448509bs.c), TuplesKt.to(C09YZ.class, C09YZ.d));
    }
}
