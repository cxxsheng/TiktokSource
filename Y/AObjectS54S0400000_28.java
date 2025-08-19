package Y;

import X.C08SH;
import X.C1329810kbI;
import X.C1330500kcP;
import X.InterfaceC1329770kbE;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeSwipeRefreshLayout;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceBackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceLiveCoverWidget;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.BackGroundGradient;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.CommerceCoverLinkConfig;
import com.ss.android.ugc.aweme.views.PullDownProgressBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AObjectS54S0400000_28 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Exception {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS54S0400000_28 aObjectS54S0400000_28, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        Challenge challenge = (Challenge) obj;
        BackGroundGradient backGroundGradient = challenge.getBackGroundGradient();
        View view = (View) aObjectS54S0400000_28.l0;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            ((BackgroundImageWidget) aObjectS54S0400000_28.l1).getClass();
            layoutParams.height = C08SH.LIZ(BuildConfig.VERSION_CODE);
        }
        if (challenge.isVsChallenge() && backGroundGradient != null) {
            View view2 = (View) aObjectS54S0400000_28.l0;
            if (view2 != null) {
                BackgroundImageWidget backgroundImageWidget = (BackgroundImageWidget) aObjectS54S0400000_28.l1;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = C08SH.LIZ(76);
                }
                backgroundImageWidget.getClass();
                int iLIZ = C08SH.LIZ(BuildConfig.VERSION_CODE) - C08SH.LIZ(76);
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iLIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
                }
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backGroundGradient.getEndColor()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backGroundGradient.getCenterColor())}));
            }
            ((SmartImageView) aObjectS54S0400000_28.l2).setPlaceholderImage((Drawable) null);
            View view3 = (View) aObjectS54S0400000_28.l3;
            final String startColor = backGroundGradient.getStartColor();
            final String str = "";
            if (startColor == null) {
                startColor = "";
            }
            final String centerColor = backGroundGradient.getCenterColor();
            if (centerColor == null) {
                centerColor = "";
            }
            String endColor = backGroundGradient.getEndColor();
            if (endColor != null) {
                str = endColor;
            }
            ((BackgroundImageWidget) aObjectS54S0400000_28.l1).getClass();
            final int iLIZ2 = C08SH.LIZ(BuildConfig.VERSION_CODE);
            view3.setBackground(new Drawable(startColor, centerColor, str, iLIZ2) { // from class: X.0Wkf
                public final String LIZ;
                public final String LIZIZ;
                public final String LIZJ;
                public final int LIZLLL;
                public final Paint LJ;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -2;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i) {
                    this.LJ.setAlpha(i);
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                    this.LJ.setColorFilter(colorFilter);
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Rect bounds = getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    int i = bounds.left;
                    float f = bounds.bottom;
                    int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LIZ), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LIZIZ), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LIZJ)};
                    int i2 = this.LIZLLL;
                    int i3 = bounds.top;
                    this.LJ.setShader(new LinearGradient(i, bounds.top, i, f, iArr, new float[]{0.0f, (i2 - i3) / (bounds.bottom - i3), 1.0f}, Shader.TileMode.MIRROR));
                    canvas.drawRect(bounds, this.LJ);
                }

                {
                    Intrinsics.checkNotNullParameter(startColor, "startColor");
                    Intrinsics.checkNotNullParameter(centerColor, "centerColor");
                    Intrinsics.checkNotNullParameter(str, "endColor");
                    this.LIZ = startColor;
                    this.LIZIZ = centerColor;
                    this.LIZJ = str;
                    this.LIZLLL = iLIZ2;
                    this.LJ = new Paint();
                }
            });
            ((SmartImageView) aObjectS54S0400000_28.l2).getHierarchy().setFadeDuration(0);
        }
    }

    public static final void onChanged$0(AObjectS54S0400000_28 aObjectS54S0400000_28, Object obj) throws Exception {
        boolean zAreEqual;
        C1329810kbI c1329810kbI;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ChallengeDetail challengeDetail = (ChallengeDetail) obj;
        try {
            if (!C1330500kcP.LJIIIZ) {
                C1330500kcP.LJIIJJI = true;
                C1330500kcP.LJIIIZ = true;
                C1330500kcP.LIZLLL();
            }
            ChallengeDetailFragment challengeDetailFragment = (ChallengeDetailFragment) aObjectS54S0400000_28.l0;
            Intrinsics.checkNotNull(challengeDetail);
            challengeDetailFragment.KV(challengeDetail);
            final ChallengeDetailFragment challengeDetailFragment2 = (ChallengeDetailFragment) aObjectS54S0400000_28.l0;
            Challenge challenge = challengeDetail.getChallenge();
            CommerceLiveCoverWidget coverLayout = (CommerceLiveCoverWidget) aObjectS54S0400000_28.l1;
            CommerceBackgroundImageWidget listener = (CommerceBackgroundImageWidget) aObjectS54S0400000_28.l2;
            if (challenge != null) {
                challengeDetailFragment2.getClass();
                zAreEqual = Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                ViewGroup viewGroup = challengeDetailFragment2.K;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            } else {
                ViewGroup viewGroup2 = challengeDetailFragment2.K;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
            if (challenge != null && Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE) && challenge.getCoverLinkConfig() != null) {
                ViewGroup viewGroup3 = challengeDetailFragment2.L;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                }
                CommerceCoverManager commerceCoverManager = challengeDetailFragment2.M;
                if (commerceCoverManager != null) {
                    c1329810kbI = new C1329810kbI(commerceCoverManager);
                } else {
                    c1329810kbI = new C1329810kbI(0);
                }
                Context context = challengeDetailFragment2.getContext();
                String id = null;
                if (context != null) {
                    c1329810kbI.LIZ.a = context;
                    Intrinsics.checkNotNullParameter(coverLayout, "coverLayout");
                    CommerceCoverManager commerceCoverManager2 = c1329810kbI.LIZ;
                    commerceCoverManager2.b = coverLayout;
                    commerceCoverManager2.c = challengeDetailFragment2.mScrollableLayout;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    if (!((ArrayList) c1329810kbI.LIZ.v).contains(listener)) {
                        ((ArrayList) c1329810kbI.LIZ.v).add(listener);
                    }
                    final CommerceCoverLinkConfig coverLinkConfig = challenge.getCoverLinkConfig();
                    View view = challengeDetailFragment2.getView();
                    if (view != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy8);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    final float f = -C08SH.LIZ(10);
                    final float f2 = -C08SH.LIZ(100);
                    final float fLIZ = C08SH.LIZ(90);
                    InterfaceC1329770kbE interfaceC1329770kbE = new InterfaceC1329770kbE() { // from class: X.0kbH
                        @Override // X.InterfaceC1329770kbE
                        public final void LJIIL() {
                        }

                        @Override // X.InterfaceC1329770kbE
                        public final void LJIILJJIL() {
                        }

                        @Override // X.InterfaceC1329770kbE
                        public final void LJFF() {
                            PullDownProgressBar pullDownProgressBar = challengeDetailFragment2.f8858O;
                            if (pullDownProgressBar != null) {
                                pullDownProgressBar.setVisibility(0);
                            }
                            PullDownProgressBar pullDownProgressBar2 = challengeDetailFragment2.f8858O;
                            if (pullDownProgressBar2 != null) {
                                pullDownProgressBar2.setProgress(0.0f);
                            }
                            View view2 = challengeDetailFragment2.Q;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                        }

                        @Override // X.InterfaceC1329770kbE
                        public final void LJIIJ() {
                            PullDownProgressBar pullDownProgressBar = challengeDetailFragment2.f8858O;
                            if (pullDownProgressBar != null) {
                                pullDownProgressBar.setVisibility(8);
                            }
                            View view2 = challengeDetailFragment2.Q;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                        }

                        @Override // X.InterfaceC1329770kbE
                        public final void LIZIZ() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            View view2 = challengeDetailFragment2.R;
                            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vx1)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            }
                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (view3 != null) {
                                view3.setVisibility(8);
                            }
                            View view4 = challengeDetailFragment2.N;
                            if (view4 != null) {
                                view4.setVisibility(8);
                            }
                            ChallengeHeaderWidget challengeHeaderWidget = challengeDetailFragment2.l;
                            if (challengeHeaderWidget != null) {
                                Iterator it = ((ArrayList) challengeHeaderWidget.LJIJI().l).iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC1329650kb2) it.next()).LIZIZ();
                                }
                            }
                        }

                        @Override // X.InterfaceC1329770kbE
                        public final void LIZLLL() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            View view2 = challengeDetailFragment2.R;
                            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vx1)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                            }
                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (view3 != null) {
                                view3.setVisibility(0);
                            }
                            View view4 = challengeDetailFragment2.N;
                            if (view4 != null) {
                                view4.setVisibility(0);
                            }
                            PullDownProgressBar pullDownProgressBar = challengeDetailFragment2.f8858O;
                            if (pullDownProgressBar != null) {
                                pullDownProgressBar.setVisibility(8);
                            }
                            View view5 = challengeDetailFragment2.Q;
                            if (view5 != null) {
                                view5.setVisibility(0);
                            }
                            ChallengeHeaderWidget challengeHeaderWidget = challengeDetailFragment2.l;
                            if (challengeHeaderWidget != null) {
                                Iterator it = ((ArrayList) challengeHeaderWidget.LJIJI().l).iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC1329650kb2) it.next()).LIZLLL();
                                }
                            }
                        }

                        @Override // X.InterfaceC1329770kbE
                        public final void LJIIIIZZ(int i) {
                            PullDownProgressBar pullDownProgressBar;
                            float f3 = i;
                            if (f3 > f && (pullDownProgressBar = challengeDetailFragment2.f8858O) != null) {
                                pullDownProgressBar.setVisibility(8);
                            }
                            float f4 = f;
                            if (f3 < f4 && f3 > f2) {
                                float fAbs = Math.abs((f3 - f4) / fLIZ);
                                PullDownProgressBar pullDownProgressBar2 = challengeDetailFragment2.f8858O;
                                if (pullDownProgressBar2 != null) {
                                    pullDownProgressBar2.setProgress(fAbs);
                                }
                                PullDownProgressBar pullDownProgressBar3 = challengeDetailFragment2.f8858O;
                                if (pullDownProgressBar3 != null) {
                                    pullDownProgressBar3.setVisibility(0);
                                }
                                challengeDetailFragment2.OV(coverLinkConfig, true);
                            }
                            if (f3 < f2) {
                                challengeDetailFragment2.OV(coverLinkConfig, false);
                            }
                        }
                    };
                    if (!((ArrayList) c1329810kbI.LIZ.v).contains(interfaceC1329770kbE)) {
                        ((ArrayList) c1329810kbI.LIZ.v).add(interfaceC1329770kbE);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", "non_ad");
                    linkedHashMap.put("bundle_biz_id", challenge.getCid());
                    linkedHashMap.put("compliance_data", challenge.getComplianceData());
                    c1329810kbI.LIZ.B = linkedHashMap;
                    ChallengeLivePreviewManager challengeLivePreviewManager = new ChallengeLivePreviewManager();
                    CommerceCoverManager commerceCoverManager3 = c1329810kbI.LIZ;
                    commerceCoverManager3.w = challengeLivePreviewManager;
                    challengeDetailFragment2.M = commerceCoverManager3;
                }
                ChallengeSwipeRefreshLayout challengeSwipeRefreshLayoutAV = challengeDetailFragment2.AV();
                if (challengeSwipeRefreshLayoutAV != null) {
                    challengeSwipeRefreshLayoutAV.setDisableRefresh(true);
                }
                CommerceCoverManager commerceCoverManager4 = challengeDetailFragment2.M;
                if (commerceCoverManager4 != null) {
                    CommerceCoverLinkConfig coverLinkConfig2 = challenge.getCoverLinkConfig();
                    String cid = challenge.getCid();
                    CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
                    if (commerceChallengeTask != null) {
                        id = commerceChallengeTask.getId();
                    }
                    commerceCoverManager4.LJI(challengeDetailFragment2, coverLinkConfig2, cid, id);
                    return;
                }
                return;
            }
            ViewGroup viewGroup4 = challengeDetailFragment2.L;
            if (viewGroup4 == null) {
                return;
            }
            viewGroup4.setVisibility(8);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeDetailFragment$onViewCreated$4", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw e;
        }
    }

    public AObjectS54S0400000_28(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
