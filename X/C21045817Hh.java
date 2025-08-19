package X;

import android.graphics.drawable.Animatable;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.IBattleDrawPropCardMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21045817Hh implements C07VH {
    public boolean b;
    public boolean c;
    public final List<IBattleDrawPropCardMessage> a = new ArrayList();
    public final C21045917Hi d = new InterfaceC21046117Hk() { // from class: X.17Hi
        @Override // X.InterfaceC21046117Hk
        public final void onStart() {
            this.LIZ.b = true;
        }

        @Override // X.InterfaceC21046117Hk
        public final void onEnd() {
            C21045817Hh c21045817Hh = this.LIZ;
            c21045817Hh.b = false;
            c21045817Hh.LIZ();
        }
    };

    @Override // X.C07VH
    public final void onStart() {
        this.c = true;
    }

    @Override // X.C07VH
    public final void onStop() {
        InterfaceC1162704Zy<C21046217Hl> interfaceC1162704ZyEl1;
        C21046217Hl value;
        this.c = false;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704ZyEl1 = giftContextLIZIZ.El1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            value.c = null;
        }
    }

    public final void LIZ() {
        IBattleDrawPropCardMessage iBattleDrawPropCardMessage;
        Long lValueOf;
        Long lValueOf2;
        final C21046217Hl value;
        IImageModel animation;
        String strLIZ;
        String str;
        String str2;
        Map<String, String> mapLIZLLL;
        IBaseUser currentUser;
        boolean z;
        String str3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RevPkState revPkStateLJII;
        InterfaceC20898516jU interfaceC20898516jULJIILL;
        InterfaceC1162704Zy<C21046217Hl> interfaceC1162704ZyEl1;
        int bottom = 0;
        if (((ArrayList) this.a).size() != 0 && !this.b && this.c) {
            Boolean boolValueOf = null;
            if (((ArrayList) this.a).size() == 0) {
                iBattleDrawPropCardMessage = null;
            } else {
                iBattleDrawPropCardMessage = (IBattleDrawPropCardMessage) ((ArrayList) this.a).remove(0);
                if (iBattleDrawPropCardMessage != null && iBattleDrawPropCardMessage.getBattleId() != 0) {
                    if (iBattleDrawPropCardMessage != null) {
                        lValueOf = Long.valueOf(iBattleDrawPropCardMessage.getBattleId());
                    } else {
                        lValueOf = null;
                    }
                    InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService();
                    if (revLinkControlService != null) {
                        lValueOf2 = Long.valueOf(revLinkControlService.LJJJJLL());
                    } else {
                        lValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        return;
                    }
                }
            }
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyEl1 = giftContextLIZIZ.El1()) != null) {
                value = interfaceC1162704ZyEl1.getValue();
            } else {
                value = null;
            }
            if (iBattleDrawPropCardMessage != null && (animation = iBattleDrawPropCardMessage.getAnimation()) != null) {
                if (value != null) {
                    C21045917Hi l = this.d;
                    Intrinsics.checkNotNullParameter(l, "l");
                    if (value.c == null) {
                        value.c = l;
                    }
                }
                if (value != null) {
                    if (iBattleDrawPropCardMessage.getStatus() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    List<String> urls = animation.getUrls();
                    if (urls != null && (str3 = urls.get(0)) != null) {
                        value.g = z;
                        InterfaceC21046117Hk interfaceC21046117Hk = value.c;
                        if (interfaceC21046117Hk != null) {
                            interfaceC21046117Hk.onStart();
                        }
                        HSImageView hSImageView = value.b;
                        if (hSImageView != null) {
                            hSImageView.setVisibility(0);
                        }
                        HSImageView hSImageView2 = value.b;
                        if (hSImageView2 != null) {
                            layoutParams = hSImageView2.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.leftMargin = (C1621630sBy.LJJI() - marginLayoutParams.width) / 2;
                            InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
                            if (pkService != null) {
                                revPkStateLJII = pkService.LJII();
                            } else {
                                revPkStateLJII = null;
                            }
                            C175I multiAnchorService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getMultiAnchorService();
                            if (multiAnchorService != null && (interfaceC20898516jULJIILL = multiAnchorService.LJIILL()) != null) {
                                boolValueOf = Boolean.valueOf(interfaceC20898516jULJIILL.E4());
                            }
                            if (C270180Abd.LIZ(C20866216eH.LIZ(), 4) && (revPkStateLJII == RevPkState.PK || revPkStateLJII == RevPkState.PENAL)) {
                                C1479660oUz c1479660oUzBc = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().Bc();
                                bottom = c1479660oUzBc.LIZ + c1479660oUzBc.LIZJ;
                            } else if (C270180Abd.LIZ(C20866216eH.LIZ(), 64) && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                IMultiAnchorEvent multiAnchorStatus = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getMultiAnchorStatus();
                                if (multiAnchorStatus != null) {
                                    bottom = multiAnchorStatus.getBottom();
                                }
                            } else {
                                float fLJIL = (C1621630sBy.LJIL() - C1621630sBy.LJJII()) * 0.6f;
                                if (fLJIL >= 0.0f) {
                                    bottom = (int) fLJIL;
                                }
                            }
                            marginLayoutParams.topMargin = bottom - (marginLayoutParams.height / 2);
                        }
                        HSImageView hSImageView3 = value.b;
                        if (hSImageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, marginLayoutParams);
                        }
                        HSImageView hSImageView4 = value.b;
                        if (hSImageView4 != null) {
                            hSImageView4.setTranslationX(0.0f);
                        }
                        HSImageView hSImageView5 = value.b;
                        if (hSImageView5 != null) {
                            hSImageView5.setTranslationY(0.0f);
                        }
                        HSImageView hSImageView6 = value.b;
                        if (hSImageView6 != null) {
                            hSImageView6.setAlpha(1.0f);
                        }
                        HSImageView hSImageView7 = value.b;
                        if (hSImageView7 != null) {
                            hSImageView7.setScaleX(1.0f);
                        }
                        HSImageView hSImageView8 = value.b;
                        if (hSImageView8 != null) {
                            hSImageView8.setScaleY(1.0f);
                        }
                        AnimatedDrawable2 animatedDrawable2 = value.d;
                        if (animatedDrawable2 != null) {
                            animatedDrawable2.stop();
                        }
                        HSImageView hSImageView9 = value.b;
                        if (hSImageView9 != null) {
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str3);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zUT
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String str4, Object obj, Animatable animatable) {
                                    AnimatedDrawable2 animatedDrawable22;
                                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable22 = (AnimatedDrawable2) animatable) != null) {
                                        C21046217Hl c21046217Hl = value;
                                        c21046217Hl.d = animatedDrawable22;
                                        animatedDrawable22.setLoopCount(1);
                                        AnimatedDrawable2 animatedDrawable23 = c21046217Hl.d;
                                        if (animatedDrawable23 != null) {
                                            animatedDrawable23.start();
                                        }
                                        AnimatedDrawable2 animatedDrawable24 = c21046217Hl.d;
                                        if (animatedDrawable24 != null) {
                                            FrescoHackExtKt.setDropFramesFrameScheduler(animatedDrawable24);
                                        }
                                        AnimatedDrawable2 animatedDrawable25 = c21046217Hl.d;
                                        if (animatedDrawable25 != null) {
                                            animatedDrawable25.setAnimationListener(c21046217Hl.k);
                                        }
                                    }
                                }
                            });
                            hSImageView9.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        }
                    } else {
                        HSImageView hSImageView10 = value.b;
                        if (hSImageView10 != null) {
                            hSImageView10.setVisibility(8);
                        }
                        InterfaceC21046117Hk interfaceC21046117Hk2 = value.c;
                        if (interfaceC21046117Hk2 != null) {
                            interfaceC21046117Hk2.onEnd();
                        }
                    }
                }
                HashMap map = new HashMap();
                C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
                if (c17pt == null || (currentUser = c17pt.getCurrentUser()) == null || (strLIZ = C1639270seQ.LIZ(currentUser)) == null) {
                    strLIZ = "";
                }
                map.put("user_id", strLIZ);
                if (iBattleDrawPropCardMessage.getReason() == 2) {
                    str = "high_money";
                } else if (iBattleDrawPropCardMessage.getReason() == 3) {
                    str = "send_buff_card_gift";
                } else {
                    str = "mvp";
                }
                map.put("get_type", str);
                if (iBattleDrawPropCardMessage.getStatus() == 1) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                map.put("is_get_buffer_card", str2);
                map.put("prop_id", String.valueOf(iBattleDrawPropCardMessage.getId()));
                InterfaceC21058917Mi revLinkControlService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService();
                if (revLinkControlService2 != null && (mapLIZLLL = revLinkControlService2.LIZLLL()) != null) {
                    map.putAll(mapLIZLLL);
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_get_buffer_card_result_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }
}
