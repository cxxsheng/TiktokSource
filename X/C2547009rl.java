package X;

import com.bytedance.android.gamecp.host_api.im.InteractionPlayAuthEventParam;
import com.bytedance.android.gamecp.host_api.im.TwoElementAgreement;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.Content;
import com.bytedance.android.gamecp.host_api.model.introducecard.FeatureContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.FeatureContentIm;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardResponse;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardTag;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceShowMessage;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePromoteInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.RemindIntroduce;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveStatusRsp;
import com.bytedance.android.gamecp.host_api.model.intruducecard2.IntroduceDispatchStrategyV2;
import com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData;
import com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameData;
import com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameDataChannelConfig;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo;
import com.bytedance.android.gamecp.host_api.model.user.User;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2547009rl extends AbstractC21246917ya {
    public static final C09U8 LJ;
    public static final C2547009rl LJFF = new C2547009rl();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{InteractionPlayAuthEventParam.class, TwoElementAgreement.class, C2443109b0.class, C2443309b2.class, GameImageBundler.class, ImageModel.class, ImageModelLive.class, C2437509a6.class, C2437709a8.class, C2535109pq.class, C2534909po.class, Room.class, C0AED.class, C2548709s2.class, AtmosphereContent.class, C2492809j1.class, Content.class, FeatureContent.class, FeatureContentIm.class, GameIntroduceCardItem.class, GameIntroduceCardResponse.class, GameIntroduceCardTag.class, C2458309dS.class, GameIntroduceShowMessage.class, C2492409ix.class, GamePromoteInfo.class, C2494209jF.class, GamePropIntroduceCardItem.class, C09YQ.class, IntroduceCardDisplayInfo.class, C2547809rt.class, RemindIntroduce.class, ReserveIntroduceCardItem.class, ReserveStatusRsp.class, IntroduceDispatchStrategyV2.class, LiveToolbarData.class, RoomGameData.class, RoomGameDataChannelConfig.class, ToolbarComponentData.class, ToolbarGameInfo.class, User.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.InteractionPlayAuthEventParam", "webcast.im.TwoElementAgreement", "webcast.gamecp.api.CloudGameMeta", "webcast.im.CloudGameMeta", "webcast.data.GameImageBundler", "webcast.data.GameImage", "webcast.data.Image", "webcast.gamecp.api.MiniGameMeta", "webcast.im.MiniGameMeta", "webcast.gamecp.api.MiniPlayMeta", "webcast.im.MiniPlayMeta", "webcast.data.Room", "webcast.im.SimpleGameInfo", "webcast.gamecp.api.SimpleGameInfo", "webcast.gamecp.api.AtmosphereContent", "webcast.im.AtmosphereContent", "webcast.gamecp.api.Content", "webcast.gamecp.api.FeaturedContent", "webcast.im.FeaturedContent", "webcast.gamecp.api.AnchorIntroduceItem", "webcast.gamecp.api.AnchorIntroduceCardResponse.Data", "webcast.im.IntroduceCardTag", "webcast.gamecp.api.IntroduceCardTag", "webcast.im.GameIntroduceShowMessage", "webcast.im.GameCPShowMessage", "webcast.im.ReserveItem", "webcast.gamecp.api.AnchorIntroducePropItem", "webcast.gamecp.api.UserGiftStatus", "webcast.gamecp.api.IntroduceCardDisplayInfo", "webcast.im.IntroduceCardDisplayInfo", "webcast.im.RemindIntroduce", "webcast.gamecp.api.ReserveIntroduceItem", "webcast.gamecp.api.GetUserReserveStatusResponse.Data", "webcast.im.IntroduceDispatchStrategy", "webcast.data.ToolBarData", "webcast.data.RoomGameData", "webcast.data.RoomGameDataChannelConfig", "webcast.data.ToolBarComponentData", "webcast.data.GameUser"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09U8] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09U8
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2547009rl.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        GameImageBundler.Companion.getClass();
        ImageModel.Companion.getClass();
        Room.Companion.getClass();
        LiveToolbarData.Companion.getClass();
        RoomGameData.Companion.getClass();
        RoomGameDataChannelConfig.Companion.getClass();
        ToolbarComponentData.Companion.getClass();
        User.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(InteractionPlayAuthEventParam.class, InteractionPlayAuthEventParam.b), TuplesKt.to(TwoElementAgreement.class, TwoElementAgreement.b), TuplesKt.to(C2443109b0.class, C2443109b0.c), TuplesKt.to(C2443309b2.class, C2443309b2.d), TuplesKt.to(GameImageBundler.class, GameImageBundler.META), TuplesKt.to(ImageModel.class, ImageModel.META), TuplesKt.to(ImageModelLive.class, ImageModelLive.a), TuplesKt.to(C2437509a6.class, C2437509a6.d), TuplesKt.to(C2437709a8.class, C2437709a8.e), TuplesKt.to(C2535109pq.class, C2535109pq.l), TuplesKt.to(C2534909po.class, C2534909po.f1328m), TuplesKt.to(Room.class, Room.META), TuplesKt.to(C0AED.class, C0AED.y), TuplesKt.to(C2548709s2.class, C2548709s2.z), TuplesKt.to(AtmosphereContent.class, AtmosphereContent.c), TuplesKt.to(C2492809j1.class, C2492809j1.d), TuplesKt.to(Content.class, Content.b), TuplesKt.to(FeatureContent.class, FeatureContent.b), TuplesKt.to(FeatureContentIm.class, FeatureContentIm.c), TuplesKt.to(GameIntroduceCardItem.class, GameIntroduceCardItem.f5501Y), TuplesKt.to(GameIntroduceCardResponse.class, GameIntroduceCardResponse.b), TuplesKt.to(GameIntroduceCardTag.class, GameIntroduceCardTag.b), TuplesKt.to(C2458309dS.class, C2458309dS.d), TuplesKt.to(GameIntroduceShowMessage.class, GameIntroduceShowMessage.d), TuplesKt.to(C2492409ix.class, C2492409ix.d), TuplesKt.to(GamePromoteInfo.class, GamePromoteInfo.V), TuplesKt.to(C2494209jF.class, C2494209jF.e), TuplesKt.to(GamePropIntroduceCardItem.class, GamePropIntroduceCardItem.p), TuplesKt.to(C09YQ.class, C09YQ.h), TuplesKt.to(IntroduceCardDisplayInfo.class, IntroduceCardDisplayInfo.c), TuplesKt.to(C2547809rt.class, C2547809rt.d), TuplesKt.to(RemindIntroduce.class, RemindIntroduce.b), TuplesKt.to(ReserveIntroduceCardItem.class, ReserveIntroduceCardItem.f5512t), TuplesKt.to(ReserveStatusRsp.class, ReserveStatusRsp.b), TuplesKt.to(IntroduceDispatchStrategyV2.class, IntroduceDispatchStrategyV2.f), TuplesKt.to(LiveToolbarData.class, LiveToolbarData.META), TuplesKt.to(RoomGameData.class, RoomGameData.META), TuplesKt.to(RoomGameDataChannelConfig.class, RoomGameDataChannelConfig.META), TuplesKt.to(ToolbarComponentData.class, ToolbarComponentData.META), TuplesKt.to(ToolbarGameInfo.class, ToolbarGameInfo.i), TuplesKt.to(User.class, User.META));
    }
}
