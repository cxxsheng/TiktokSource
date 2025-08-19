package X;

import com.bytedance.android.livesdk.business.stateservice.api.ToolBarComponentSwitchResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayFilterResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.ProjectionData;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PushPcOpenLiveMessageResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.RelatedPcDevicesData;
import com.bytedance.android.livesdk.chatroom.api.VSVideoInfoApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.AddWatchLaterData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.AddWatchLaterResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.CancelWatchLaterData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.CancelWatchLaterResponse;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelData;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelResponse;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelWidget;
import com.bytedance.android.livesdk.dislike.sharefans.api.ShareRoomResponse;
import com.bytedance.android.livesdk.gameguess.model.IsGameRoomByMergeTagResult__ProtoDecoder;
import com.bytedance.android.livesdk.guardbox.api.MGetRedDotResponse;
import com.bytedance.android.livesdk.jsbridge.methods.upload.models.UploadImageResponse;
import com.bytedance.android.livesdk.livead.model.EntranceVisiableResponse__ProtoDecoder;
import com.bytedance.android.livesdk.vipim.VipIMResult;
import com.bytedance.android.livesdk.wgamex.gameinvite.CandidateItem;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameInviteResponse;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameStatusResponse;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameUserStatusResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2514809mZ extends AbstractC21246917ya {
    public static final C09TC LJ = new AbstractC21247017yb(0) { // from class: X.09TC
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C2514809mZ.LJFF;
        }
    };
    public static final C2514809mZ LJFF = new C2514809mZ();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2516809mt.class, C2516609mr.class, MorePanelInfoResponse.class, AddWatchLaterResponse.class, AddWatchLaterData.class, CancelWatchLaterResponse.class, CancelWatchLaterData.class, ToolBarComponentSwitchResponse.class, C2517009mv.class, PlayFilterResponse.class, C2469609fH.class, ProjectionData.class, PushPcOpenLiveMessageResponse.class, PushPcOpenLiveMessageResponse.Data.class, C2516309mo.class, RelatedPcDevicesData.class, RelatedPcDevicesData.Data.class, C2481009h7.class, VSVideoInfoApi.EpisodeInfoResponseData.class, LongPanelResponse.class, LongPanelData.class, LongPanelWidget.class, ShareRoomResponse.class, MGetRedDotResponse.class, C2430009Xj.class, UploadImageResponse.class, C2430209Xl.class, C2441109ag.class, C2515909mk.class, VipIMResult.class, GameInviteResponse.class, GameStatusResponse.class, GameUserStatusResponse.class, CandidateItem.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.quiz.GameRoomResponse.Data", "webcast.api.stamp.EntranceVisiableResponse.Data", "webcast.api.room.MorePanelInfoResponse", "webcast.api.distribution.AddWatchLaterResponse", "webcast.api.distribution.AddWatchLaterData", "webcast.api.distribution.CancelWatchLaterResponse", "webcast.api.distribution.CancelWatchLaterData", "webcast.api.room.ToolBarComponentSwitchResponseData", "webcast.api.room.PcDeviceInfo", "webcast.api.room.PlayFilterResponse", "webcast.api.room.PlayFilterResponse.Data", "webcast.api.room.PaidLiveProjectionResponse.ProjectionData", "webcast.api.room.PushPcOpenLiveMessageResponse", "webcast.api.room.PushPcOpenLiveMessageResponse.Data", "webcast.api.room.PushResInfo", "webcast.api.room.RelatedPcDevicesResponse", "webcast.api.room.RelatedPcDevicesResponse.Data", "webcast.api.room.PaidLiveProjectionResponse.ProjectionData.streamData", "webcast.api.show.EpisodeInfoResponse.ResponseData", "webcast.api.distribution.PreviewMorePanelResponse", "webcast.api.distribution.PreviewMorePanelData", "webcast.api.distribution.PreviewPanelWidget", "webcast.api.distribution.ShareRoomResponse", "webcast.api.growth.anchortool.MGetRedDotResponse", "webcast.api.growth.anchortool.MGetRedDotResponse.ResponseData", "webcast.api.subscribe.UploadImageResponse.ResponseData", "webcast.api.linkmic_audience.LiveMatrixCheckEntranceResponse.ResponseData", "webcast.api.official_channel.GrabMicShowResponse.Data", "webcast.api.feed.RoomEnterBackendResponse.RoomEnterBackendData", "webcast.api.nabob.NabobCustomerServiceEntranceResult.Data", "webcast.game.api.InviteResponse.Data", "webcast.game.api.StatusResponse.Data", "webcast.game.api.UserStatusResponse.Data", "webcast.game.api.CandidateItem"});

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
        IsGameRoomByMergeTagResult__ProtoDecoder.Companion.getClass();
        EntranceVisiableResponse__ProtoDecoder.Companion.getClass();
        MorePanelInfoResponse__ProtoDecoder.Companion.getClass();
        ToolBarComponentSwitchResponse.Companion.getClass();
        ShareRoomResponse.Companion.getClass();
        VipIMResult.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2516809mt.class, IsGameRoomByMergeTagResult__ProtoDecoder.META), TuplesKt.to(C2516609mr.class, EntranceVisiableResponse__ProtoDecoder.META), TuplesKt.to(MorePanelInfoResponse.class, MorePanelInfoResponse__ProtoDecoder.META), TuplesKt.to(AddWatchLaterResponse.class, AddWatchLaterResponse.c), TuplesKt.to(AddWatchLaterData.class, AddWatchLaterData.f), TuplesKt.to(CancelWatchLaterResponse.class, CancelWatchLaterResponse.c), TuplesKt.to(CancelWatchLaterData.class, CancelWatchLaterData.e), TuplesKt.to(ToolBarComponentSwitchResponse.class, ToolBarComponentSwitchResponse.META), TuplesKt.to(C2517009mv.class, C2517009mv.e), TuplesKt.to(PlayFilterResponse.class, PlayFilterResponse.c), TuplesKt.to(C2469609fH.class, C2469609fH.d), TuplesKt.to(ProjectionData.class, ProjectionData.c), TuplesKt.to(PushPcOpenLiveMessageResponse.class, PushPcOpenLiveMessageResponse.c), TuplesKt.to(PushPcOpenLiveMessageResponse.Data.class, PushPcOpenLiveMessageResponse.Data.c), TuplesKt.to(C2516309mo.class, C2516309mo.d), TuplesKt.to(RelatedPcDevicesData.class, RelatedPcDevicesData.c), TuplesKt.to(RelatedPcDevicesData.Data.class, RelatedPcDevicesData.Data.e), TuplesKt.to(C2481009h7.class, C2481009h7.e), TuplesKt.to(VSVideoInfoApi.EpisodeInfoResponseData.class, VSVideoInfoApi.EpisodeInfoResponseData.d), TuplesKt.to(LongPanelResponse.class, LongPanelResponse.c), TuplesKt.to(LongPanelData.class, LongPanelData.c), TuplesKt.to(LongPanelWidget.class, LongPanelWidget.e), TuplesKt.to(ShareRoomResponse.class, ShareRoomResponse.META), TuplesKt.to(MGetRedDotResponse.class, MGetRedDotResponse.c), TuplesKt.to(C2430009Xj.class, C2430009Xj.c), TuplesKt.to(UploadImageResponse.class, UploadImageResponse.c), TuplesKt.to(C2430209Xl.class, C2430209Xl.c), TuplesKt.to(C2441109ag.class, C2441109ag.c), TuplesKt.to(C2515909mk.class, C2515909mk.e), TuplesKt.to(VipIMResult.class, VipIMResult.META), TuplesKt.to(GameInviteResponse.class, GameInviteResponse.d), TuplesKt.to(GameStatusResponse.class, GameStatusResponse.e), TuplesKt.to(GameUserStatusResponse.class, GameUserStatusResponse.e), TuplesKt.to(CandidateItem.class, CandidateItem.d));
    }
}
