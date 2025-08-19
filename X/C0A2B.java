package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LayoutConfigResponseData;
import com.bytedance.android.live.liveinteract.api.data.GalileoResponse;
import com.bytedance.android.live.liveinteract.banner.ActivityContent;
import com.bytedance.android.live.liveinteract.banner.KtvActivityLinkResponse;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.plantform.model.AddPriceSteps;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.plantform.model.GetInfoBeforeAddPriceResponse;
import com.bytedance.android.live.liveinteract.plantform.model.GuestHonorInfo;
import com.bytedance.android.live.liveinteract.plantform.model.HonorIconContent;
import com.bytedance.android.live.liveinteract.voicechat.model.SendTalkRoomEmojiResponse__ProtoDecoder;
import com.bytedance.android.live.liveinteract.wrds.ChannelRoomLinkSyncData;
import com.bytedance.android.live.liveinteract.wrds.IChannelRoomLinkSyncData;
import com.bytedance.android.livesdk.multilink.base.model.IActivityContent;
import com.bytedance.android.livesdk.multilink.base.model.IAddPriceSteps;
import com.bytedance.android.livesdk.multilink.base.model.ICheckAudienceLinkersResponse;
import com.bytedance.android.livesdk.multilink.base.model.IGalileoResponse;
import com.bytedance.android.livesdk.multilink.base.model.IGetInfoBeforeAddPriceResponse;
import com.bytedance.android.livesdk.multilink.base.model.IKtvActivityLinkResponse;
import com.bytedance.android.livesdk.multilink.base.model.ILabelBannerUrl;
import com.bytedance.android.livesdk.multilink.base.model.ILayoutConfigResponseData;
import com.bytedance.android.livesdk.multilink.base.model.IStyleLayoutConfig;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A2B, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A2B extends AbstractC21246917ya {
    public static final C2420509Ts LJ = new AbstractC21247017yb(0) { // from class: X.09Ts
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C0A2B.LJFF;
        }
    };
    public static final C0A2B LJFF = new C0A2B();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C0A2M.class, ILayoutConfigResponseData.class, LayoutConfigResponseData.class, IStyleLayoutConfig.class, LayoutConfigResponseData.StyleLayoutConfig.class, IGalileoResponse.class, GalileoResponse.class, IActivityContent.class, ActivityContent.class, IKtvActivityLinkResponse.class, KtvActivityLinkResponse.class, ILabelBannerUrl.class, LabelBannerUrl.class, ICheckAudienceLinkersResponse.class, CheckAudienceLinkersResponse.class, ContributeShowResponse.class, ContributeShowResponse.ResponseData.class, ContributeShowResponse.OwnerHonorInfo.class, GuestHonorInfo.class, HonorIconContent.class, IGetInfoBeforeAddPriceResponse.class, GetInfoBeforeAddPriceResponse.class, IAddPriceSteps.class, AddPriceSteps.class, IChannelRoomLinkSyncData.class, ChannelRoomLinkSyncData.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.linkmic_audience.SendEmojiResponse.ResponseData", "webcast.api.linkmic_audience.GetLayoutConfigResponse.ResponseData", "webcast.api.linkmic_audience.GetLayoutConfigResponse.StyleLayoutConfig", "webcast.api.linkmic_audience.GalileoResponse.ResponseData", "webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.ActivityContent", "webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.ResponseData", "webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.UrlInfo", "webcast.api.linkmic_audience.CheckAudienceLinkersResponse.Data", "webcast.api.linkmic_profit.ContributeShowResponse", "webcast.api.linkmic_profit.ContributeShowResponse.ResponseData", "webcast.api.linkmic_profit.ContributeShowResponse.OwnerHonorInfo", "webcast.data.GuestHonorInfo", "webcast.data.HonorIconContent", "webcast.api.linkmic_profit.GetInfoBeforeAddPriceResponse.ResponseData", "webcast.data.PaidLinkmicOptionalStep", "webcast.im.RoomChannelLinkMicSyncData"});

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
        SendTalkRoomEmojiResponse__ProtoDecoder.Companion.getClass();
        C0A29 c0a29 = LayoutConfigResponseData.Companion;
        c0a29.getClass();
        InterfaceC21248117ym<LayoutConfigResponseData> interfaceC21248117ym = LayoutConfigResponseData.META;
        c0a29.getClass();
        C0A2A c0a2a = LayoutConfigResponseData.StyleLayoutConfig.Companion;
        c0a2a.getClass();
        InterfaceC21248117ym<LayoutConfigResponseData.StyleLayoutConfig> interfaceC21248117ym2 = LayoutConfigResponseData.StyleLayoutConfig.META;
        c0a2a.getClass();
        C0A2C c0a2c = GalileoResponse.Companion;
        c0a2c.getClass();
        InterfaceC21248117ym<GalileoResponse> interfaceC21248117ym3 = GalileoResponse.META;
        c0a2c.getClass();
        C0A2D c0a2d = ActivityContent.Companion;
        c0a2d.getClass();
        InterfaceC21248117ym<ActivityContent> interfaceC21248117ym4 = ActivityContent.META;
        c0a2d.getClass();
        C0A2E c0a2e = KtvActivityLinkResponse.Companion;
        c0a2e.getClass();
        InterfaceC21248117ym<KtvActivityLinkResponse> interfaceC21248117ym5 = KtvActivityLinkResponse.META;
        c0a2e.getClass();
        C0A2F c0a2f = LabelBannerUrl.Companion;
        c0a2f.getClass();
        InterfaceC21248117ym<LabelBannerUrl> interfaceC21248117ym6 = LabelBannerUrl.META;
        c0a2f.getClass();
        C0A2G c0a2g = CheckAudienceLinkersResponse.Companion;
        c0a2g.getClass();
        InterfaceC21248117ym<CheckAudienceLinkersResponse> interfaceC21248117ym7 = CheckAudienceLinkersResponse.META;
        c0a2g.getClass();
        ContributeShowResponse.Companion.getClass();
        ContributeShowResponse.ResponseData.Companion.getClass();
        ContributeShowResponse.OwnerHonorInfo.Companion.getClass();
        GuestHonorInfo.Companion.getClass();
        HonorIconContent.Companion.getClass();
        C0A2K c0a2k = GetInfoBeforeAddPriceResponse.Companion;
        c0a2k.getClass();
        InterfaceC21248117ym<GetInfoBeforeAddPriceResponse> interfaceC21248117ym8 = GetInfoBeforeAddPriceResponse.META;
        c0a2k.getClass();
        C0A2H c0a2h = AddPriceSteps.Companion;
        c0a2h.getClass();
        InterfaceC21248117ym<AddPriceSteps> interfaceC21248117ym9 = AddPriceSteps.META;
        c0a2h.getClass();
        C2507009lJ c2507009lJ = ChannelRoomLinkSyncData.Companion;
        c2507009lJ.getClass();
        InterfaceC21248117ym<ChannelRoomLinkSyncData> interfaceC21248117ym10 = ChannelRoomLinkSyncData.META;
        c2507009lJ.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C0A2M.class, SendTalkRoomEmojiResponse__ProtoDecoder.META), TuplesKt.to(ILayoutConfigResponseData.class, interfaceC21248117ym), TuplesKt.to(LayoutConfigResponseData.class, interfaceC21248117ym), TuplesKt.to(IStyleLayoutConfig.class, interfaceC21248117ym2), TuplesKt.to(LayoutConfigResponseData.StyleLayoutConfig.class, interfaceC21248117ym2), TuplesKt.to(IGalileoResponse.class, interfaceC21248117ym3), TuplesKt.to(GalileoResponse.class, interfaceC21248117ym3), TuplesKt.to(IActivityContent.class, interfaceC21248117ym4), TuplesKt.to(ActivityContent.class, interfaceC21248117ym4), TuplesKt.to(IKtvActivityLinkResponse.class, interfaceC21248117ym5), TuplesKt.to(KtvActivityLinkResponse.class, interfaceC21248117ym5), TuplesKt.to(ILabelBannerUrl.class, interfaceC21248117ym6), TuplesKt.to(LabelBannerUrl.class, interfaceC21248117ym6), TuplesKt.to(ICheckAudienceLinkersResponse.class, interfaceC21248117ym7), TuplesKt.to(CheckAudienceLinkersResponse.class, interfaceC21248117ym7), TuplesKt.to(ContributeShowResponse.class, ContributeShowResponse.META), TuplesKt.to(ContributeShowResponse.ResponseData.class, ContributeShowResponse.ResponseData.META), TuplesKt.to(ContributeShowResponse.OwnerHonorInfo.class, ContributeShowResponse.OwnerHonorInfo.META), TuplesKt.to(GuestHonorInfo.class, GuestHonorInfo.META), TuplesKt.to(HonorIconContent.class, HonorIconContent.META), TuplesKt.to(IGetInfoBeforeAddPriceResponse.class, interfaceC21248117ym8), TuplesKt.to(GetInfoBeforeAddPriceResponse.class, interfaceC21248117ym8), TuplesKt.to(IAddPriceSteps.class, interfaceC21248117ym9), TuplesKt.to(AddPriceSteps.class, interfaceC21248117ym9), TuplesKt.to(IChannelRoomLinkSyncData.class, interfaceC21248117ym10), TuplesKt.to(ChannelRoomLinkSyncData.class, interfaceC21248117ym10));
    }
}
