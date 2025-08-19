package X;

import Y.AConsumerS94S0100000_6;
import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateSubtitleType;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Single;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0COt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C317200COt implements C0Q9Z {
    public final Context LIZ;
    public final WidgetManager LIZIZ;
    public InterfaceC317250COy LIZJ;
    public C317220COv LIZLLL;
    public C0Q98 LJ;
    public int LJFF;
    public boolean LJI;
    public C259820A0b LJII;

    @Override // X.C0Q9Z
    public final C317220COv LJI() {
        return this.LIZLLL;
    }

    @Override // X.C0Q9Z
    public final void LJFF() {
        ALogger.i("RadioStageContainerWidget", "[RadioSubtitleComponent][AudioSubtitle] onAnchorSetSubtitleStartBefore");
        LJIIIZ(this);
    }

    @Override // X.C0Q9Z
    public final void LIZ() {
        if (C669130Q6i.LIZJ(C307660Buz.LIZLLL())) {
            ALogger.e("RadioStageContainerWidget", "[RadioSubtitleComponent] onSubtitleStateChangeStop ab-off return");
            return;
        }
        ALogger.i("RadioStageContainerWidget", "[RadioSubtitleComponent][AudioSubtitle] onSubtitleStateStop");
        InterfaceC317250COy interfaceC317250COy = this.LIZJ;
        if (interfaceC317250COy != null) {
            interfaceC317250COy.onStop();
        }
    }

    @Override // X.C0Q9Z
    public final void LIZIZ() {
        ALogger.i("RadioStageContainerWidget", "[RadioSubtitleComponent][AudioSubtitle] onSubtitleStateStart");
        if (C669130Q6i.LIZJ(C307660Buz.LIZLLL())) {
            ALogger.e("RadioStageContainerWidget", "[RadioSubtitleComponent] onSubtitleStateChangeStart ab-off return");
            return;
        }
        InterfaceC317250COy interfaceC317250COy = this.LIZJ;
        if (interfaceC317250COy != null) {
            interfaceC317250COy.onStart();
        }
    }

    @Override // X.C0Q9Z
    public final void LIZJ() {
        if (!C307660Buz.LIZLLL()) {
            if (C669130Q6i.LIZJ(C307660Buz.LIZLLL())) {
                ALogger.e("RadioStageContainerWidget", "[RadioSubtitleComponent] onMessageSubtitleStart ab-off return");
                return;
            }
            InterfaceC317250COy interfaceC317250COy = this.LIZJ;
            if (interfaceC317250COy != null) {
                interfaceC317250COy.onStart();
            }
        }
    }

    @Override // X.C0Q9Z
    public final void LJ() {
        if (!C307660Buz.LIZLLL()) {
            if (C669130Q6i.LIZJ(C307660Buz.LIZLLL())) {
                ALogger.e("RadioStageContainerWidget", "[RadioSubtitleComponent] onMessageSubtitleStop ab-off return");
                return;
            }
            InterfaceC317250COy interfaceC317250COy = this.LIZJ;
            if (interfaceC317250COy != null) {
                interfaceC317250COy.onStop();
            }
        }
    }

    public final void LJIIJ() {
        C0Q98 c0q98 = this.LJ;
        if (c0q98 != null) {
            WidgetManager widgetManager = this.LIZIZ;
            if (widgetManager != null) {
                widgetManager.unload(c0q98);
            }
            this.LJ = null;
        }
        LJIIJJI();
    }

    @Override // X.C0Q9Z
    public final void LIZLLL() {
        ALogger.i("RadioStageContainerWidget", "[RadioSubtitleComponent][AudioSubtitle] onAnchorSetSubtitleSttopAfter");
        if (C669130Q6i.LIZJ(C307660Buz.LIZLLL())) {
            ALogger.i("RadioStageContainerWidget", "[RadioSubtitleComponent] onAnchorSetSubtitleStopAfter 实验命中off 不操作rtc");
            return;
        }
        LJIIJJI();
        InterfaceC317250COy interfaceC317250COy = this.LIZJ;
        if (interfaceC317250COy != null) {
            interfaceC317250COy.onStop();
        }
    }

    public final void LJIIJJI() {
        ILinkMediaManager iLinkMediaManagerLIZ;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        Client clientLJLLLLLL;
        if (C307660Buz.LIZLLL()) {
            C317220COv c317220COv = this.LIZLLL;
            if (c317220COv != null) {
                InterfaceC313400CAd interfaceC313400CAd = c317220COv.LIZLLL;
                if (interfaceC313400CAd != null && (iLinkMediaManagerLIZ2 = interfaceC313400CAd.LIZ()) != null && (clientLJLLLLLL = iLinkMediaManagerLIZ2.LJLLLLLL()) != null) {
                    clientLJLLLLLL.LJLJLLL();
                }
                InterfaceC313400CAd interfaceC313400CAd2 = c317220COv.LIZLLL;
                if (interfaceC313400CAd2 != null && (iLinkMediaManagerLIZ = interfaceC313400CAd2.LIZ()) != null) {
                    iLinkMediaManagerLIZ.LLD();
                }
                InterfaceC313400CAd interfaceC313400CAd3 = c317220COv.LIZLLL;
                if (interfaceC313400CAd3 != null) {
                    interfaceC313400CAd3.LJ(null);
                }
                c317220COv.LIZLLL = null;
            }
            this.LIZLLL = null;
        }
    }

    public final void LJIIIIZZ() {
        long id;
        if (this.LJII != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RadioSubtitleComponent] requestInitRtcInfo pre has: ");
            sb.append(this.LJII);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
            C259820A0b c259820A0b = this.LJII;
            Intrinsics.checkNotNull(c259820A0b);
            LJII(c259820A0b);
            return;
        }
        LinkApis linkApis = (LinkApis) LiveClient.get().getService(LinkApis.class);
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        if (iRoomLIZLLL != null) {
            id = iRoomLIZLLL.getId();
        } else {
            id = 0;
        }
        Single<C12M5<C259820A0b>> singlePreInitRtc = linkApis.preInitRtc(id);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        singlePreInitRtc.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (C0CP1) null, 48), 208), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (C0CP1) null, 49), 208));
    }

    public static void LJIIIZ(final C317200COt c317200COt) {
        c317200COt.LJFF = 0;
        if (C669130Q6i.LIZJ(C307660Buz.LIZLLL())) {
            ALogger.i("RadioStageContainerWidget", "[RadioSubtitleComponent] 实验命中off 不打开字幕");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RadioSubtitleComponent][AudioSubtitle] loadSubtitleBusinessWidget:");
        sb.append(c317200COt.LJ);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        if (c317200COt.LJ == null) {
            C0Q98 c0q98 = new C0Q98();
            c317200COt.LJ = c0q98;
            c0q98.z = c317200COt;
            c317200COt.LIZIZ.load(c317200COt.LJ);
        }
        if (!C307660Buz.LIZLLL()) {
            return;
        }
        int status = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().getStatus();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[RadioSubtitleComponent][AudioSubtitle] startSubTitleWithDependence subtitleSettingStatus:");
        sb2.append(status);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb2));
        if (status == IAudioSubtitleContent.SwitchStatus.SWITCH_UNKNOWN.getValue()) {
            final IAudioSubtitleContent iAudioSubtitleContent = (IAudioSubtitleContent) C21248617yr.LIZLLL(IAudioSubtitleContent.class);
            iAudioSubtitleContent.setStatus(IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue());
            C0Q9C.e.getClass();
            C0C6O c0c6oLIZJ = C0Q9D.LIZJ();
            if (c0c6oLIZJ == null) {
                return;
            }
            c0c6oLIZJ.Ye(iAudioSubtitleContent, UpdateSubtitleType.UNKNOWN, new InterfaceC316000CKd() { // from class: X.0COw
                @Override // X.InterfaceC316000CKd
                public final void LIZ(boolean z, CustomApiServerException customApiServerException) {
                    String message;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[RadioSubtitleComponent][AudioSubtitle] updateSubtitleSetting onResult isSuccess:");
                    sb3.append(z);
                    ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb3));
                    if (z) {
                        PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                        IAudioSubtitleContent iAudioSubtitleContent2 = iAudioSubtitleContent;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, iAudioSubtitleContent2);
                        C317200COt c317200COt2 = c317200COt;
                        c317200COt2.getClass();
                        if (C307660Buz.LIZLLL()) {
                            c317200COt2.LJIIIIZZ();
                            return;
                        }
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[RadioSubtitleComponent][AudioSubtitle] updateSubtitleSetting error:");
                    if (customApiServerException != null) {
                        message = customApiServerException.getMessage();
                    } else {
                        message = null;
                    }
                    sb4.append(message);
                    ALogger.e("RadioStageContainerWidget", StringBuilderCache.release(sb4));
                }
            });
            return;
        }
        if (status != IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue() || !C307660Buz.LIZLLL()) {
            return;
        }
        c317200COt.LJIIIIZZ();
    }

    public final void LJII(C259820A0b c259820A0b) {
        C317220COv c317220COv;
        InterfaceC313400CAd interfaceC313400CAd;
        ILinkMediaManager iLinkMediaManagerLIZ;
        C0CLQ c0clqLLIIIILZ;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        IRoom value;
        if (this.LIZLLL == null) {
            final C317220COv c317220COv2 = new C317220COv(this.LIZ, c259820A0b);
            this.LIZLLL = c317220COv2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RadioLinkRTCManager]initRTC: ");
            sb.append(c317220COv2.LIZIZ);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
            InterfaceC313400CAd interfaceC313400CAd2 = c317220COv2.LIZLLL;
            if (interfaceC313400CAd2 != null) {
                interfaceC313400CAd2.LIZIZ();
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                InterfaceC313400CAd interfaceC313400CAd3 = c317220COv2.LIZLLL;
                if (interfaceC313400CAd3 != null) {
                    long id = value.getId();
                    String ownerUserIdString = value.getOwnerUserIdString();
                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                    interfaceC313400CAd3.LJJ(id, ownerUserIdString, new C0CM2() { // from class: X.0AT2
                        @Override // X.C0CM2
                        public final IJoinChannelResult getPreRtcInfo() {
                            FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IJoinChannelResult.class);
                            C317220COv c317220COv3 = c317220COv2;
                            IJoinChannelResult iJoinChannelResult = (IJoinChannelResult) flexModel;
                            IJoinChannelResult.Companion companion = IJoinChannelResult.Companion;
                            String str = c317220COv3.LIZIZ.d;
                            if (str == null) {
                                str = "";
                            }
                            User user = C309360Bxj.LJIIJ().getUser();
                            companion.getClass();
                            ArrayList arrayList = new ArrayList();
                            AnchorLinkUser anchorLinkUser = new AnchorLinkUser();
                            anchorLinkUser.setUser(user);
                            anchorLinkUser.mLinkType = 2;
                            anchorLinkUser.mLinkmicId = 0L;
                            anchorLinkUser.mLinkmicIdStr = str;
                            arrayList.add(anchorLinkUser);
                            iJoinChannelResult.setLinkedUsers(arrayList);
                            return iJoinChannelResult;
                        }
                    });
                }
                C0C58.LJIIL().LJ = value.getOwnerUserIdString();
            }
            C0C58 c0c58LJIIL = C0C58.LJIIL();
            String str = c317220COv2.LIZIZ.d;
            if (str == null) {
                str = "";
            }
            c0c58LJIIL.LJFF = str;
            C0C58.LJIIL().LJIIJ = c317220COv2.LIZIZ.b;
            InterfaceC314190CDe interfaceC314190CDeCreateLinkInRoomView = ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IMiddlewareBroadcastService.class)).createLinkInRoomView(c317220COv2.LIZJ, c317220COv2.LIZ, 0);
            Intrinsics.checkNotNull(interfaceC314190CDeCreateLinkInRoomView);
            c317220COv2.LJ = interfaceC314190CDeCreateLinkInRoomView;
            InterfaceC313400CAd interfaceC313400CAd4 = c317220COv2.LIZLLL;
            if (interfaceC313400CAd4 != null && (iLinkMediaManagerLIZ2 = interfaceC313400CAd4.LIZ()) != null) {
                InterfaceC314190CDe interfaceC314190CDe = c317220COv2.LJ;
                if (interfaceC314190CDe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnchorVideoClient");
                    interfaceC314190CDe = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C317200COt.class.getSimpleName());
                sb2.append(" create set");
                iLinkMediaManagerLIZ2.LLJIJIL((InterfaceC316240CLb) interfaceC314190CDe, StringBuilderCache.release(sb2));
            }
            InterfaceC313400CAd interfaceC313400CAd5 = c317220COv2.LIZLLL;
            if (interfaceC313400CAd5 != null) {
                interfaceC313400CAd5.LJIILL(c317220COv2.LJII, true);
            }
        }
        C0Q98 c0q98 = this.LJ;
        if (c0q98 != null) {
            C317220COv c317220COv3 = this.LIZLLL;
            Intrinsics.checkNotNull(c317220COv3);
            InterfaceC639450Ovs liveStream = c317220COv3.LIZJ;
            Intrinsics.checkNotNull(liveStream);
            Intrinsics.checkNotNullParameter(liveStream, "liveStream");
            c0q98.d = liveStream;
        }
        C0Q98 c0q982 = this.LJ;
        if (c0q982 != null) {
            C317220COv c317220COv4 = this.LIZLLL;
            Intrinsics.checkNotNull(c317220COv4);
            InterfaceC313400CAd interfaceC313400CAd6 = c317220COv4.LIZLLL;
            Intrinsics.checkNotNull(interfaceC313400CAd6);
            ILinkMediaManager mediaManager = interfaceC313400CAd6.LIZ();
            Intrinsics.checkNotNullParameter(mediaManager, "mediaManager");
            c0q982.c = mediaManager;
        }
        C0Q98 c0q983 = this.LJ;
        if (c0q983 != null) {
            c0q983.Ig();
        }
        C317220COv c317220COv5 = this.LIZLLL;
        if ((c317220COv5 != null && (interfaceC313400CAd = c317220COv5.LIZLLL) != null && (iLinkMediaManagerLIZ = interfaceC313400CAd.LIZ()) != null && (c0clqLLIIIILZ = iLinkMediaManagerLIZ.LLIIIILZ()) != null && c0clqLLIIIILZ.LJ) || (c317220COv = this.LIZLLL) == null) {
            return;
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startRTC--currentScene:");
        sb3.append(currentScene);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb3));
        InterfaceC313400CAd interfaceC313400CAd7 = c317220COv.LIZLLL;
        if (interfaceC313400CAd7 == null) {
            return;
        }
        interfaceC313400CAd7.LJIJI(currentScene);
    }

    public C317200COt(Context context, WidgetManager subWidgetManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subWidgetManager, "subWidgetManager");
        this.LIZ = context;
        this.LIZIZ = subWidgetManager;
    }
}
