package com.bytedance.android.live.profile.ui.component.descriptioncomponent;

import X.AbstractC954790aqQ;
import X.AbstractViewOnClickListenerC955610ark;
import X.C0BZY;
import X.C1458150nwI;
import X.C1486650ogG;
import X.C1621630sBy;
import X.C175I;
import X.C289910BHu;
import X.C953670aoc;
import X.C954090apI;
import X.C954670aqE;
import X.C954840aqV;
import X.InterfaceC1460850o0e;
import X.InterfaceC1636390sZm;
import X.InterfaceC954680aqF;
import X.InterfaceC954730aqK;
import X.InterfaceC954770aqO;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import X.InterfaceC956550atG;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner;
import com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUIConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.ALambdaS598S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileGiftExhibitionComponent extends AbstractC954790aqQ {
    public static final int LJIJ = UtilityKotlinExtentionsKt.LJIIJ(6);
    public static final PluginProperty<C954670aqE> LJIJI = new PluginProperty<>("live_profile_gift_exhibition_anim_info", new C954670aqE());
    public static final PluginProperty<Set<Integer>> LJIJJ = new PluginProperty<>("live_profile_gift_exhibition_grad_update_record", new LinkedHashSet());
    public final InterfaceC954850aqW LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public HSImageView LJI;
    public HSImageView LJII;
    public HSImageView LJIIIIZZ;
    public LinearLayout LJIIIZ;
    public LinearLayout LJIIJ;
    public Disposable LJIIJJI;
    public Disposable LJIIL;
    public Disposable LJIILIIL;
    public AnimatorSet LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final InterfaceC954680aqF LJIIZILJ;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.GiftExhibition.INSTANCE;
    }

    public static int LJIILJJIL() {
        Integer value = new SettingKey<Integer>() { // from class: X.04TL
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.intValue();
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIJJI = null;
        Disposable disposable2 = this.LJIIL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIIL = null;
        Disposable disposable3 = this.LJIILIIL;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.LJIILIIL = null;
        this.LJIILL = true;
        AnimatorSet animatorSet = this.LJIILJJIL;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.LJIILJJIL = null;
        this.LJIILLIIL = false;
        InterfaceC954680aqF interfaceC954680aqF = this.LJIIZILJ;
        if (interfaceC954680aqF != null) {
            interfaceC954680aqF.LJFF();
        }
    }

    public final boolean LJIIL() {
        PluginProperty<C954670aqE> pluginProperty;
        C954670aqE c954670aqELIZ;
        if (!LJIILLIIL() || (c954670aqELIZ = (pluginProperty = LJIJI).LIZ()) == null) {
            return false;
        }
        long jLIZ = c954670aqELIZ.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jLIZ < jCurrentTimeMillis - ((TimeZone.getDefault().getRawOffset() + jCurrentTimeMillis) % 86400000)) {
            ALogger.i("GiftExhibition", "new day, reset playedTimes 0");
            c954670aqELIZ.LIZLLL(0);
        }
        if (c954670aqELIZ.LIZIZ() < LJIILJJIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("don't reach limited times, current playedTimes is ");
            sb.append(c954670aqELIZ.LIZIZ());
            sb.append(", limited times is ");
            sb.append(LJIILJJIL());
            ALogger.i("GiftExhibition", StringBuilderCache.release(sb));
            c954670aqELIZ.LIZLLL(c954670aqELIZ.LIZIZ() + 1);
            c954670aqELIZ.LIZJ(System.currentTimeMillis());
            C289910BHu.LJ(pluginProperty, c954670aqELIZ);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reach limited times, current playedTimes is ");
        sb2.append(c954670aqELIZ.LIZIZ());
        sb2.append(", limited times is ");
        sb2.append(LJIILJJIL());
        ALogger.i("GiftExhibition", StringBuilderCache.release(sb2));
        return false;
    }

    public final boolean LJIILLIIL() {
        String strLJJJJZ;
        C175I multiAnchorService;
        InterfaceC954730aqK iMediaLinkOutService;
        InterfaceC954770aqO iBroadcastService;
        C1458150nwI linkUserInfoCenter;
        if (ProfileContextKt.LJIIJJI(this.LIZIZ)) {
            ALogger.i("GiftExhibition", "target is anchor");
            return true;
        }
        if (C0BZY.LIZJ().getLinkPlayerState().getData() != 0) {
            ALogger.i("GiftExhibition", "target is talk guest");
            return true;
        }
        ILinkService iLinkService = (ILinkService) C1486650ogG.LIZJ(ILinkService.class);
        InterfaceC1460850o0e revenueLinkDataHolder = iLinkService.getRevenueLinkDataHolder();
        InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        String str = interfaceC954850aqW.Qi().LIZIZ;
        if (revenueLinkDataHolder != null) {
            strLJJJJZ = revenueLinkDataHolder.LJJJJZ();
        } else {
            strLJJJJZ = null;
        }
        if (Intrinsics.areEqual(strLJJJJZ, str) || (((multiAnchorService = iLinkService.getMultiAnchorService()) != null && multiAnchorService.LIZ(str)) || (((iMediaLinkOutService = C0BZY.LIZJ().getIMediaLinkOutService()) != null && iMediaLinkOutService.isUserInMediaLink(str)) || ((iBroadcastService = C0BZY.LIZJ().getIBroadcastService()) != null && iBroadcastService.isUserInAnchorLink(str))))) {
            ALogger.i("GiftExhibition", "target is link anchor");
            return true;
        }
        InterfaceC956550atG iInteractService = C0BZY.LIZJ().getIInteractService();
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            str.toString();
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJIIIZ = linkUserInfoCenter.LJIIIZ(str);
            if (iLinkPlayerInfoBridgeLJIIIZ != null && iLinkPlayerInfoBridgeLJIIIZ.getLinkStatus() == 2) {
                ALogger.i("GiftExhibition", "target is link audience");
                return true;
            }
        }
        return false;
    }

    public ProfileGiftExhibitionComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJIIZILJ = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGiftWallPreRequestManager();
    }

    public static boolean LJIILIIL(int i) {
        if (i == 0) {
            return false;
        }
        PluginProperty<Set<Integer>> pluginProperty = LJIJJ;
        Set<Integer> setLIZ = pluginProperty.LIZ();
        if (setLIZ != null && setLIZ.contains(Integer.valueOf(i))) {
            return false;
        }
        Set<Integer> setLIZ2 = pluginProperty.LIZ();
        if (setLIZ2 != null) {
            setLIZ2.add(Integer.valueOf(i));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00da  */
    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.InterfaceC954800aqR r6) {
        /*
            r5 = this;
            boolean r0 = com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil.LIZ()
            r4 = 2131574866(0x7f0d4052, float:1.8775512E38)
            r3 = 2131379170(0x7f0a43e2, float:1.8378593E38)
            r2 = 1
            r1 = 0
            if (r0 == 0) goto Lbd
            X.0aqW r0 = r5.LIZIZ
            com.bytedance.android.live.base.model.user.NewProfileUser r0 = r0.I()
            boolean r0 = r0.useStandardHonorWallV3()
            if (r0 == 0) goto Laf
            if (r6 == 0) goto Lda
            com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo r0 = com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo.TTLIVE_PROFILE_GIFT_EXHIBITION_NEW
            android.view.View r0 = r6.LIZJ(r0, r2)
            if (r0 == 0) goto Lda
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r3)
        L28:
            r5.LIZJ = r2
            if (r2 == 0) goto Lad
            r0 = 2131379171(0x7f0a43e3, float:1.8378595E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L35:
            r5.LIZLLL = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto Lab
            r0 = 2131379169(0x7f0a43e1, float:1.8378591E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L44:
            r5.LJ = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto La9
            r0 = 2131379172(0x7f0a43e4, float:1.8378597E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L53:
            r5.LJFF = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto La7
            r0 = 2131379162(0x7f0a43da, float:1.8378577E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
        L62:
            r5.LJI = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto La5
            r0 = 2131379166(0x7f0a43de, float:1.8378585E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
        L71:
            r5.LJII = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto La3
            r0 = 2131379164(0x7f0a43dc, float:1.837858E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
        L80:
            r5.LJIIIIZZ = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto La1
            r0 = 2131379167(0x7f0a43df, float:1.8378587E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
        L8f:
            r5.LJIIIZ = r0
            android.view.View r2 = r5.LIZJ
            if (r2 == 0) goto L9e
            r0 = 2131379168(0x7f0a43e0, float:1.837859E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
        L9e:
            r5.LJIIJ = r1
            return
        La1:
            r0 = r1
            goto L8f
        La3:
            r0 = r1
            goto L80
        La5:
            r0 = r1
            goto L71
        La7:
            r0 = r1
            goto L62
        La9:
            r0 = r1
            goto L53
        Lab:
            r0 = r1
            goto L44
        Lad:
            r0 = r1
            goto L35
        Laf:
            if (r6 == 0) goto Lda
            android.view.View r0 = r6.LIZIZ(r4, r2)
            if (r0 == 0) goto Lda
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r3)
            goto L28
        Lbd:
            X.0aqW r0 = r5.LIZIZ
            com.bytedance.android.live.base.model.user.NewProfileUser r0 = r0.I()
            boolean r0 = r0.useStandardHonorWallV3()
            if (r0 == 0) goto Lcc
            r4 = 2131574868(0x7f0d4054, float:1.8775516E38)
        Lcc:
            if (r6 == 0) goto Lda
            android.view.View r0 = r6.LIZIZ(r4, r2)
            if (r0 == 0) goto Lda
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r3)
            goto L28
        Lda:
            r2 = r1
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGiftExhibitionComponent.LJ(X.0aqR):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (LJIILJJIL() > 0) goto L18;
     */
    @Override // X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGiftExhibitionComponent.LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        ImageView imageView;
        ProfileGiftExhibitionBanner giftExhibitionBannerData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileGiftExhibitionComponent update");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (ProfileContextKt.LJ(this.LIZIZ) && C954090apI.LIZ.getValue().LIZLLL()) {
            ALogger.i("NewUserProfile_ProfilePre", "ProfileGiftExhibitionComponent update version change");
            this.LIZJ = null;
            this.LIZLLL = null;
            this.LJ = null;
            this.LJFF = null;
            this.LJI = null;
            this.LJII = null;
            this.LJIIIIZZ = null;
            this.LJIIIZ = null;
            this.LJIIJ = null;
            InterfaceC954800aqR interfaceC954800aqR = this.LIZ;
            if (interfaceC954800aqR != null) {
                interfaceC954800aqR.removeAllViews();
            }
            Disposable disposable = this.LJIIJJI;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJIIJJI = null;
            Disposable disposable2 = this.LJIIL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LJIIL = null;
            Disposable disposable3 = this.LJIILIIL;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            this.LJIILIIL = null;
            AnimatorSet animatorSet = this.LJIILJJIL;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.LJIILJJIL = null;
            this.LJIILL = false;
            this.LJIILLIIL = false;
            LJ(this.LIZ);
            LIZLLL(newUser);
            return;
        }
        ALogger.i("NewUserProfile_ProfilePre", "ProfileGiftExhibitionComponent update normal");
        HSImageView hSImageView = this.LJI;
        if (hSImageView != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView, -2);
        }
        HSImageView hSImageView2 = this.LJI;
        if (hSImageView2 != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView2, -2);
        }
        HSImageView hSImageView3 = this.LJI;
        if (hSImageView3 != null) {
            C953670aoc.LIZIZ(hSImageView3);
        }
        HSImageView hSImageView4 = this.LJII;
        if (hSImageView4 != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView4, -2);
        }
        HSImageView hSImageView5 = this.LJII;
        if (hSImageView5 != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView5, -2);
        }
        HSImageView hSImageView6 = this.LJII;
        if (hSImageView6 != null) {
            C953670aoc.LIZIZ(hSImageView6);
        }
        HSImageView hSImageView7 = this.LJIIIIZZ;
        if (hSImageView7 != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView7, -2);
        }
        HSImageView hSImageView8 = this.LJIIIIZZ;
        if (hSImageView8 != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView8, -2);
        }
        HSImageView hSImageView9 = this.LJIIIIZZ;
        if (hSImageView9 != null) {
            C953670aoc.LIZIZ(hSImageView9);
        }
        LinearLayout linearLayout = this.LJIIIZ;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        View view = this.LIZJ;
        if (view != null) {
            if (this.LIZIZ.I().useStandardHonorWallV3()) {
                i = R.drawable.__res_0x7f08620c;
            } else {
                i = R.drawable.__res_0x7f08620a;
            }
            view.setBackgroundResource(i);
        }
        InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        if (interfaceC954850aqW.I().useStandardHonorWallV3()) {
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f9e));
            }
            View[] viewArr = new View[4];
            viewArr[0] = this.LJ;
            viewArr[1] = this.LJFF;
            View view2 = this.LIZJ;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jzx);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            viewArr[2] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view3 = this.LIZJ;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.r4__res_0x7f0a7788);
            }
            viewArr[3] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            C953670aoc.LJI(C1621630sBy.LJ(R.color.__res_0x7f061f9d), CollectionsKt__CollectionsKt.listOf((Object[]) viewArr));
        } else {
            TextView textView2 = this.LIZLLL;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d68));
            }
            View[] viewArr2 = new View[3];
            viewArr2[0] = this.LJ;
            viewArr2[1] = this.LJFF;
            View view4 = this.LIZJ;
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.jzx);
            }
            viewArr2[2] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            C953670aoc.LJI(C1621630sBy.LJ(R.color.__res_0x7f061d6c), CollectionsKt__CollectionsKt.listOf((Object[]) viewArr2));
            View view5 = this.LIZJ;
            if (view5 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.jzv)) != null) {
                imageView.clearColorFilter();
            }
        }
        LJIIJJI(newUser);
        if (this.LJIILLIIL || (giftExhibitionBannerData = newUser.getGiftExhibitionBannerData()) == null) {
            return;
        }
        LJIILL(giftExhibitionBannerData, Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f5 A[EDGE_INSN: B:115:0x01f5->B:110:0x01f5 BREAK  A[LOOP:0: B:104:0x01d9->B:117:?]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018d  */
    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.live.base.model.user.NewProfileUser r15) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGiftExhibitionComponent.LJFF(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }

    public final void LJIIJJI(final NewProfileUser newProfileUser) {
        Drawable background;
        GradientDrawable gradientDrawable;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final ProfileGiftExhibitionBanner giftExhibitionBannerData = newProfileUser.getGiftExhibitionBannerData();
        if (giftExhibitionBannerData == null) {
            return;
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setText(giftExhibitionBannerData.text);
        }
        InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
        Intrinsics.checkNotNullParameter(interfaceC954850aqW, "<this>");
        if (!interfaceC954850aqW.I().useStandardHonorWallV3()) {
            C953670aoc.LIZ(this.LJ);
            C953670aoc.LIZ(this.LJFF);
        }
        TextView textView2 = this.LJ;
        if (textView2 != null) {
            textView2.setText(String.valueOf(giftExhibitionBannerData.lightedCount));
        }
        TextView textView3 = this.LJFF;
        if (textView3 != null) {
            textView3.setText(String.valueOf(giftExhibitionBannerData.totalCount));
        }
        IImageModel iImageModel = giftExhibitionBannerData.achievedIcon;
        if (iImageModel != null) {
            HSImageView hSImageView = this.LJI;
            if (hSImageView != null) {
                LayoutParamExtensionsKt.LJIILL(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getWidth()));
            }
            HSImageView hSImageView2 = this.LJI;
            if (hSImageView2 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageView2, UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getHeight()));
            }
            ImageLoader.LJFF(this.LJI, iImageModel);
        }
        ProfileGiftExhibitionBannerUIConfig profileGiftExhibitionBannerUIConfig = giftExhibitionBannerData.uiConfig;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (profileGiftExhibitionBannerUIConfig != null) {
            try {
                View view = this.LIZJ;
                if (view != null) {
                    background = view.getBackground();
                } else {
                    background = null;
                }
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.mutate();
                    List<String> list = profileGiftExhibitionBannerUIConfig.gradientColor;
                    if (list != null) {
                        gradientDrawable.setGradientType(0);
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.BL_TR);
                        int size = list.size();
                        if (size != 2) {
                            if (size == 3) {
                                if (Build.VERSION.SDK_INT >= 29) {
                                    gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(2))}, new float[]{0.0f, 0.7f, 1.0f});
                                } else {
                                    gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(2))});
                                }
                            }
                        } else {
                            gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1))});
                        }
                    }
                    String str = profileGiftExhibitionBannerUIConfig.borderColor;
                    if (str != null && str.length() != 0) {
                        gradientDrawable.setStroke((int) UtilityKotlinExtentionsKt.LJIIIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(profileGiftExhibitionBannerUIConfig.borderColor));
                    }
                    IImageModel iImageModel2 = profileGiftExhibitionBannerUIConfig.backgroundIcon;
                    if (iImageModel2 != null) {
                        HSImageView hSImageView3 = this.LJIIIIZZ;
                        if (hSImageView3 != null) {
                            LayoutParamExtensionsKt.LJIILL(hSImageView3, UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getWidth()));
                        }
                        HSImageView hSImageView4 = this.LJIIIIZZ;
                        if (hSImageView4 != null) {
                            LayoutParamExtensionsKt.LJIIJ(hSImageView4, UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getHeight()));
                        }
                        ImageLoader.LJI(this.LJIIIIZZ, iImageModel2, UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getHeight()));
                    }
                    View view2 = this.LIZJ;
                    if (view2 != null) {
                        view2.setBackground(gradientDrawable);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.pro224", "renba", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProfileGiftExhibitionComponent renderBackground error: ");
                sb.append(e.getMessage());
                ALogger.e("GiftExhibition", StringBuilderCache.release(sb));
            }
        }
        ProfileGiftExhibitionBannerUIConfig profileGiftExhibitionBannerUIConfig2 = giftExhibitionBannerData.uiConfig;
        if (profileGiftExhibitionBannerUIConfig2 != null) {
            InterfaceC954850aqW interfaceC954850aqW2 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(interfaceC954850aqW2, "<this>");
            if (interfaceC954850aqW2.I().useStandardHonorWallV3()) {
                String str2 = profileGiftExhibitionBannerUIConfig2.titleColorV3;
                String str3 = profileGiftExhibitionBannerUIConfig2.textColorV3;
                C953670aoc.LJ(this.LIZLLL, str2);
                View[] viewArr = new View[4];
                viewArr[0] = this.LJ;
                viewArr[1] = this.LJFF;
                View view3 = this.LIZJ;
                if (view3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jzx);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                viewArr[2] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View view4 = this.LIZJ;
                if (view4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.r4__res_0x7f0a7788);
                }
                viewArr[3] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                C953670aoc.LJII(str3, CollectionsKt__CollectionsKt.listOf((Object[]) viewArr));
            } else {
                String str4 = profileGiftExhibitionBannerUIConfig2.textColor;
                View[] viewArr2 = new View[5];
                viewArr2[0] = this.LIZLLL;
                viewArr2[1] = this.LJ;
                viewArr2[2] = this.LJFF;
                View view5 = this.LIZJ;
                if (view5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.jzx);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                viewArr2[3] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view6 = this.LIZJ;
                if (view6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.jzv);
                }
                viewArr2[4] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                C953670aoc.LJII(str4, CollectionsKt__CollectionsKt.listOf((Object[]) viewArr2));
            }
        }
        InterfaceC954680aqF interfaceC954680aqF = this.LJIIZILJ;
        if (interfaceC954680aqF != null) {
            String idStr = newProfileUser.baseProfileInfo.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            interfaceC954680aqF.LIZLLL(idStr);
        }
        View view7 = this.LIZJ;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new AbstractViewOnClickListenerC955610ark() { // from class: X.0aqB
                /* JADX WARN: Removed duplicated region for block: B:110:0x01ca  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x01ee A[EDGE_INSN: B:144:0x01ee->B:117:0x01ee BREAK  A[LOOP:1: B:111:0x01ce->B:146:?]] */
                /* JADX WARN: Removed duplicated region for block: B:128:0x0217  */
                /* JADX WARN: Removed duplicated region for block: B:135:0x0237 A[EDGE_INSN: B:141:0x0237->B:135:0x0237 BREAK  A[LOOP:0: B:129:0x021b->B:143:?]] */
                @Override // X.AbstractViewOnClickListenerC955610ark
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r18) {
                    /*
                        Method dump skipped, instructions count: 583
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C954640aqB.LIZ(android.view.View):void");
                }
            });
        }
    }

    public final void LJIIZILJ(ProfileGiftExhibitionBanner profileGiftExhibitionBanner, Boolean bool) {
        boolean zLJIILIIL;
        IImageModel iImageModel;
        if (profileGiftExhibitionBanner.achievedIcon != null) {
            if (bool != null) {
                zLJIILIIL = bool.booleanValue();
            } else {
                zLJIILIIL = LJIILIIL(profileGiftExhibitionBanner.gradeLevel);
            }
            if (zLJIILIIL && (iImageModel = profileGiftExhibitionBanner.levelUpAnimation) != null) {
                HSImageView hSImageView = this.LJII;
                if (hSImageView != null) {
                    LayoutParamExtensionsKt.LJIILL(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(45));
                }
                HSImageView hSImageView2 = this.LJII;
                if (hSImageView2 != null) {
                    LayoutParamExtensionsKt.LJIIJ(hSImageView2, UtilityKotlinExtentionsKt.LJIIJ(14));
                }
                ImageLoader.LJIILLIIL(this.LJII, iImageModel, null, true);
            }
        }
    }

    public final void LJIILL(ProfileGiftExhibitionBanner profileGiftExhibitionBanner, Boolean bool) {
        boolean zLJIIL;
        Context context;
        Context context2;
        HSImageView hSImageView;
        Context context3;
        List<IImageModel> list = profileGiftExhibitionBanner.achievedGifts;
        if (list != null && !list.isEmpty()) {
            if (bool != null) {
                zLJIIL = bool.booleanValue();
            } else {
                zLJIIL = LJIIL();
            }
            if (zLJIIL) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                IImageModel iImageModel = profileGiftExhibitionBanner.lightSweepAnimation;
                ALambdaS598S0200000_22 aLambdaS598S0200000_22 = new ALambdaS598S0200000_22(arrayList, (List<View>) arrayList2, (List<HSImageView>) 5);
                if (list != null) {
                    for (IImageModel iImageModel2 : list) {
                        if (iImageModel2 != null) {
                            View view = this.LIZJ;
                            if (view != null) {
                                context2 = view.getContext();
                            } else {
                                context2 = null;
                            }
                            HSImageView hSImageView2 = new HSImageView(context2);
                            LinearLayout linearLayout = this.LJIIIZ;
                            if (linearLayout != null) {
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getHeight()));
                                layoutParams.rightMargin = LJIJ;
                                linearLayout.addView(hSImageView2, layoutParams);
                            }
                            ImageLoader.LJFF(hSImageView2, iImageModel2);
                            if (iImageModel != null) {
                                View view2 = this.LIZJ;
                                if (view2 != null) {
                                    context3 = view2.getContext();
                                } else {
                                    context3 = null;
                                }
                                hSImageView = new HSImageView(context3);
                                LinearLayout linearLayout2 = this.LJIIJ;
                                if (linearLayout2 != null) {
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getHeight()));
                                    layoutParams2.rightMargin = LJIJ;
                                    linearLayout2.addView(hSImageView, layoutParams2);
                                }
                            } else {
                                hSImageView = null;
                            }
                            aLambdaS598S0200000_22.invoke(hSImageView2, hSImageView);
                        }
                    }
                }
                Disposable disposable = this.LJIIJJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LJIIJJI = ProfileContextKt.LJII(this.LIZIZ, EnterExitStateType.ENTER_END, new ALambdaS100S0400000_22(this, (ProfileGiftExhibitionComponent) arrayList, (List<View>) arrayList2, (List<HSImageView>) profileGiftExhibitionBanner, (ProfileGiftExhibitionBanner) 4));
                return;
            }
            if (list != null) {
                for (IImageModel iImageModel3 : list) {
                    if (iImageModel3 != null) {
                        View view3 = this.LIZJ;
                        if (view3 != null) {
                            context = view3.getContext();
                        } else {
                            context = null;
                        }
                        HSImageView hSImageView3 = new HSImageView(context);
                        LinearLayout linearLayout3 = this.LJIIIZ;
                        if (linearLayout3 != null) {
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(iImageModel3.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(iImageModel3.getHeight()));
                            layoutParams3.rightMargin = LJIJ;
                            linearLayout3.addView(hSImageView3, layoutParams3);
                        }
                        ImageLoader.LJFF(hSImageView3, iImageModel3);
                    }
                }
            }
        }
    }
}
