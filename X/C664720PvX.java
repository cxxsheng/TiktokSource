package X;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* renamed from: X.0PvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664720PvX extends MultilinkHamletBasicGuestMicSeatLayer {
    public final Queue<Integer> C;
    public boolean D;
    public ViewGroup E;
    public HSImageView F;
    public TextView G;
    public LinearLayout H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public ConstraintLayout f1984J;
    public final String K;

    @Override // X.C664680PvT, X.InterfaceC663300PtF
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.C664680PvT, X.InterfaceC663300PtF
    public final boolean LJFF() {
        return true;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d37e1;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkHamletAvatarUserInfoLayer";
    }

    @Override // X.C664690PvU, X.C664680PvT
    public final View LJJIIJZLJL() {
        return this.h;
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663300PtF
    public final C659260Pmj LJI() {
        return super.LJI();
    }

    @Override // X.C664690PvU, X.C664680PvT
    public final Integer LJJIIZ() {
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(32));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer
    public final void LJJJJLI() {
        LJIILLIIL().setVisibility(0);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        this.y.dispose();
        ((LinkedList) this.C).clear();
    }

    @Override // X.C664690PvU, X.C664680PvT
    public final void LJJ() throws NumberFormatException {
        super.LJJ();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = LJJJ();
        if (iLinkPlayerInfoBridgeLJJJ != null && iLinkPlayerInfoBridgeLJJJ.isEnlarged()) {
            View view = this.o;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        View view2 = this.o;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    public final void LJJJJLL() {
        TextView textView;
        CharSequence text;
        if (this.D) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRequestSongGoldIncreaseAnimTask: poll size ");
        sb.append(((LinkedList) this.C).size());
        ALogger.d("MultiLinkHamletAvatarUserInfoLayer", StringBuilderCache.release(sb));
        Integer num = (Integer) ((LinkedList) this.C).poll();
        if (num != null) {
            int iIntValue = num.intValue();
            this.D = true;
            LinearLayout linearLayout = this.H;
            if (linearLayout != null) {
                LayoutParamExtensionsKt.LJIILIIL(linearLayout, C1621630sBy.LIZJ(4.0f));
            }
            TextView textView2 = this.G;
            if (textView2 != null) {
                textView2.setTextSize(22.0f);
            }
            if (iIntValue < 10) {
                LinearLayout linearLayout2 = this.H;
                if (linearLayout2 != null) {
                    LayoutParamExtensionsKt.LJIILIIL(linearLayout2, C1621630sBy.LIZJ(10.0f));
                }
            } else if (iIntValue > 99 && (textView = this.G) != null) {
                textView.setTextSize(14.0f);
            }
            TextView textView3 = this.G;
            if (textView3 != null) {
                String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startRequestSongMicSeatAnim start: anim text: ");
            TextView textView4 = this.G;
            if (textView4 != null) {
                text = textView4.getText();
            } else {
                text = null;
            }
            sb2.append((Object) text);
            ALogger.d("MultiLinkHamletAvatarUserInfoLayer", StringBuilderCache.release(sb2));
            LinearLayout linearLayout3 = this.H;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            Uri uri = Uri.parse(this.K);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0Pvs
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String id, Object obj, final Animatable animatable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (animatable instanceof AnimatedDrawable2) {
                        final C664720PvX c664720PvX = this.LIZ;
                        ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0Pvq
                            public int a = -1;

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStop(AnimatedDrawable2 drawable) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                HSImageView hSImageView = c664720PvX.F;
                                if (hSImageView != null) {
                                    hSImageView.setVisibility(8);
                                }
                                LinearLayout linearLayout4 = c664720PvX.H;
                                if (linearLayout4 != null) {
                                    linearLayout4.setVisibility(8);
                                }
                                C664720PvX c664720PvX2 = c664720PvX;
                                c664720PvX2.D = false;
                                c664720PvX2.LJJJJLL();
                            }

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                if (i < this.a) {
                                    ((AnimatedDrawable2) animatable).stop();
                                }
                                this.a = i;
                            }
                        });
                    }
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            HSImageView hSImageView = this.F;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            LinearLayout linearLayout4 = this.H;
            if (linearLayout4 != null) {
                TimonTransmit.android_view_View_postDelayed(linearLayout4, new Runnable() { // from class: X.0Pvx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout5 = this.a.H;
                        if (linearLayout5 != null) {
                            linearLayout5.setVisibility(0);
                        }
                    }
                }, 200L);
            }
            HSImageView hSImageView2 = this.F;
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
        }
    }

    @Override // X.C664690PvU
    public final void LJJJJIZL(int i) {
        ConstraintLayout constraintLayout = this.f1984J;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(i);
        }
    }

    @Override // X.C664690PvU, X.C664680PvT
    public final void LJJIL(int i) {
        if (i != 0) {
            View view = this.I;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        View view2 = this.I;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0sd_res_0x7f0aae5c);
        this.F = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.v3__res_0x7f0a9093);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.v4b);
        this.H = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.v4a);
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_f_res_0x7f0ab183);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bd_res_0x7f0ab1f9);
        this.f1984J = constraintLayout;
        if (constraintLayout != null) {
            final float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(16);
            constraintLayout.setOutlineProvider(new ViewOutlineProvider(fLJIIIZ) { // from class: X.0LsP
                public final float LIZ;

                {
                    this.LIZ = fLJIIIZ;
                }

                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getWidth() - view.getPaddingRight(), view.getHeight() - view.getPaddingBottom()), this.LIZ);
                }
            });
        }
        ConstraintLayout constraintLayout2 = this.f1984J;
        if (constraintLayout2 != null) {
            constraintLayout2.setClipToOutline(true);
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setFilters(new InputFilter[]{new C0BT2(4)});
        }
        if (LJIIL() != 0 && !C666900Pz3.LIZ(LJIIL())) {
            ViewGroup viewGroup = this.E;
            if (viewGroup != null) {
                LayoutParamExtensionsKt.LJIIL(viewGroup, 0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1gp_res_0x7f0ab2cd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(0.6f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(0.6f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kfy);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleX(0.6f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(0.6f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_v_res_0x7f0ab16b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setScaleX(0.6f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setScaleY(0.6f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._31i_res_0x7f0ac2b3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setScaleY(0.6f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_a_res_0x7f0ab17e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, C1621630sBy.LIZJ(2.0f));
                LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(8.0f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            }
            View view = this.o;
            if (view != null) {
                view.setScaleX(0.6f);
            }
            View view2 = this.o;
            if (view2 != null) {
                view2.setScaleY(0.6f);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, C664550PvG itemData) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(i, itemData);
        ((LinkedList) this.C).clear();
        LJJJJL().LIZIZ(itemData.LJIIJ.LIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664720PvX(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, layoutConfig, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.C = new LinkedList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/request_song_avatar_mic_seat_anim.webp");
        this.K = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer, X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIJ */
    public final void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Integer num;
        List<C0CIO> list;
        String idString;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        for (String str : payload.keySet()) {
            if (str != null) {
                String anchorId = null;
                switch (str.hashCode()) {
                    case -2054590407:
                        if (str.equals("payload_key_play_mode_state_update")) {
                            IBaseUser user = itemData.LJIIJ.LIZ.getUser();
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            IRoom iRoom = itemData.LJII;
                            if (iRoom != null) {
                                anchorId = iRoom.getAnchorId();
                            }
                            if (Intrinsics.areEqual(idString, anchorId)) {
                                LIZIZ(i, itemData);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -715388833:
                        if (str.equals("payload_key_is_c_position_update")) {
                            break;
                        } else {
                            break;
                        }
                    case -703589172:
                        if (str.equals("payload_key_user_position")) {
                            break;
                        } else {
                            break;
                        }
                    case 1837268949:
                        if (str.equals("payload_key_interact_song_golden_mic_info_list_update")) {
                            Object obj = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST");
                            if (!TypeIntrinsics.isMutableList(obj) || (list = (List) obj) == null) {
                                break;
                            } else {
                                for (C0CIO info : list) {
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    LJJJJL().LIZLLL();
                                    if (info.LIZIZ > 0) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("updateRequestSongMicInfo: info.goldMicrophoneNum: ");
                                        sb.append(info.LIZIZ);
                                        sb.append("  info.increase: ");
                                        sb.append(info.LIZLLL);
                                        sb.append(" animQueue#size: ");
                                        sb.append(((LinkedList) this.C).size());
                                        sb.append(" isPlayingIncreaseAnim: ");
                                        sb.append(this.D);
                                        ALogger.d("MultiLinkHamletAvatarUserInfoLayer", StringBuilderCache.release(sb));
                                        Integer num2 = info.LIZLLL;
                                        if (num2 != null && num2.intValue() > 0) {
                                            ((LinkedList) this.C).add(info.LIZLLL);
                                            LJJJJLL();
                                        }
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("interact_song_golden_mic_info_list size: ");
                                sb2.append(list.size());
                                sb2.append(" and list clear");
                                ALogger.d("MultiLinkHamletAvatarUserInfoLayer", StringBuilderCache.release(sb2));
                                list.clear();
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1944873790:
                        if (str.equals("payload_key_feedview_interact_song_sub_ui_layout_update")) {
                            Object obj2 = itemData.LJIIJ.LIZLLL.get("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_SUB_UI_LAYOUT");
                            if (!(obj2 instanceof Integer) || (num = (Integer) obj2) == null) {
                                break;
                            } else {
                                num.intValue();
                                LJJJJLI();
                                break;
                            }
                        } else {
                            continue;
                        }
                        break;
                }
                LIZIZ(i, itemData);
            }
        }
    }
}
