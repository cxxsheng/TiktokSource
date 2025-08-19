package com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty;

import X.C0C7H;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1HWJ;
import X.C1HWL;
import X.C294310BYs;
import X.C294920BaR;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306630BtK;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307660Buz;
import X.C308510BwM;
import X.C309430Bxq;
import X.C662760PsN;
import X.C663070Pss;
import X.C663790Pu2;
import X.C666550PyU;
import X.C666560PyV;
import X.C666620Pyb;
import X.C666630Pyc;
import X.C666900Pz3;
import X.InterfaceC306190Bsc;
import X.InterfaceC663930PuG;
import X.InterfaceC664060PuT;
import X.RunnableC666590PyY;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MultiLinkAudioCommonEmptyMicSeatBasicLayer extends C666550PyU {
    public final LinkWindowLayoutConfig p;
    public HSImageView q;
    public final boolean r;
    public boolean s;

    @Override // X.C666550PyU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        LJJIJIIJIL(false);
    }

    @Override // X.C666550PyU
    public final int LJJI() {
        if (LJIIZILJ() == MicSeatScene.AUDIO_LINK_LARGE) {
            return R.drawable.__res_0x7f0869da;
        }
        return R.drawable.__res_0x7f0869d9;
    }

    @Override // X.C666550PyU
    public final C1HWJ LJJIFFI() {
        return new C1HWL(LJIILLIIL());
    }

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        switch (C663790Pu2.LIZ[LJIIZILJ().ordinal()]) {
            case 1:
                return R.layout.__res_0x7f0d3de4;
            case 2:
            case 3:
                return R.layout.__res_0x7f0d3ddc;
            case 4:
                return R.layout.__res_0x7f0d3ded;
            case 5:
                return R.layout.__res_0x7f0d3dde;
            case 6:
                return R.layout.__res_0x7f0d3ddd;
            default:
                return 0;
        }
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        switch (C663790Pu2.LIZ[LJIIZILJ().ordinal()]) {
            case 1:
                return "MultiLinkAudioCommonCPositionEmptyBasicLayer";
            case 2:
            case 3:
                return "MultiLinkAudioCommonEmptyBasicLayer";
            case 4:
                return "MultiLinkAudioCommonHamletEmptyBasicLayer";
            case 5:
                return "MultiLinkAudioCommonEnlargeStageEmptyBasicLayer";
            case 6:
                return "MultiLinkAudioCommonLargeEmptyBasicLayer";
            default:
                return "";
        }
    }

    @Override // X.C666550PyU
    public final void LJJ() {
        C666560PyV c666560PyV;
        if (LJIIL() != 1 && LJIIL() != 9 && !C666900Pz3.LIZIZ(LJIIL())) {
            if (LJIIL() == 5 && (c666560PyV = this.i) != null) {
                c666560PyV.LIZJ.setTextSize(1, 7.0f);
            }
        } else {
            C666560PyV c666560PyV2 = this.i;
            if (c666560PyV2 != null) {
                c666560PyV2.LIZJ.setTextSize(2, 6.0f);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kc1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new RunnableC666590PyY(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
        }
    }

    @Override // X.C666550PyU
    public final void LJJIII() {
        IVoiceLiveTheme iVoiceLiveThemeLJIJI;
        if (this.r && (iVoiceLiveThemeLJIJI = LJIJI()) != null && !C309430Bxq.LJIIL()) {
            if (!iVoiceLiveThemeLJIJI.isUgcImage() && IVoiceLiveTheme.Companion.isImageModelValid(iVoiceLiveThemeLJIJI.getSeatIcon())) {
                UIUtils.setViewVisibility(this.h, 8);
                C666560PyV c666560PyV = this.i;
                if (c666560PyV != null) {
                    c666560PyV.LJFF(0);
                }
                C666560PyV c666560PyV2 = this.i;
                if (c666560PyV2 != null) {
                    IImageModel seatIcon = iVoiceLiveThemeLJIJI.getSeatIcon();
                    c666560PyV2.LJIIIZ = seatIcon;
                    if (seatIcon != null && c666560PyV2.LIZ()) {
                        ImageUtil.LJ(c666560PyV2.LIZIZ, seatIcon, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            C666560PyV c666560PyV3 = this.i;
            if (c666560PyV3 != null) {
                c666560PyV3.LJ(LJJI());
            }
            LJJIJ();
        }
    }

    public final void LJJIJ() {
        Integer numValueOf;
        C666560PyV c666560PyV;
        C666560PyV c666560PyV2;
        if (LJIJJ() instanceof C666630Pyc) {
            InterfaceC663930PuG interfaceC663930PuGLJIJJ = LJIJJ();
            Intrinsics.checkNotNull(interfaceC663930PuGLJIJJ, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.feed.layerconfig.audio.AudioFeedLayerUIConfig");
            C666620Pyb c666620Pyb = ((C666630Pyc) interfaceC663930PuGLJIJJ).LIZ;
            String str = null;
            if (c666620Pyb != null) {
                str = c666620Pyb.LIZIZ;
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str) && (c666560PyV2 = this.i) != null) {
                c666560PyV2.LJII(str);
            }
            InterfaceC663930PuG interfaceC663930PuGLJIJJ2 = LJIJJ();
            Intrinsics.checkNotNull(interfaceC663930PuGLJIJJ2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.feed.layerconfig.audio.AudioFeedLayerUIConfig");
            C666620Pyb c666620Pyb2 = ((C666630Pyc) interfaceC663930PuGLJIJJ2).LIZ;
            if (c666620Pyb2 != null && (numValueOf = Integer.valueOf(c666620Pyb2.LIZ)) != null && numValueOf.intValue() > 0 && (c666560PyV = this.i) != null) {
                c666560PyV.LJ(numValueOf.intValue());
            }
        }
    }

    public final void LJJIIZI() {
        String strLIZJ;
        HSImageView hSImageView = this.q;
        int iIntValue = 0;
        if (hSImageView == null || hSImageView.getVisibility() != 0) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/voice_chat_guide.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView2 = this.q;
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
            UIUtils.setViewVisibility(this.q, 0);
            C0C7H.LJIIJ().getClass();
        }
        C307130Bu8.e.getClass();
        if (!C307120Bu7.LJII() && !C309430Bxq.LJIIL()) {
            C666560PyV c666560PyV = this.i;
            if (c666560PyV != null) {
                c666560PyV.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41a));
            }
            C666560PyV c666560PyV2 = this.i;
            if (c666560PyV2 != null && (strLIZJ = c666560PyV2.LIZJ()) != null) {
                Integer num = this.n;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iIntValue + 1);
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a63c));
                sb.append(strLIZJ);
                LiveAccessibilityHelper.LIZIZ(viewGroupLJIILLIIL, StringBuilderCache.release(sb), true);
            }
        }
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.add(Observable.timer(C0Q6W.LJJJJZ() * 1000, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 210), 90)));
        }
    }

    @Override // X.C666550PyU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        PositionNameTv positionNameTv = this.j;
        if (positionNameTv != null) {
            positionNameTv.LJJIIJ("#80000000");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.wjn);
        this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._085_res_0x7f0ab0fd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_s_res_0x7f0ab190);
    }

    public final void LJJIJIIJIL(boolean z) {
        String strLIZJ;
        int iIntValue;
        C663070Pss c663070Pss;
        HSImageView hSImageView = this.q;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        UIUtils.setViewVisibility(this.q, 4);
        C307130Bu8.e.getClass();
        if (!C307120Bu7.LJII()) {
            if (z) {
                if (!C309430Bxq.LJIIL() && (c663070Pss = this.e) != null) {
                    LJJIJIIJI(c663070Pss);
                    return;
                }
                return;
            }
            if (C309430Bxq.LJIIL()) {
                C666560PyV c666560PyV = this.i;
                if (c666560PyV != null) {
                    c666560PyV.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a419));
                }
                C666560PyV c666560PyV2 = this.i;
                if (c666560PyV2 == null || (strLIZJ = c666560PyV2.LIZJ()) == null) {
                    return;
                }
                Integer num = this.n;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iIntValue + 1);
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a63c));
                sb.append(strLIZJ);
                LiveAccessibilityHelper.LIZIZ(viewGroupLJIILLIIL, StringBuilderCache.release(sb), true);
                return;
            }
            C663070Pss c663070Pss2 = this.e;
            if (c663070Pss2 == null) {
                return;
            }
            LJJIJIIJI(c663070Pss2);
        }
    }

    public final void LJJIJIIJI(C663070Pss itemData) {
        String strLIZJ;
        C666560PyV c666560PyV;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        int iIntValue = 0;
        if (LJIIZILJ() == MicSeatScene.AUDIO_LINK_LARGE) {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() && C308510BwM.LJI(null) && this.n != null) {
                if (itemData.LJII()) {
                    C666560PyV c666560PyV2 = this.i;
                    if (c666560PyV2 != null) {
                        c666560PyV2.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11b0e9));
                    }
                } else {
                    Integer num = this.n;
                    Intrinsics.checkNotNull(num);
                    int iLIZIZ = C308510BwM.LIZIZ(num.intValue());
                    if (iLIZIZ != 1) {
                        if (iLIZIZ == 2 && (c666560PyV = this.i) != null) {
                            c666560PyV.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a541));
                        }
                    } else {
                        C666560PyV c666560PyV3 = this.i;
                        if (c666560PyV3 != null) {
                            c666560PyV3.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a542));
                        }
                    }
                }
            } else if (!C307660Buz.LIZLLL() && C294920BaR.LIZ().LIZJ) {
                C666560PyV c666560PyV4 = this.i;
                if (c666560PyV4 != null) {
                    c666560PyV4.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41c));
                }
            } else if (!itemData.LJII() && !C309430Bxq.LJJI()) {
                C666560PyV c666560PyV5 = this.i;
                if (c666560PyV5 != null) {
                    c666560PyV5.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a425));
                }
            } else {
                C666560PyV c666560PyV6 = this.i;
                if (c666560PyV6 != null) {
                    c666560PyV6.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a419));
                }
            }
        } else if (!C307660Buz.LIZLLL() && C294920BaR.LIZ().LIZJ) {
            C666560PyV c666560PyV7 = this.i;
            if (c666560PyV7 != null) {
                c666560PyV7.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41c));
            }
        } else if (itemData.LJII()) {
            C666560PyV c666560PyV8 = this.i;
            if (c666560PyV8 != null) {
                c666560PyV8.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41b));
            }
        } else {
            C306480Bt5.h.getClass();
            InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
            if (interfaceC306190BscLIZ != null && interfaceC306190BscLIZ.k3()) {
                C666560PyV c666560PyV9 = this.i;
                if (c666560PyV9 != null) {
                    c666560PyV9.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f1199bd));
                }
            } else {
                C666560PyV c666560PyV10 = this.i;
                if (c666560PyV10 != null) {
                    c666560PyV10.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a425));
                }
            }
        }
        C666560PyV c666560PyV11 = this.i;
        if (c666560PyV11 != null && (strLIZJ = c666560PyV11.LIZJ()) != null) {
            Integer num2 = this.n;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIntValue + 1);
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a63c));
            sb.append(strLIZJ);
            LiveAccessibilityHelper.LIZIZ(viewGroupLJIILLIIL, StringBuilderCache.release(sb), true);
        }
        LJJIJ();
    }

    @Override // X.C666550PyU, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ((C663070Pss) obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01e4  */
    @Override // X.C666550PyU
    /* renamed from: LJJIIJ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C663070Pss r7, int r8) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty.MultiLinkAudioCommonEmptyMicSeatBasicLayer.LIZIZ(X.0Pss, int):void");
    }

    @Override // X.C666550PyU, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((C663070Pss) obj, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkAudioCommonEmptyMicSeatBasicLayer(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.p = layoutConfig;
        this.r = true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C666550PyU
    /* renamed from: LJJIIJZLJL */
    public final void LJIIIZ(C663070Pss itemData, int i, Bundle payload) {
        C666560PyV c666560PyV;
        C663070Pss c663070Pss;
        C662760PsN c662760PsNLIZ;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        for (String str : payload.keySet()) {
            if (str != null) {
                switch (str.hashCode()) {
                    case 223389637:
                        if (str.equals("payload_key_friend_online_update") && (c662760PsNLIZ = itemData.LIZ()) != null && c662760PsNLIZ.LIZ != null) {
                            C662760PsN friendOnlineInviteeInfo = itemData.LIZ();
                            Intrinsics.checkNotNull(friendOnlineInviteeInfo);
                            Intrinsics.checkNotNullParameter(friendOnlineInviteeInfo, "friendOnlineInviteeInfo");
                            IBaseUser iBaseUser = friendOnlineInviteeInfo.LIZ;
                            if (iBaseUser != null) {
                                ImageUtil.LJIIL(this.l, iBaseUser.getAvatarThumb());
                                this.f = friendOnlineInviteeInfo;
                                C1HWJ c1hwj = this.f1987m;
                                if (c1hwj != null) {
                                    c1hwj.LIZJ();
                                }
                                C294310BYs.LIZJ(iBaseUser.getIdString());
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case 817798352:
                        if (str.equals("payload_key_position_item_update")) {
                            LJJIIZ();
                            break;
                        } else {
                            break;
                        }
                    case 1052690544:
                        if (str.equals("payload_key_theme_update")) {
                            LJJIII();
                            break;
                        } else {
                            break;
                        }
                    case 1074297423:
                        if (!str.equals("payload_key_interact_state_update") || (c663070Pss = this.e) == null) {
                            break;
                        } else {
                            LJJIJIIJI(c663070Pss);
                            break;
                        }
                    case 1486084776:
                        if (!str.equals("payload_key_dynamic_data_update_for_empty_info") || (c666560PyV = this.i) == null) {
                            break;
                        } else {
                            c666560PyV.LIZ = this.e;
                            c666560PyV.LJIIIIZZ();
                            break;
                        }
                        break;
                    case 1926167357:
                        if (!str.equals("payload_key_position_invite_guide_update") || !itemData.LJFF()) {
                            break;
                        } else {
                            LJJIIZI();
                            break;
                        }
                        break;
                }
            }
        }
        View view = this.g;
        if (view != null) {
            view.setImportantForAccessibility(2);
        }
        ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a63c));
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a419));
        LiveAccessibilityHelper.LIZIZ(viewGroupLJIILLIIL, StringBuilderCache.release(sb), true);
        LJJII(true);
    }
}
