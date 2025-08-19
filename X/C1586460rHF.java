package X;

import Y.AConsumerS119S0100000_32;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586460rHF implements InterfaceC1578960r59 {
    public final InterfaceC1579180r5V LIZ;
    public final PublicScreenAreaPageType LIZIZ;
    public FrameLayout LIZJ;
    public WidgetElement LIZLLL;
    public InterfaceC1586490rHI LJ;
    public Disposable LJFF;
    public final String LJI;

    @Override // X.InterfaceC1578960r59
    public final String LLLZI() {
        return this.LJI;
    }

    @Override // X.InterfaceC1578960r59
    public final PublicScreenAreaPageType getPageType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLLLIL() {
        InterfaceC1586490rHI interfaceC1586490rHI = this.LJ;
        if (interfaceC1586490rHI != null) {
            interfaceC1586490rHI.LLLLLIL();
        }
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLLZLLLI() {
        InterfaceC1586490rHI interfaceC1586490rHI = this.LJ;
        if (interfaceC1586490rHI != null) {
            interfaceC1586490rHI.LLLLZLLLI();
        }
    }

    public C1586460rHF(InterfaceC1579180r5V currentChatChannel) {
        Intrinsics.checkNotNullParameter(currentChatChannel, "currentChatChannel");
        this.LIZ = currentChatChannel;
        this.LIZIZ = PublicScreenAreaPageType.ChatChannel;
        this.LJI = "聊天频道";
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLZIL(InterfaceC1586480rHH bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        WidgetElement widgetElement = this.LIZLLL;
        if (widgetElement != null) {
            bridge.LIZ().LJJJ(widgetElement);
        }
        this.LIZLLL = null;
        this.LJ = null;
    }

    public final void LIZ(InterfaceC1586480rHH interfaceC1586480rHH) {
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null) {
            WidgetElement widgetElementLJJIL = interfaceC1586480rHH.LIZ().LJJIL(frameLayout, ((IRoomChannelService) ServiceManager.LJIIJ(IRoomChannelService.class)).getChatChannelWidget(), false, true, new Object[]{Long.valueOf(this.LIZ.getChannelId())});
            this.LIZLLL = widgetElementLJJIL;
            this.LJ = (InterfaceC1586490rHI) widgetElementLJJIL.LJFF(InterfaceC1586490rHI.class);
        }
    }

    @Override // X.InterfaceC1578960r59
    public final View LLLZ(InterfaceC1586480rHH bridge) throws Throwable {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(bridge.getActivity()), R.layout.__res_0x7f0d38d8, null, false);
        this.LIZJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dcf);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1578960r59
    public final void LLLZIIL(InterfaceC1586480rHH bridge) {
        RoomContext roomContextLIZLLL;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        LIZ(bridge);
        if (PadConfigUtils.LIZJ() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, bridge.getDataCenter(), 0L, 2)) != null && ChatChannelUtils.LJIIJ(roomContextLIZLLL) && roomContextLIZLLL.mm1().getValue() == PadOrientation.PORTRAIT) {
            this.LJFF = roomContextLIZLLL.mm1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, bridge, 175), 299));
        }
    }
}
