package X;

import X.C471180ISz;
import X.C807040VeV;
import X.InterfaceC792940Uwr;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryHotZoneExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryNoZoomExp;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.experiment.CollectExposeUISizeSetting;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.MusicUiSizeManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS138S0400000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0VeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807040VeV {
    public static final C807040VeV LIZ = new C807040VeV();
    public static final Map<FeedRightMenu, InterfaceC792940Uwr> LIZIZ;
    public static final List<FeedRightMenu> LIZJ;

    public static float LIZJ() {
        int iLIZIZ = C471180ISz.LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                return 61.0f;
            }
            return 69.0f;
        }
        return 68.0f;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ = linkedHashMap;
        FeedRightMenu feedRightMenu = FeedRightMenu.AVATAR;
        FeedRightMenu feedRightMenu2 = FeedRightMenu.DIGG;
        FeedRightMenu feedRightMenu3 = FeedRightMenu.COLLECT;
        FeedRightMenu feedRightMenu4 = FeedRightMenu.COMMENT;
        FeedRightMenu feedRightMenu5 = FeedRightMenu.REPLY;
        FeedRightMenu feedRightMenu6 = FeedRightMenu.SHARE;
        FeedRightMenu feedRightMenu7 = FeedRightMenu.MUSIC;
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new FeedRightMenu[]{feedRightMenu, feedRightMenu2, feedRightMenu3, feedRightMenu4, feedRightMenu5, feedRightMenu6, feedRightMenu7, FeedRightMenu.MUTE, FeedRightMenu.LISTEN_AWEME});
        linkedHashMap.put(feedRightMenu, new C0V29() { // from class: X.0Veb
            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(C807260Ver.LIZ(root));
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(C807260Ver.LIZ(root));
            }

            public static void LJI(View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3z0_res_0x7f0ac275)) != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(view, 2117));
                }
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(view, R.id.id__res_0x7f0a3a35, Float.valueOf(C807040VeV.LIZJ()), null);
                if (view != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        layoutParams2.topMargin = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(25.0f))).intValue();
                        layoutParams2.leftMargin = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(7.0f))).intValue();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dwm);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411);
                        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                        layoutParams4.leftMargin = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                        layoutParams4.topMargin = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(17.0f))).intValue();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3z6_res_0x7f0ac27b);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        ALambdaS886S0100000_2 aLambdaS886S0100000_23 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 411);
                        ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        ((RelativeLayout.LayoutParams) layoutParams5).topMargin = ((Number) aLambdaS886S0100000_23.invoke(Float.valueOf(31.0f))).intValue();
                    }
                    if (view != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3zx_res_0x7f0ac272);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                            ALambdaS886S0100000_2 aLambdaS886S0100000_24 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 411);
                            ViewGroup.LayoutParams layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                            layoutParams7.topMargin = ((Number) aLambdaS886S0100000_24.invoke(Float.valueOf(27.0f))).intValue();
                            layoutParams7.leftMargin = ((Number) aLambdaS886S0100000_24.invoke(Float.valueOf(7.0f))).intValue();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbw);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                            ALambdaS886S0100000_2 aLambdaS886S0100000_25 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 411);
                            ViewGroup.LayoutParams layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) layoutParams8;
                            layoutParams9.width = ((Number) aLambdaS886S0100000_25.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                            layoutParams9.height = ((Number) aLambdaS886S0100000_25.invoke(Float.valueOf(27.0f))).intValue();
                            layoutParams9.topMargin = ((Number) aLambdaS886S0100000_25.invoke(Float.valueOf(64.0f))).intValue();
                        }
                        if (view != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bdo);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_26 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 411);
                                ViewGroup.LayoutParams layoutParams10 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) layoutParams10;
                                layoutParams11.topMargin = ((Number) aLambdaS886S0100000_26.invoke(Float.valueOf(8.0f))).intValue();
                                layoutParams11.leftMargin = ((Number) aLambdaS886S0100000_26.invoke(Float.valueOf(2.0f))).intValue();
                            }
                            if (view != null) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfq);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_27 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 411);
                                    ViewGroup.LayoutParams layoutParams12 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams12, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams13 = (RelativeLayout.LayoutParams) layoutParams12;
                                    layoutParams13.topMargin = ((Number) aLambdaS886S0100000_27.invoke(Float.valueOf(6.0f))).intValue();
                                    layoutParams13.leftMargin = ((Number) aLambdaS886S0100000_27.invoke(Float.valueOf(-1.0f))).intValue();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfn);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_28 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, 411);
                                    ViewGroup.LayoutParams layoutParams14 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams14, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams15 = (RelativeLayout.LayoutParams) layoutParams14;
                                    layoutParams15.width = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(65.0f))).intValue();
                                    layoutParams15.height = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(77.0f))).intValue();
                                    layoutParams15.topMargin = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(4.3f))).intValue();
                                    layoutParams15.leftMargin = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(-3.3f))).intValue();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mlt);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_29 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, 411);
                                    ViewGroup.LayoutParams layoutParams16 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams16, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams17 = (RelativeLayout.LayoutParams) layoutParams16;
                                    layoutParams17.topMargin = -((Number) aLambdaS886S0100000_29.invoke(Float.valueOf(15.0f))).intValue();
                                    layoutParams17.leftMargin = ((Number) aLambdaS886S0100000_29.invoke(Float.valueOf(-1.0f))).intValue();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mlp);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_210 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, 411);
                                    ViewGroup.LayoutParams layoutParams18 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams18, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams19 = (RelativeLayout.LayoutParams) layoutParams18;
                                    layoutParams19.topMargin = -((Number) aLambdaS886S0100000_210.invoke(Float.valueOf(16.0f))).intValue();
                                    layoutParams19.leftMargin = ((Number) aLambdaS886S0100000_210.invoke(Float.valueOf(-1.0f))).intValue();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mzs);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_211 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, 411);
                                    ViewGroup.LayoutParams layoutParams20 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams20, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams21 = (RelativeLayout.LayoutParams) layoutParams20;
                                    layoutParams21.topMargin = ((Number) aLambdaS886S0100000_211.invoke(Float.valueOf(18.0f))).intValue();
                                    layoutParams21.rightMargin = ((Number) aLambdaS886S0100000_211.invoke(Float.valueOf(8.0f))).intValue();
                                }
                            }
                        }
                    }
                }
            }

            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                View viewLIZ = C807260Ver.LIZ(root);
                Float fValueOf = Float.valueOf(6.0f);
                Float fValueOf2 = Float.valueOf(48.0f);
                if (viewLIZ != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.user_avatar);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        int iIntValue = ((Number) aLambdaS886S0100000_2.invoke(fValueOf2)).intValue();
                        layoutParams2.width = iIntValue;
                        layoutParams2.height = iIntValue;
                        layoutParams2.leftMargin = ((Number) aLambdaS886S0100000_2.invoke(fValueOf)).intValue();
                        layoutParams2.topMargin = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(25.0f))).intValue();
                    }
                    if (viewLIZ != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.dwm);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                            int iIntValue2 = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(58.0f))).intValue();
                            int iIntValue3 = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(62.0f))).intValue();
                            layoutParams4.width = iIntValue2;
                            layoutParams4.height = iIntValue3;
                            layoutParams4.topMargin = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(13.0f))).intValue();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._3z6_res_0x7f0ac27b);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            ALambdaS886S0100000_2 aLambdaS886S0100000_23 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411);
                            ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                            int iIntValue4 = ((Number) aLambdaS886S0100000_23.invoke(Float.valueOf(42.0f))).intValue();
                            layoutParams6.width = iIntValue4;
                            layoutParams6.height = iIntValue4;
                            layoutParams6.topMargin = ((Number) aLambdaS886S0100000_23.invoke(Float.valueOf(28.0f))).intValue();
                        }
                        if (viewLIZ != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._3zx_res_0x7f0ac272);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_24 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 411);
                                ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                                int iIntValue5 = ((Number) aLambdaS886S0100000_24.invoke(Float.valueOf(50.0f))).intValue();
                                layoutParams8.width = iIntValue5;
                                layoutParams8.height = iIntValue5;
                                layoutParams8.topMargin = ((Number) aLambdaS886S0100000_24.invoke(Float.valueOf(24.0f))).intValue();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.jbw);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_25 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 411);
                                ViewGroup.LayoutParams layoutParams9 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                ((RelativeLayout.LayoutParams) layoutParams9).height = ((Number) aLambdaS886S0100000_25.invoke(Float.valueOf(29.0f))).intValue();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.bdo);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_26 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 411);
                                ViewGroup.LayoutParams layoutParams10 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) layoutParams10;
                                layoutParams11.width = ((Number) aLambdaS886S0100000_26.invoke(Float.valueOf(45.0f))).intValue();
                                layoutParams11.height = ((Number) aLambdaS886S0100000_26.invoke(Float.valueOf(41.0f))).intValue();
                                layoutParams11.topMargin = ((Number) aLambdaS886S0100000_26.invoke(Float.valueOf(8.0f))).intValue();
                                layoutParams11.leftMargin = ((Number) aLambdaS886S0100000_26.invoke(Float.valueOf(2.0f))).intValue();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.bfq);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_27 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 411);
                                ViewGroup.LayoutParams layoutParams12 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams12, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                RelativeLayout.LayoutParams layoutParams13 = (RelativeLayout.LayoutParams) layoutParams12;
                                layoutParams13.width = ((Number) aLambdaS886S0100000_27.invoke(fValueOf2)).intValue();
                                layoutParams13.height = ((Number) aLambdaS886S0100000_27.invoke(fValueOf2)).intValue();
                                layoutParams13.topMargin = ((Number) aLambdaS886S0100000_27.invoke(fValueOf)).intValue();
                                layoutParams13.leftMargin = ((Number) aLambdaS886S0100000_27.invoke(Float.valueOf(1.0f))).intValue();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.bfn);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_28 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 411);
                                ViewGroup.LayoutParams layoutParams14 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams14, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                RelativeLayout.LayoutParams layoutParams15 = (RelativeLayout.LayoutParams) layoutParams14;
                                layoutParams15.width = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(58.0f))).intValue();
                                layoutParams15.height = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(73.0f))).intValue();
                                layoutParams15.topMargin = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(4.7f))).intValue();
                                layoutParams15.leftMargin = ((Number) aLambdaS886S0100000_28.invoke(Float.valueOf(-3.5f))).intValue();
                            }
                            if (viewLIZ != null) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.mlt);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_29 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, 411);
                                    ViewGroup.LayoutParams layoutParams16 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams16, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams17 = (RelativeLayout.LayoutParams) layoutParams16;
                                    layoutParams17.width = ((Number) aLambdaS886S0100000_29.invoke(Float.valueOf(50.0f))).intValue();
                                    layoutParams17.height = ((Number) aLambdaS886S0100000_29.invoke(Float.valueOf(36.0f))).intValue();
                                    layoutParams17.topMargin = -((Number) aLambdaS886S0100000_29.invoke(Float.valueOf(15.0f))).intValue();
                                    layoutParams17.leftMargin = ((Number) aLambdaS886S0100000_29.invoke(Float.valueOf(0.0f))).intValue();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.mlp);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_210 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, 411);
                                    ViewGroup.LayoutParams layoutParams18 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams18, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    RelativeLayout.LayoutParams layoutParams19 = (RelativeLayout.LayoutParams) layoutParams18;
                                    layoutParams19.width = ((Number) aLambdaS886S0100000_210.invoke(Float.valueOf(50.0f))).intValue();
                                    layoutParams19.height = ((Number) aLambdaS886S0100000_210.invoke(Float.valueOf(40.0f))).intValue();
                                    layoutParams19.topMargin = -((Number) aLambdaS886S0100000_210.invoke(Float.valueOf(16.0f))).intValue();
                                    layoutParams19.leftMargin = ((Number) aLambdaS886S0100000_210.invoke(Float.valueOf(0.0f))).intValue();
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.mzs);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                                    ALambdaS886S0100000_2 aLambdaS886S0100000_211 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, 411);
                                    ViewGroup.LayoutParams layoutParams20 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams20, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                                    ((RelativeLayout.LayoutParams) layoutParams20).topMargin = ((Number) aLambdaS886S0100000_211.invoke(Float.valueOf(18.0f))).intValue();
                                }
                            }
                        }
                    }
                }
            }
        });
        linkedHashMap.put(feedRightMenu2, new C0V29() { // from class: X.0VeS
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                int i;
                Intrinsics.checkNotNullParameter(root, "root");
                root.getContext();
                Float fValueOf = Float.valueOf(60.0f);
                C0V3A.LIZ(root, R.id.f55, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.f6f, fValueOf, Float.valueOf(52.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f6g);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue();
                    C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
                    if (c807130VeeLJIJJ != null) {
                        i = c807130VeeLJIJJ.LIZIZ;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(i + 9))).intValue());
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(60.0f);
                C0V3A.LIZ(root, R.id.f55, fValueOf, fValueOf);
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.f6f, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(49.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f6g);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(5.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(7.0f))).intValue());
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.f6f, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(50.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f6g);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(3.0f))).intValue();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue());
                }
            }
        });
        linkedHashMap.put(feedRightMenu3, new C0V29() { // from class: X.0VeQ
            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.d68, Float.valueOf(C807040VeV.LIZJ()), null);
                C0V3A.LIZ(root, R.id.d5x, Float.valueOf(C807040VeV.LIZJ()), null);
            }

            @Override // X.C0V29
            public final void LIZLLL(View root) {
                int i;
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                float fLIZJ = C807040VeV.LIZJ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d68);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    layoutParams.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(fLIZJ))).intValue();
                    ((FrameLayout.LayoutParams) layoutParams).topMargin = ((Number) new ALambdaS888S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 791).invoke(Float.valueOf(-3.0f))).intValue();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d5x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    }
                    C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
                    if (c807130VeeLJIJJ != null) {
                        i = c807130VeeLJIJJ.LIZIZ;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(i + 7))).intValue());
                }
                C0V3A.LIZ(root, R.id.d5n, Float.valueOf(60.0f), Float.valueOf(60.0f));
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                float fLIZJ = C807040VeV.LIZJ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d68);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    layoutParams.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(fLIZJ))).intValue();
                    ((FrameLayout.LayoutParams) layoutParams).topMargin = ((Number) new ALambdaS888S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 791).invoke(Float.valueOf(-3.0f))).intValue();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d5x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                C0V3A.LIZ(root, R.id.d5n, Float.valueOf(60.0f), Float.valueOf(60.0f));
            }
        });
        linkedHashMap.put(feedRightMenu4, new C0V29() { // from class: X.0VeT
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                int i;
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.d_j_res_0x7f0a2055, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.d_r_res_0x7f0a2035, fValueOf, fValueOf);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.comment_container);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(60.0f))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(52.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d_k);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(8.0f))).intValue();
                    C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
                    if (c807130VeeLJIJJ != null) {
                        i = c807130VeeLJIJJ.LIZIZ;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(i + 9))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.eez);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, 0, 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.d_j_res_0x7f0a2055, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.d_r_res_0x7f0a2035, fValueOf, fValueOf);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.comment_container);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(47.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d_k);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.eez);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.comment_container);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(50.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d_k);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.eez);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }
        });
        linkedHashMap.put(feedRightMenu5, new C0V29() { // from class: X.0VeX
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.v2b, fValueOf, fValueOf);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v1q);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(60.0f))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(52.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v1x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(8.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(9.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v2w);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, 0, 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.v2b, fValueOf, fValueOf);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v1q);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(47.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v1x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v2w);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v1q);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(50.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v1x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v2w);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }
        });
        linkedHashMap.put(feedRightMenu6, new C0V29() { // from class: X.0VeR
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                int i;
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.x37, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.x3e, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.x2_, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.share_container, Float.valueOf(60.0f), Float.valueOf(52.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x1__res_0x7f0a9cee);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue();
                    C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
                    if (c807130VeeLJIJJ != null) {
                        i = c807130VeeLJIJJ.LIZIZ;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(i + 9))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x62);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.x37, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.x3e, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.x2_, fValueOf, fValueOf);
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.share_container, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(45.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x1__res_0x7f0a9cee);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(5.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x62);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.share_container, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(50.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x1__res_0x7f0a9cee);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(5.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x62);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
                C0V3A.LIZ(root, R.id.x1__res_0x7f0a9cee, Float.valueOf(C807040VeV.LIZJ()), null);
            }
        });
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 1.0f;
        C805640VcF.LIZ(null, null, new ALambdaS850S0100000_19(floatRef, 454), new ALambdaS850S0100000_19(floatRef, 455));
        linkedHashMap.put(feedRightMenu7, new MusicUiSizeManager(floatRef.element));
        linkedHashMap.put(FeedRightMenu.DISLIKE, new C0V29() { // from class: X.0VeU
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                int i;
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(56.0f);
                C0V3A.LIZ(root, R.id.f8t, fValueOf, fValueOf);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8u);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(60.0f))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(52.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8__res_0x7f0a2c3b);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
                    if (c807130VeeLJIJJ != null) {
                        i = c807130VeeLJIJJ.LIZIZ;
                    } else {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(i + 9))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, 0, 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.f8t, fValueOf, fValueOf);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8u);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(47.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8__res_0x7f0a2c3b);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8u);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(50.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8__res_0x7f0a2c3b);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(4.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.FLOW, new C0V29() { // from class: X.0VeW
            public static void LJI(View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_1_res_0x7f0a3fcd)) != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(40.0f))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(40.0f))).intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
            }

            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                if (FeedCommonAvatarEntranceExp.LIZJ()) {
                    LJI(root);
                } else {
                    C0V3A.LIZ(root, R.id.i_1_res_0x7f0a3fcd, Float.valueOf(44.0f), Float.valueOf(44.0f));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_2_res_0x7f0a3fce);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(60.0f))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(52.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_9_res_0x7f0a3fd5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                if (FeedCommonAvatarEntranceExp.LIZJ()) {
                    LJI(root);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_2_res_0x7f0a3fce);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(50.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_9_res_0x7f0a3fd5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                if (FeedCommonAvatarEntranceExp.LIZJ()) {
                    LJI(root);
                } else {
                    C0V3A.LIZ(root, R.id.i_1_res_0x7f0a3fcd, Float.valueOf(36.0f), Float.valueOf(36.0f));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_2_res_0x7f0a3fce);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    C807040VeV.LIZ.getClass();
                    layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(C807040VeV.LIZJ()))).intValue();
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(47.0f))).intValue();
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_9_res_0x7f0a3fd5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.FLAME, new C0V29() { // from class: X.0VXK
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.i90, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.i9x, Float.valueOf(60.0f), Float.valueOf(52.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i9y);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(9.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_a_res_0x7f0a3f37);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                    C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.i90, fValueOf, fValueOf);
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.i9x, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(45.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i9y);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(5.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_a_res_0x7f0a3f37);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                    C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.i90, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(50.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i9y);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(5.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(7.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.i_a_res_0x7f0a3f37);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                    C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
                }
                C0V3A.LIZ(root, R.id.i9y, Float.valueOf(C807040VeV.LIZJ()), null);
            }
        });
        linkedHashMap.put(FeedRightMenu.GOLD_LIKE, new C0V29() { // from class: X.0VIx
            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
            }

            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.j5v, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.j5u, Float.valueOf(60.0f), Float.valueOf(52.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.j5__res_0x7f0a44dd);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = -((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(9.0f))).intValue());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.j5_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.AUTO_PLAY, new C0V29() { // from class: X.0Vea
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
            }
        });
        linkedHashMap.put(FeedRightMenu.RED_PACK, new C0V29() { // from class: X.0V3C
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C0V3A.LIZ(root, R.id.nov, Float.valueOf(60.0f), null);
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.nov, Float.valueOf(C807040VeV.LIZJ()), null);
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.nov, Float.valueOf(C807040VeV.LIZJ()), null);
            }
        });
        linkedHashMap.put(FeedRightMenu.C2_RECOMMEND, new C0V29() { // from class: X.0VrM
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(root);
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(root);
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(root);
            }

            public final void LJI(View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                LinearLayout.LayoutParams layoutParams;
                int i;
                int iLJII;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyj)) != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                        layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                    } else {
                        layoutParams = null;
                    }
                    int iIntValue = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(8.0f))).intValue();
                    if (layoutParams != null) {
                        layoutParams.topMargin = -iIntValue;
                    }
                    int iLIZJ = 8;
                    if (LargeFontModeService.LIZ().isLargeFontMode() && !((Boolean) C2RecommendEntryNoZoomExp.LIZ.getValue()).booleanValue()) {
                        i = 8;
                    } else {
                        i = 10;
                    }
                    int i2 = 0;
                    if (C2RecommendEntryHotZoneExp.LIZJ().LIZIZ() == 1) {
                        iLIZJ = C2RecommendEntryHotZoneExp.LIZJ().LIZJ();
                        iLJII = C2RecommendEntryHotZoneExp.LIZJ().LJII();
                        int iLJI = C2RecommendEntryHotZoneExp.LIZJ().LJI();
                        if (iLJI < i + 1) {
                            i2 = i - iLJI;
                            i = iLJI;
                        }
                        int iLIZ = C2RecommendEntryHotZoneExp.LIZJ().LIZ();
                        int iLIZ2 = C2RecommendEntryHotZoneExp.LIZ();
                        if (iLIZ2 > 0) {
                            C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(iLIZ2))).intValue());
                        }
                        int iLIZIZ = C2RecommendEntryHotZoneExp.LIZIZ();
                        if (iLIZIZ > 0) {
                            C1214150hak.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(iLIZIZ))).intValue());
                        }
                        if (i2 > 0) {
                            C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(i2))).intValue());
                        }
                        i2 = iLIZ;
                    } else {
                        iLJII = 8;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(iLIZJ))).intValue(), ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(iLJII))).intValue(), ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(i))).intValue(), ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(i2))).intValue());
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.MORE, new C0V29() { // from class: X.0V3B
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.rj2, fValueOf, fValueOf);
                C0V3A.LIZ(root, R.id.rk__res_0x7f0a745e, Float.valueOf(60.0f), Float.valueOf(52.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rk__res_0x7f0a745e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.rk__res_0x7f0a745e, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(50.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rk__res_0x7f0a745e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                Float fValueOf = Float.valueOf(36.0f);
                C0V3A.LIZ(root, R.id.rj2, fValueOf, fValueOf);
                C807040VeV.LIZ.getClass();
                C0V3A.LIZ(root, R.id.rk__res_0x7f0a745e, Float.valueOf(C807040VeV.LIZJ()), Float.valueOf(45.0f));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rk__res_0x7f0a745e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, ((Number) new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411).invoke(Float.valueOf(2.0f))).intValue(), 0, 0);
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.AI_SEARCH, new C0V29() { // from class: X.0VeY
            @Override // X.C0V29
            public final void LIZLLL(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(root);
            }

            @Override // X.C0V29
            public final void LJ(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(root);
            }

            @Override // X.C0V29
            public final void LJFF(View root) {
                Intrinsics.checkNotNullParameter(root, "root");
                LJI(root);
            }

            public final void LJI(View view) {
                if (FeedCommonAvatarEntranceExp.LIZ()) {
                    C0V3A.LIZ(view, R.id.acb, Float.valueOf(20.0f), Float.valueOf(20.0f));
                    C0V3A.LIZ(view, R.id.aca, Float.valueOf(40.0f), Float.valueOf(40.0f));
                }
                C0V3A.LIZ(view, R.id.ab__res_0x7f0a06f0, Float.valueOf(42.0f), Float.valueOf(42.0f));
                if (view != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.acg);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(60.0f))).intValue();
                        layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(52.0f))).intValue();
                        layoutParams2.topMargin = 0;
                        layoutParams2.bottomMargin = 0;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.acg);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
                    }
                }
            }
        });
    }

    public static boolean LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (C471180ISz.LIZ(UIUtils.px2dip(context, UIUtils.getScreenHeight(context))) == CollectExposeUISizeSetting.ScreenSize.SMALL) {
            return true;
        }
        return false;
    }

    public static void LJ(final View view, Fragment fragment) {
        FragmentActivity fragmentActivity;
        if (view == null) {
            C814380VqL c814380VqL = FeedRightAreaSizeHelper.LIZ;
            CrashlyticsWrapper.log("FeedRightAreaSizeHelper", "feed root view null.");
            return;
        }
        C805640VcF.LIZ(new ALambdaS544S0200000_19(view, fragment, 68), new ALambdaS850S0100000_19(view, 452), new ALambdaS850S0100000_19(view, 453), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenuSizeHelper$onFeedViewCreate$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                C807040VeV c807040VeV = C807040VeV.LIZ;
                View view2 = view;
                c807040VeV.getClass();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                ((Boolean) callScope.getCallResult().value).booleanValue();
                Boolean bool = false;
                if (bool.booleanValue()) {
                    bool.booleanValue();
                } else {
                    Iterator it = ((LinkedHashMap) C807040VeV.LIZIZ).entrySet().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC792940Uwr) ((Map.Entry) it.next()).getValue()).LIZIZ(view2);
                    }
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (!C807040VeV.LIZLLL(context)) {
                        int iLIZIZ = C471180ISz.LIZIZ();
                        if (iLIZIZ != 1) {
                            if (iLIZIZ == 2 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_3)) != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                layoutParams.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(69.0f))).intValue();
                                new ALambdaS888S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 791);
                                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(-((int) UIUtils.dip2Px(view2.getContext(), 5.0f)));
                            }
                        } else {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_3);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                                layoutParams2.width = ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(68.0f))).intValue();
                                new ALambdaS888S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 791);
                                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(-((int) UIUtils.dip2Px(view2.getContext(), 4.0f)));
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_3);
        if (viewGroup != null) {
            ILargeFontModeService iLargeFontModeService = C817430VvG.LIZ;
            if (C817430VvG.LIZIZ && C817430VvG.LIZJ != 1) {
                ViewZoomApiKt.LIZIZ(viewGroup, NoZoomStrategy.NO_VIEW_ZOOM_IGNORE_TEXT);
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ld_res_0x7f0ac674);
        if (viewGroup2 != null) {
            ILargeFontModeService iLargeFontModeService2 = C817430VvG.LIZ;
            if (C817430VvG.LIZIZ && C817430VvG.LIZJ != 1) {
                Lazy lazy = ViewZoomApiKt.LIZ;
                ViewZoomApiKt.LIZIZ(viewGroup2, NoZoomStrategy.NO_VIEW_ZOOM);
            }
        }
        if (IFoldCommonServiceDelegate.INSTANCE.LJ()) {
            Context context = view.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            if (fragment != null && fragmentActivity != null) {
                C807200Vel.LIZ(fragmentActivity, fragment, view);
            }
        }
    }

    public static void LIZ(FeedRightMenu type, View view, View view2, C807250Veq c807250Veq) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        C805640VcF.LIZ(new ALambdaS138S0400000_19(type, view, view2, c807250Veq, 6), new ALambdaS544S0200000_19(view, type, 65), new ALambdaS544S0200000_19(type, view, 66), new ALambdaS544S0200000_19(type, view, 67));
    }
}
