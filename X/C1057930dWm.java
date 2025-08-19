package X;

import Y.ACListenerS37S0200000_24;
import Y.ATListenerS630S0100000_24;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.SearchMagnifierEntranceAdFixSetting;
import com.ss.android.ugc.aweme.comment.experiment.SearchMagnifierEntranceExperiment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.settings.SearchCommentListPageShowMagnifierDirectlySettings;
import com.ss.android.ugc.aweme.comment.settings.SearchMagnifierBlackListSettings;
import com.ss.android.ugc.aweme.comment.settings.SearchMagnifierBlinkBugFixSettings;
import com.ss.android.ugc.aweme.comment.settings.SearchMagnifierEntranceSettings;
import com.ss.android.ugc.aweme.comment.settings.SearchShowMagnifierDirectlySettings;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFixedMagnifierExperiment2;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGsTouchPrefetchV2;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057930dWm extends C1038650d1g<C1048410dHQ, C1057370dVs> {
    public FrameLayout e;
    public ImageView f;
    public String g;

    public final boolean LJJIIJZLJL() {
        return Intrinsics.areEqual(this.g, "personal_comment_visitor");
    }

    public final boolean LJJIIZI() {
        String enterFrom;
        C1057090dVQ c1057090dVQMl1 = ((C1057370dVs) this.a).ml1();
        if (c1057090dVQMl1 == null) {
            return false;
        }
        VideoCommentPageParam videoCommentPageParam = c1057090dVQMl1.LIZIZ;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!Intrinsics.areEqual(enterFrom, "recommend_page") || !Intrinsics.areEqual(c1057090dVQMl1.LIZIZ.getEnterCommentMethod(), "click_comment_button")) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJIL() {
        String enterFrom;
        VideoCommentPageParam videoCommentPageParam;
        C1057090dVQ c1057090dVQMl1 = ((C1057370dVs) this.a).ml1();
        if (c1057090dVQMl1 == null) {
            return false;
        }
        VideoCommentPageParam videoCommentPageParam2 = c1057090dVQMl1.LIZIZ;
        if (SearchMagnifierEntranceExperiment.LIZ()) {
            Set set = (Set) SearchMagnifierEntranceSettings.LIZJ.getValue();
            Set set2 = (Set) SearchMagnifierBlackListSettings.LIZJ.getValue();
            String enterFrom2 = videoCommentPageParam2.getEnterFrom();
            if (enterFrom2 == null || enterFrom2.length() == 0 || NewHubbleHomePageSearchPlan.LIZ() || ((((Boolean) SearchMagnifierEntranceAdFixSetting.LIZ.getValue()).booleanValue() && videoCommentPageParam2.isAd() && !(c1057090dVQMl1.LIZJ instanceof IMainActivity)) || (((c1057090dVQMl1.LIZJ instanceof IMainActivity) && set2 != null && CollectionsKt___CollectionsKt.contains(set2, videoCommentPageParam2.getEnterFrom())) || set == null || !CollectionsKt___CollectionsKt.contains(set, videoCommentPageParam2.getEnterFrom())))) {
                return true;
            }
        } else {
            C1057090dVQ c1057090dVQMl12 = ((C1057370dVs) this.a).ml1();
            if (c1057090dVQMl12 != null && (videoCommentPageParam = c1057090dVQMl12.LIZIZ) != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (!Intrinsics.areEqual(enterFrom, "homepage_familiar") || ((Number) SearchFixedMagnifierExperiment2.LIZ.getValue()).intValue() == 2) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057930dWm(C1057370dVs viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    public final void LJJIJIIJI(int i) {
        if (!LJJIJIIJIL() && !LJJIIZI()) {
            if (i == 0) {
                FrameLayout frameLayout = this.e;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f);
                }
            } else {
                FrameLayout frameLayout2 = this.e;
                if (frameLayout2 != null) {
                    frameLayout2.setAlpha(0.0f);
                }
            }
            FrameLayout frameLayout3 = this.e;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(i);
            }
        }
    }

    public final C1057940dWn LJJIIJ(InterfaceC1057950dWo interfaceC1057950dWo) {
        int width;
        int height;
        int width2;
        int height2;
        Drawable drawable;
        ImageView imageView;
        ImageView imageView2;
        View viewKx = interfaceC1057950dWo.kx();
        View viewUS = interfaceC1057950dWo.uS();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (viewKx != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewKx, iArr);
        }
        if (viewUS != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewUS, iArr2);
        }
        if (viewKx != null) {
            width = viewKx.getWidth();
            height = viewKx.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float f = iArr[0];
        float f2 = iArr[1];
        if (viewUS != null) {
            width2 = viewUS.getWidth();
            height2 = viewUS.getHeight();
        } else {
            width2 = 0;
            height2 = 0;
        }
        float f3 = iArr2[0];
        float f4 = iArr2[1];
        boolean z = viewUS instanceof ImageView;
        ImageView.ScaleType scaleType = null;
        if (z && (imageView2 = (ImageView) viewUS) != null) {
            drawable = imageView2.getDrawable();
        } else {
            drawable = null;
        }
        if (z && (imageView = (ImageView) viewUS) != null) {
            scaleType = imageView.getScaleType();
        }
        return new C1057940dWn(width, height, f, f2, width2, height2, f3, f4, drawable, scaleType);
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FragmentActivity fragmentActivity;
        InterfaceC1057950dWo searchEntranceAbility;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        C1057090dVQ c1057090dVQMl1 = ((C1057370dVs) this.a).ml1();
        if (c1057090dVQMl1 != null && (fragmentActivity = c1057090dVQMl1.LIZJ) != null && (searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility(fragmentActivity)) != null) {
            this.g = searchEntranceAbility.kH();
            if (SearchMagnifierEntranceExperiment.LIZ() || ((!Intrinsics.areEqual(this.g, "personal_comment") && !LJJIIJZLJL()) || ((Number) SearchFixedMagnifierExperiment2.LIZ.getValue()).intValue() == 1)) {
                this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_g_res_0x7f0a202a);
                this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ech);
                C1057940dWn c1057940dWnYt = searchEntranceAbility.yt();
                if (c1057940dWnYt == null) {
                    c1057940dWnYt = LJJIIJ(searchEntranceAbility);
                }
                FrameLayout frameLayout2 = this.e;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS37S0200000_24(searchEntranceAbility, c1057090dVQMl1, 96));
                }
                if (SearchGsTouchPrefetchV2.INSTANCE.getEnable() && (frameLayout = this.e) != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS630S0100000_24(searchEntranceAbility, 21));
                }
                if (c1057940dWnYt.LIZJ > 0.0f && c1057940dWnYt.LIZLLL > 0.0f && c1057940dWnYt.LJI > 0.0f && c1057940dWnYt.LJII > 0.0f) {
                    LJJIJ(c1057940dWnYt);
                } else {
                    FrameLayout frameLayout3 = this.e;
                    if (frameLayout3 != null) {
                        frameLayout3.setVisibility(8);
                    }
                }
            }
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dWl
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                FrameLayout frameLayout4;
                FrameLayout frameLayout5;
                FrameLayout frameLayout6;
                FrameLayout frameLayout7;
                FrameLayout frameLayout8;
                boolean zIsFullScreen;
                FragmentActivity fragmentActivity2;
                FragmentActivity fragmentActivity3;
                InterfaceC1057950dWo searchEntranceAbility2;
                boolean zIsFullScreen2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1056960dVD) {
                    C1056960dVD c1056960dVD = (C1056960dVD) event;
                    if (c1056960dVD.LIZ) {
                        this.LIZ.LJJIJIIJI(8);
                        return;
                    } else {
                        if (c1056960dVD.LIZIZ) {
                            return;
                        }
                        this.LIZ.LJJIJIIJI(0);
                        return;
                    }
                }
                if (event instanceof C1057040dVL) {
                    C1057930dWm c1057930dWm = this.LIZ;
                    Integer numValueOf = Integer.valueOf(((C1057040dVL) event).LIZ);
                    c1057930dWm.getClass();
                    C1058840dYF c1058840dYF = null;
                    if (numValueOf == null) {
                        return;
                    }
                    if (numValueOf.intValue() == 1) {
                        C1057090dVQ c1057090dVQMl12 = ((C1057370dVs) c1057930dWm.a).ml1();
                        if (SearchMagnifierEntranceExperiment.LIZ()) {
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                            if (c1057090dVQMl12 != null) {
                                c1058840dYF = c1057090dVQMl12.LIZLLL;
                            }
                            InterfaceC1049710dJW interfaceC1049710dJW = (InterfaceC1049710dJW) commentServiceLLLL.LLLILZJ(InterfaceC1049710dJW.class, c1058840dYF);
                            if (interfaceC1049710dJW != null) {
                                zIsFullScreen2 = interfaceC1049710dJW.isFullScreen();
                            } else {
                                zIsFullScreen2 = false;
                            }
                            if (c1057930dWm.LJJIJIIJIL() || zIsFullScreen2) {
                                return;
                            }
                            FrameLayout frameLayout9 = c1057930dWm.e;
                            if (frameLayout9 != null) {
                                frameLayout9.setAlpha(1.0f);
                            }
                            FrameLayout frameLayout10 = c1057930dWm.e;
                            if (frameLayout10 == null) {
                                return;
                            }
                            frameLayout10.setVisibility(0);
                            return;
                        }
                        if (!c1057930dWm.LJJIIJZLJL()) {
                            return;
                        }
                        FrameLayout frameLayout11 = c1057930dWm.e;
                        if (frameLayout11 != null) {
                            frameLayout11.setAlpha(1.0f);
                        }
                        FrameLayout frameLayout12 = c1057930dWm.e;
                        if (frameLayout12 == null) {
                            return;
                        }
                        frameLayout12.setVisibility(0);
                        return;
                    }
                    if (numValueOf.intValue() != 0) {
                        return;
                    }
                    C1057090dVQ c1057090dVQMl13 = ((C1057370dVs) c1057930dWm.a).ml1();
                    if (!c1057930dWm.LJJIJIIJIL() && !c1057930dWm.LJJIIZI()) {
                        if (SearchMagnifierEntranceExperiment.LIZ()) {
                            C1057090dVQ c1057090dVQMl14 = ((C1057370dVs) c1057930dWm.a).ml1();
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                            if (c1057090dVQMl14 != null) {
                                c1058840dYF = c1057090dVQMl14.LIZLLL;
                            }
                            InterfaceC1049710dJW interfaceC1049710dJW2 = (InterfaceC1049710dJW) commentServiceLLLL2.LLLILZJ(InterfaceC1049710dJW.class, c1058840dYF);
                            if ((interfaceC1049710dJW2 != null && interfaceC1049710dJW2.isFullScreen()) || c1057090dVQMl14 == null || (fragmentActivity3 = c1057090dVQMl14.LIZJ) == null || (searchEntranceAbility2 = SearchEntranceService.INSTANCE.getSearchEntranceAbility(fragmentActivity3)) == null) {
                                return;
                            }
                            C1057940dWn c1057940dWnSq0 = searchEntranceAbility2.Sq0();
                            if (c1057940dWnSq0 == null) {
                                c1057940dWnSq0 = c1057930dWm.LJJIIJ(searchEntranceAbility2);
                            }
                            c1057930dWm.LJJIJ(c1057940dWnSq0);
                            SearchCommentListPageShowMagnifierDirectlySettings.LIZ.getClass();
                            Set set = (Set) SearchCommentListPageShowMagnifierDirectlySettings.LIZLLL.getValue();
                            if (((Number) SearchShowMagnifierDirectlySettings.LIZ.getValue()).intValue() == 0 && ((!StringExtKt.isNotNullOrEmpty(c1057090dVQMl14.LIZIZ.getEnterFrom()) || set == null || !CollectionsKt___CollectionsKt.contains(set, c1057090dVQMl14.LIZIZ.getEnterFrom())) && !(searchEntranceAbility2.kx() instanceof ImageView))) {
                                return;
                            }
                            FrameLayout frameLayout13 = c1057930dWm.e;
                            if (frameLayout13 != null) {
                                frameLayout13.setAlpha(1.0f);
                            }
                            FrameLayout frameLayout14 = c1057930dWm.e;
                            if (frameLayout14 == null) {
                                return;
                            }
                            frameLayout14.setVisibility(0);
                            return;
                        }
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL3 = CommentServiceImpl.LLLL();
                        if (c1057090dVQMl13 != null) {
                            c1058840dYF = c1057090dVQMl13.LIZLLL;
                        }
                        InterfaceC1049710dJW interfaceC1049710dJW3 = (InterfaceC1049710dJW) commentServiceLLLL3.LLLILZJ(InterfaceC1049710dJW.class, c1058840dYF);
                        if (interfaceC1049710dJW3 != null) {
                            zIsFullScreen = interfaceC1049710dJW3.isFullScreen();
                        } else {
                            zIsFullScreen = false;
                        }
                        if (c1057930dWm.LJJIIJZLJL() || zIsFullScreen) {
                            return;
                        }
                        if (c1057090dVQMl13 != null && (fragmentActivity2 = c1057090dVQMl13.LIZJ) != null) {
                            C788130Up6.LIZ.getClass();
                            InterfaceC1057950dWo interfaceC1057950dWo = (InterfaceC1057950dWo) C788130Up6.LJFF(InterfaceC1057950dWo.class, fragmentActivity2);
                            if (interfaceC1057950dWo != null) {
                                C1057940dWn c1057940dWnSq02 = interfaceC1057950dWo.Sq0();
                                if (c1057940dWnSq02 == null) {
                                    c1057940dWnSq02 = c1057930dWm.LJJIIJ(interfaceC1057950dWo);
                                }
                                c1057930dWm.LJJIJ(c1057940dWnSq02);
                            }
                        }
                        FrameLayout frameLayout15 = c1057930dWm.e;
                        if (frameLayout15 != null) {
                            frameLayout15.setAlpha(1.0f);
                        }
                        FrameLayout frameLayout16 = c1057930dWm.e;
                        if (frameLayout16 == null) {
                            return;
                        }
                        frameLayout16.setVisibility(0);
                        return;
                    }
                    FrameLayout frameLayout17 = c1057930dWm.e;
                    if (frameLayout17 == null) {
                        return;
                    }
                    frameLayout17.setVisibility(8);
                    return;
                }
                if (event instanceof C1056840dV1) {
                    C1057930dWm c1057930dWm2 = this.LIZ;
                    Integer numValueOf2 = Integer.valueOf(((C1056840dV1) event).LIZ);
                    c1057930dWm2.getClass();
                    if (numValueOf2 == null) {
                        return;
                    }
                    if (numValueOf2.intValue() == 1) {
                        if (SearchMagnifierEntranceExperiment.LIZ()) {
                            FrameLayout frameLayout18 = c1057930dWm2.e;
                            if (frameLayout18 == null) {
                                return;
                            }
                            frameLayout18.setVisibility(8);
                            return;
                        }
                        if (c1057930dWm2.LJJIIJZLJL() || (frameLayout8 = c1057930dWm2.e) == null) {
                            return;
                        }
                        frameLayout8.setVisibility(8);
                        return;
                    }
                    if (numValueOf2.intValue() == 0) {
                        if (SearchMagnifierEntranceExperiment.LIZ()) {
                            if ((!c1057930dWm2.LJJIJIIJIL() && !c1057930dWm2.LJJIIZI()) || (frameLayout7 = c1057930dWm2.e) == null) {
                                return;
                            }
                            frameLayout7.setVisibility(8);
                            return;
                        }
                        if ((!c1057930dWm2.LJJIIJZLJL() && !c1057930dWm2.LJJIJIIJIL() && !c1057930dWm2.LJJIIZI()) || (frameLayout6 = c1057930dWm2.e) == null) {
                            return;
                        }
                        frameLayout6.setVisibility(8);
                        return;
                    }
                    if (numValueOf2.intValue() != 2 || (frameLayout5 = c1057930dWm2.e) == null) {
                        return;
                    }
                    frameLayout5.setVisibility(8);
                    return;
                }
                if (!(event instanceof C1056850dV2)) {
                    return;
                }
                C1057930dWm c1057930dWm3 = this.LIZ;
                c1057930dWm3.getClass();
                if (((Boolean) SearchMagnifierBlinkBugFixSettings.LIZ.getValue()).booleanValue() || (frameLayout4 = c1057930dWm3.e) == null) {
                    return;
                }
                frameLayout4.setVisibility(8);
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (((java.util.List) r1.getValue()).contains("homepage_familiar_comment_search_default_icon") != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(X.C1057940dWn r10) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1057930dWm.LJJIJ(X.0dWn):void");
    }
}
