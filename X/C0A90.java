package X;

import com.bytedance.android.live.liveinteract.linkpanel.model.ActiveUser;
import com.bytedance.android.live.liveinteract.linkpanel.model.ActiveUser__ProtoDecoder;
import com.bytedance.android.live.liveinteract.linkpanel.model.AnchorFriendsBody__ProtoDecoder;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastCloseResponse;
import com.bytedance.android.live.liveinteract.linkpanel.model.InviteFriendsBody;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkMicRtsMessage;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkmicRtsKickOutContent;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkmicRtsUpdateLinkStatusContent;
import com.bytedance.android.livesdk.multilink.base.model.IActiveUser;
import com.bytedance.android.livesdk.multilink.base.model.IInteractiveScreenCastCloseResponse;
import com.bytedance.android.livesdk.multilink.base.model.IInviteFriendsBody;
import com.bytedance.android.livesdk.multilink.base.model.ILinkMicRtsMessage;
import com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent;
import com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A90, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A90 extends AbstractC21246917ya {
    public static final C2418509Sy LJ = new AbstractC21247017yb(0) { // from class: X.09Sy
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C0A90.LJFF;
        }
    };
    public static final C0A90 LJFF = new C0A90();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C0A92.class, IActiveUser.class, ActiveUser.class, ILinkMicRtsMessage.class, LinkMicRtsMessage.class, ILinkmicRtsKickOutContent.class, LinkmicRtsKickOutContent.class, ILinkmicRtsUpdateLinkStatusContent.class, LinkmicRtsUpdateLinkStatusContent.class, IInteractiveScreenCastCloseResponse.class, InteractiveScreenCastCloseResponse.class, IInviteFriendsBody.class, InviteFriendsBody.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.linkmic_audience.ListFriendsResponse.ResponseData", "webcast.api.linkmic_audience.ListFriendsResponse.UserInfo", "webcast.data.LinkmicRtsMessage", "webcast.data.LinkmicRtsKickOutContent", "webcast.data.LinkmicRtsUpdateLinkStatusContent", "webcast.api.linkmic_profit.InteractiveScreenCastCloseResponse.ResponseData", "webcast.api.linkmic_audience.InviteFriendResponse.ResponseData"});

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
        AnchorFriendsBody__ProtoDecoder.Companion.getClass();
        C0A96 c0a96 = ActiveUser__ProtoDecoder.Companion;
        c0a96.getClass();
        InterfaceC21248117ym<ActiveUser> interfaceC21248117ym = ActiveUser__ProtoDecoder.META;
        c0a96.getClass();
        C0A93 c0a93 = LinkMicRtsMessage.Companion;
        c0a93.getClass();
        InterfaceC21248117ym<LinkMicRtsMessage> interfaceC21248117ym2 = LinkMicRtsMessage.META;
        c0a93.getClass();
        C0A94 c0a94 = LinkmicRtsKickOutContent.Companion;
        c0a94.getClass();
        InterfaceC21248117ym<LinkmicRtsKickOutContent> interfaceC21248117ym3 = LinkmicRtsKickOutContent.META;
        c0a94.getClass();
        C0A95 c0a95 = LinkmicRtsUpdateLinkStatusContent.Companion;
        c0a95.getClass();
        InterfaceC21248117ym<LinkmicRtsUpdateLinkStatusContent> interfaceC21248117ym4 = LinkmicRtsUpdateLinkStatusContent.META;
        c0a95.getClass();
        C0A0S c0a0s = InteractiveScreenCastCloseResponse.Companion;
        c0a0s.getClass();
        InterfaceC21248117ym<InteractiveScreenCastCloseResponse> interfaceC21248117ym5 = InteractiveScreenCastCloseResponse.META;
        c0a0s.getClass();
        C2564709uc c2564709uc = InviteFriendsBody.Companion;
        c2564709uc.getClass();
        InterfaceC21248117ym<InviteFriendsBody> interfaceC21248117ym6 = InviteFriendsBody.META;
        c2564709uc.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C0A92.class, AnchorFriendsBody__ProtoDecoder.META), TuplesKt.to(IActiveUser.class, interfaceC21248117ym), TuplesKt.to(ActiveUser.class, interfaceC21248117ym), TuplesKt.to(ILinkMicRtsMessage.class, interfaceC21248117ym2), TuplesKt.to(LinkMicRtsMessage.class, interfaceC21248117ym2), TuplesKt.to(ILinkmicRtsKickOutContent.class, interfaceC21248117ym3), TuplesKt.to(LinkmicRtsKickOutContent.class, interfaceC21248117ym3), TuplesKt.to(ILinkmicRtsUpdateLinkStatusContent.class, interfaceC21248117ym4), TuplesKt.to(LinkmicRtsUpdateLinkStatusContent.class, interfaceC21248117ym4), TuplesKt.to(IInteractiveScreenCastCloseResponse.class, interfaceC21248117ym5), TuplesKt.to(InteractiveScreenCastCloseResponse.class, interfaceC21248117ym5), TuplesKt.to(IInviteFriendsBody.class, interfaceC21248117ym6), TuplesKt.to(InviteFriendsBody.class, interfaceC21248117ym6));
    }
}
