package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner;
import com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUIConfig;
import com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUniverseInfo;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954620aq9 extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public LinearLayout LJ;
    public LinearLayout LJFF;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.GroupAnchorGiftExhibition.INSTANCE;
    }

    public C954620aq9(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        LIZLLL(newUser);
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        if (((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d4053, true) != null) {
            this.LIZJ = LJIIJ(R.id.j9r);
            this.LIZLLL = (TextView) LJIIJ(R.id.j9t);
            this.LJ = (LinearLayout) LJIIJ(R.id.j9s);
            this.LJFF = (LinearLayout) LJIIJ(R.id.j9q);
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(final NewProfileUser user) {
        ProfileText subTitle;
        ProfileText content;
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(user, "user");
        final ProfileGiftExhibitionBanner giftExhibitionBannerData = user.getGiftExhibitionBannerData();
        if (giftExhibitionBannerData == null) {
            return;
        }
        LinearLayout linearLayout = this.LJ;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.LJFF;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d8a));
        }
        View view = this.LIZJ;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f08620b);
        }
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            textView2.setText(giftExhibitionBannerData.text);
        }
        LinearLayout linearLayout3 = this.LJ;
        ProfileGiftExhibitionBannerUniverseInfo profileGiftExhibitionBannerUniverseInfo = giftExhibitionBannerData.universeInfo;
        Drawable background = null;
        if (profileGiftExhibitionBannerUniverseInfo != null) {
            subTitle = profileGiftExhibitionBannerUniverseInfo.getSubTitle();
        } else {
            subTitle = null;
        }
        C957320auV.LIZ(linearLayout3, subTitle, null, null);
        LinearLayout linearLayout4 = this.LJFF;
        ProfileGiftExhibitionBannerUniverseInfo profileGiftExhibitionBannerUniverseInfo2 = giftExhibitionBannerData.universeInfo;
        if (profileGiftExhibitionBannerUniverseInfo2 != null) {
            content = profileGiftExhibitionBannerUniverseInfo2.getContent();
        } else {
            content = null;
        }
        C957320auV.LIZ(linearLayout4, content, null, null);
        ProfileGiftExhibitionBannerUIConfig profileGiftExhibitionBannerUIConfig = giftExhibitionBannerData.uiConfig;
        if (profileGiftExhibitionBannerUIConfig != null) {
            try {
                View view2 = this.LIZJ;
                if (view2 != null) {
                    background = view2.getBackground();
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
                    View view3 = this.LIZJ;
                    if (view3 != null) {
                        view3.setBackground(gradientDrawable);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.ProfileGroupAnchorGiftExhibitionComponent", "renba", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProfileGiftExhibitionComponent renderBackground error: ");
                sb.append(e.getMessage());
                ALogger.e("ProfileGroupAnchorGiftExhibitionComponent", StringBuilderCache.release(sb));
            }
        }
        ProfileGiftExhibitionBannerUIConfig profileGiftExhibitionBannerUIConfig2 = giftExhibitionBannerData.uiConfig;
        if (profileGiftExhibitionBannerUIConfig2 != null) {
            C953670aoc.LJ(this.LIZLLL, profileGiftExhibitionBannerUIConfig2.titleColorV3);
        }
        View view4 = this.LIZJ;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new AbstractViewOnClickListenerC955610ark() { // from class: X.0aqA
                /* JADX WARN: Removed duplicated region for block: B:102:0x01b3  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x01d7 A[EDGE_INSN: B:135:0x01d7->B:109:0x01d7 BREAK  A[LOOP:1: B:103:0x01b7->B:137:?]] */
                /* JADX WARN: Removed duplicated region for block: B:120:0x0200  */
                /* JADX WARN: Removed duplicated region for block: B:127:0x0220 A[EDGE_INSN: B:132:0x0220->B:127:0x0220 BREAK  A[LOOP:0: B:121:0x0204->B:134:?]] */
                @Override // X.AbstractViewOnClickListenerC955610ark
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r18) {
                    /*
                        Method dump skipped, instructions count: 557
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C954630aqA.LIZ(android.view.View):void");
                }
            });
        }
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
        throw new UnsupportedOperationException("Method not decompiled: X.C954620aq9.LJFF(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }
}
