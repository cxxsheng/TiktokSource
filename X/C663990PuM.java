package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkCommonEmptyMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.special.MultiLinkAudioCommonSpecialMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.special.MultiLinkCommonSpecialMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty.MultiLinkAudioCommonEmptyMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663990PuM {
    public static final /* synthetic */ int LIZ = 0;

    public static C663830Pu6 LJ(ViewGroup parent, final MicSeatScene scene, final InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        MultiLinkPreOnlineMicSeatBasicLayer multiLinkPreOnlineMicSeatBasicLayer = new MultiLinkPreOnlineMicSeatBasicLayer(scene, linkSeatAbilityProvider) { // from class: X.0Pu0
            @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer
            public final void LJIJJLI() {
                InterfaceC664060PuT interfaceC664060PuTLJIILJJIL;
                C663570Ptg c663570Ptg = this.h;
                if (c663570Ptg != null && (interfaceC664060PuTLJIILJJIL = LJIILJJIL()) != null) {
                    interfaceC664060PuTLJIILJJIL.LJJIIJZLJL(c663570Ptg);
                }
            }

            @Override // X.AbstractC663290PtE
            public final String LJIILL() {
                int i = C663780Pu1.LIZ[LJIIZILJ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return "";
                    }
                    return "MultiLinkAudioCommonLargePreOnlineLayer";
                }
                return "MultiLinkAudioCommonPreOnlineLayer";
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer
            public final void LJIL() {
                TextView textView;
                if (LJIIZILJ() == MicSeatScene.AUDIO_LINK_STAGE_ENLARGE && (textView = this.e) != null) {
                    textView.setTextSize(1, 8.0f);
                }
            }

            @Override // X.AbstractC663290PtE
            public final int LJIILIIL() {
                int i = C663780Pu1.LIZ[LJIIZILJ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return 0;
                        }
                        return R.layout.__res_0x7f0d3de2;
                    }
                    return R.layout.__res_0x7f0d3e02;
                }
                return R.layout.__res_0x7f0d3e03;
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer, X.InterfaceC663840Pu7
            public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
                LIZIZ((C663570Ptg) obj, i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(scene, linkSeatAbilityProvider);
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer
            /* renamed from: LJIJI */
            public final void LIZIZ(C663570Ptg itemData, int i) {
                ImageView imageView;
                ViewGroup.LayoutParams layoutParams;
                TextView textView;
                IBaseUser iBaseUser;
                int i2;
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                super.LIZIZ(itemData, i);
                C663570Ptg c663570Ptg = this.h;
                if (c663570Ptg != null && (iBaseUser = c663570Ptg.LJIIJ) != null) {
                    ImageView imageView2 = this.d;
                    IImageModel avatarThumb = iBaseUser.getAvatarThumb();
                    MicSeatScene micSeatSceneLJIIZILJ = LJIIZILJ();
                    MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_LARGE;
                    int i3 = R.dimen.__res_0x7f070e00;
                    if (micSeatSceneLJIIZILJ == micSeatScene) {
                        i2 = R.dimen.__res_0x7f070e00;
                    } else {
                        i2 = R.dimen.__res_0x7f070dfd;
                    }
                    int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(i2);
                    if (LJIIZILJ() != micSeatScene) {
                        i3 = R.dimen.__res_0x7f070dfd;
                    }
                    LiveImageUtils.LJIL(imageView2, avatarThumb, iLJIIIIZZ, C1621630sBy.LJIIIIZZ(i3));
                }
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isVoiceMultiEnlargeSeat(LinkPanelUtilKt.LIZLLL(), i) && (textView = this.e) != null) {
                    textView.setTranslationY(C1621630sBy.LIZJ(-7.0f));
                }
                if (LinkPanelUtilKt.LIZLLL() == 28 && (imageView = this.d) != null && (layoutParams = imageView.getLayoutParams()) != null) {
                    layoutParams.width = C1621630sBy.LIZJ(37.0f);
                    layoutParams.height = C1621630sBy.LIZJ(37.0f);
                }
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer, X.InterfaceC663840Pu7
            public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
                LJIIIZ((C663570Ptg) obj, i, bundle);
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline.MultiLinkPreOnlineMicSeatBasicLayer
            /* renamed from: LJIJJ */
            public final void LJIIIZ(C663570Ptg itemData, int i, Bundle payload) {
                C663570Ptg c663570Ptg;
                IBaseUser iBaseUser;
                int i2;
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                Intrinsics.checkNotNullParameter(payload, "payload");
                super.LJIIIZ(itemData, i, payload);
                for (String str : payload.keySet()) {
                    if (str != null) {
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1993550306) {
                            if (iHashCode != -1199872866) {
                                if (iHashCode == -117213154 && str.equals("payload_key_pre_online_position_item_update")) {
                                    LJJI();
                                }
                            } else if (str.equals("payload_key_pre_online_link_player_status_update")) {
                                LJJ(itemData.LJIIJJI);
                            }
                        } else if (str.equals("payload_key_pre_online_user_update") && (c663570Ptg = this.h) != null && (iBaseUser = c663570Ptg.LJIIJ) != null) {
                            ImageView imageView = this.d;
                            IImageModel avatarThumb = iBaseUser.getAvatarThumb();
                            MicSeatScene micSeatSceneLJIIZILJ = LJIIZILJ();
                            MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_LARGE;
                            int i3 = R.dimen.__res_0x7f070e00;
                            if (micSeatSceneLJIIZILJ == micSeatScene) {
                                i2 = R.dimen.__res_0x7f070e00;
                            } else {
                                i2 = R.dimen.__res_0x7f070dfd;
                            }
                            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(i2);
                            if (LJIIZILJ() != micSeatScene) {
                                i3 = R.dimen.__res_0x7f070dfd;
                            }
                            LiveImageUtils.LJIL(imageView, avatarThumb, iLJIIIIZZ, C1621630sBy.LJIIIIZZ(i3));
                        }
                    }
                }
            }
        };
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(multiLinkPreOnlineMicSeatBasicLayer);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LJII(ViewGroup parent, MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        MultiLinkCommonSpecialMicSeatBasicLayer multiLinkCommonSpecialMicSeatBasicLayer = new MultiLinkCommonSpecialMicSeatBasicLayer(scene, linkSeatAbilityProvider);
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(multiLinkCommonSpecialMicSeatBasicLayer);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LJI(ViewGroup parent, MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        C664700PvV c664700PvV = new C664700PvV(scene, linkSeatAbilityProvider);
        C664580PvJ c664580PvJ = new C664580PvJ(scene, linkSeatAbilityProvider);
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(c664700PvV);
        c663830Pu6.LJ(new C664250Pum(c664700PvV, scene, linkSeatAbilityProvider));
        c663830Pu6.LJ(c664580PvJ);
        boolean z = C0BST.LIZ;
        c663830Pu6.LJ(new C663430PtS(c664700PvV, linkSeatAbilityProvider));
        c663830Pu6.LJ(new C664530PvE(scene, c664580PvJ, c664700PvV, linkSeatAbilityProvider));
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LIZLLL(ViewGroup parent, MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        MultiLinkAudioCommonSpecialMicSeatBasicLayer multiLinkAudioCommonSpecialMicSeatBasicLayer = new MultiLinkAudioCommonSpecialMicSeatBasicLayer(scene, layoutConfig, linkSeatAbilityProvider);
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(multiLinkAudioCommonSpecialMicSeatBasicLayer);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LJFF(ViewGroup parent, MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        MultiLinkCommonEmptyMicSeatBasicLayer multiLinkCommonEmptyMicSeatBasicLayer = new MultiLinkCommonEmptyMicSeatBasicLayer(scene, layoutConfig, linkSeatAbilityProvider);
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(multiLinkCommonEmptyMicSeatBasicLayer);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LIZ(ViewGroup parent, final MicSeatScene scene, final InterfaceC664370Puy layerGetter, final SeatAnimEngineWrapper seatAnimEngineWrapper, final InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layerGetter, "layerGetter");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        C663160Pt1 c663160Pt1 = new C663160Pt1(layerGetter, seatAnimEngineWrapper, scene, linkSeatAbilityProvider) { // from class: X.0Ptz
            @Override // X.C663160Pt1, X.AbstractC663290PtE
            public final int LJIILIIL() {
                int i = C663750Pty.LIZ[LJIIZILJ().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return R.layout.__res_0x7f0d3df2;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return R.layout.__res_0x7f0d3df2;
                            }
                            return R.layout.__res_0x7f0d3e04;
                        }
                        return R.layout.__res_0x7f0d3dfd;
                    }
                    return R.layout.__res_0x7f0d3e01;
                }
                return R.layout.__res_0x7f0d3de5;
            }

            @Override // X.C663160Pt1, X.AbstractC663290PtE
            public final String LJIILL() {
                int i = C663750Pty.LIZ[LJIIZILJ().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return "MultiLinkAudioCommonGuestAnimLayer";
                    }
                    if (i != 3) {
                        if (i != 4) {
                            return "MultiLinkAudioCommonGuestAnimLayer";
                        }
                        return "MultiLinkAudioCommonEnlargeStageAnimLayer";
                    }
                    return "MultiLinkAudioCommonHamletAnimLayer";
                }
                return "MultiLinkAudioCommonCPositionAnimLayer";
            }

            {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
            }
        };
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(c663160Pt1);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LIZIZ(ViewGroup parent, MicSeatScene scene, C666630Pyc c666630Pyc, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        MultiLinkAudioCommonEmptyMicSeatBasicLayer multiLinkAudioCommonEmptyMicSeatBasicLayer = new MultiLinkAudioCommonEmptyMicSeatBasicLayer(scene, layoutConfig, linkSeatAbilityProvider);
        multiLinkAudioCommonEmptyMicSeatBasicLayer.LJIL(c666630Pyc);
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(multiLinkAudioCommonEmptyMicSeatBasicLayer);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }

    public static C663830Pu6 LIZJ(ViewGroup parent, MicSeatScene scene, C666630Pyc c666630Pyc, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        C664690PvU c664690PvU = new C664690PvU(scene, layoutConfig, linkSeatAbilityProvider);
        c664690PvU.LJIL(c666630Pyc);
        C664540PvF c664540PvF = new C664540PvF(scene, layoutConfig, linkSeatAbilityProvider);
        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
        c663830Pu6.LJ(c664690PvU);
        c663830Pu6.LJ(new C664090PuW(c664690PvU, scene, linkSeatAbilityProvider));
        MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_HAMLET_AVATAR;
        if (scene != micSeatScene) {
            c663830Pu6.LJ(c664540PvF);
        }
        if (scene != micSeatScene && scene != MicSeatScene.AUDIO_LINK_STAGE_ENLARGE) {
            c663830Pu6.LJ(new C664500PvB(scene, c664540PvF, c664690PvU, linkSeatAbilityProvider));
        } else {
            c663830Pu6.LJ(new C664650PvQ(scene, c664690PvU, linkSeatAbilityProvider));
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c663830Pu6.LIZ(context);
        return c663830Pu6;
    }
}
