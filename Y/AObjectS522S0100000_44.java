package Y;

import X.AbstractC21344418Yd;
import X.AnonymousClass1955;
import X.C0V20;
import X.C1012950cME;
import X.C11B2;
import X.C1278390jGM;
import X.C1667410tNo;
import X.C18ZD;
import X.C18ZF;
import X.C18ZJ;
import X.C18ZS;
import X.C1994307ko;
import X.C1AVY;
import X.C21381818fF;
import X.C215289197c;
import X.C21596719Xe;
import X.C21604219a1;
import X.C21604519a4;
import X.C21605119aA;
import X.C21605419aD;
import X.C21606219aL;
import X.C21607119aU;
import X.C21608419ah;
import X.C21610719b4;
import X.C21618419cJ;
import X.C21626719de;
import X.C2280281E7b;
import X.C814680Vqp;
import X.C921650Zyy;
import X.C924930a4G;
import X.InterfaceC792720UwV;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.LiteBidHotAddLogoSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.AdCouponView;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationLayout;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AObjectS522S0100000_44 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$28(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onCreate$5();
    }

    public static final Object invoke$29(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onResume$9();
    }

    public static final Object invoke$30(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$initWithPushParamsManager$8();
    }

    public static final Object invoke$32(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onCreate$0();
    }

    public static final Object invoke$33(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onCreate$1();
    }

    public static final Object invoke$34(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onCreate$2();
    }

    public static final Object invoke$35(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$initWithPushParamsManager$7();
    }

    public static final Object invoke$36(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onCreate$3();
    }

    public static final Object invoke$37(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((MainActivity) aObjectS522S0100000_44.l0).lambda$onCreate$4();
    }

    public static final Object invoke$39(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return Boolean.valueOf(super/*com.tt.miniapphost.ad.AbsBdpAdDependService*/.isSupportAdInMainProcess());
    }

    public static final Object invoke$40(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return PTYPackageInfo.extra_delegate$lambda$1((PTYPackageInfo) aObjectS522S0100000_44.l0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            default:
                return null;
        }
    }

    public static final Object invoke$25(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((C21607119aU) aObjectS522S0100000_44.l0).h;
    }

    public static final Object invoke$10(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C1012950cME.LIZJ(((C21604219a1) aObjectS522S0100000_44.l0).c);
        return null;
    }

    public static final Object invoke$11(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        c21604219a1.U.f10066m.removeObserver(c21604219a1.p1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        IAvatarDecorationViewService iAvatarDecorationViewService = ((C21604219a1) aObjectS522S0100000_44.l0).Q;
        if (iAvatarDecorationViewService != null) {
            iAvatarDecorationViewService.LJI();
            return null;
        }
        return null;
    }

    public static final Object invoke$15(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C21604219a1) aObjectS522S0100000_44.l0).C.setVisibility(0);
        return null;
    }

    public static final Object invoke$18(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C21604519a4) aObjectS522S0100000_44.l0).a.getClass();
        return null;
    }

    public static final Object invoke$3(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C21596719Xe) aObjectS522S0100000_44.l0).d.r = null;
        return 0;
    }

    public static final Object invoke$31(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return C21626719de.LIZIZ.LIZ((FragmentActivity) aObjectS522S0100000_44.l0);
    }

    public static final Object invoke$4(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aObjectS522S0100000_44.l0;
        anonymousClass1955.getClass();
        C215289197c.LIZJ(anonymousClass1955);
        return null;
    }

    public static final Object invoke$41(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C18ZD) aObjectS522S0100000_44.l0).LJIILIIL();
        return Unit.INSTANCE;
    }

    public static final Object invoke$44(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C18ZD) aObjectS522S0100000_44.l0).LJIILIIL();
        return null;
    }

    public static final Object invoke$45(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C18ZJ) aObjectS522S0100000_44.l0).LIZ.LJIILIIL();
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aObjectS522S0100000_44.l0;
        anonymousClass1955.getClass();
        C215289197c.LIZIZ(anonymousClass1955);
        return null;
    }

    public static final Object invoke$6(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C21604219a1) aObjectS522S0100000_44.l0).x.setBorderColor(R.color.ConstTextInverse);
        return null;
    }

    public static final Object invoke$7(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((Runnable) aObjectS522S0100000_44.l0).run();
        return null;
    }

    public static final Object invoke$8(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        ((C21604219a1) aObjectS522S0100000_44.l0).f4523J.LJI();
        return null;
    }

    public static final Object invoke$13(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        if (c21604219a1.L) {
            c21604219a1.L = false;
            c21604219a1.LJJJJZ();
            return null;
        }
        c21604219a1.b.LJJ(new AObjectS346S0200000_44(c21604219a1, c21604219a1.h, 11));
        return null;
    }

    public static final Object invoke$19(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        c21604219a1.y.LIZJ();
        TreasureBoxView.LJFF(c21604219a1.G, false);
        AdCouponView.LJFF(c21604219a1.I, false);
        return null;
    }

    public static final Object invoke$2(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21381818fF c21381818fF = (C21381818fF) aObjectS522S0100000_44.l0;
        if (c21381818fF.LIZIZ != null) {
            return Boolean.FALSE;
        }
        c21381818fF.LIZIZ = new View(c21381818fF.LIZJ);
        return null;
    }

    public static final Object invoke$21(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        c21604219a1.getClass();
        C21605119aA c21605119aA = new C21605119aA(c21604219a1, true);
        AnimationImageView animationImageView = c21604219a1.D;
        if (animationImageView != null) {
            animationImageView.addAnimatorListener(c21605119aA);
        }
        c21604219a1.LJJLIIIJJIZ();
        c21604219a1.L = true;
        return null;
    }

    public static final Object invoke$24(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        return ((C21607119aU) aObjectS522S0100000_44.l0).b.LJIIJ(R.id.f55).LJJIJL();
    }

    public static final Object invoke$27(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        c21604219a1.x.setScaleX(1.0f);
        c21604219a1.x.setScaleY(1.0f);
        return null;
    }

    public static final Object invoke$38(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        CommonMetricsEvent commonMetricsEvent = (CommonMetricsEvent) aObjectS522S0100000_44.l0;
        commonMetricsEvent.getClass();
        commonMetricsEvent.LIZLLL("is_pad_landscape", String.valueOf(PadCommonServiceImpl.LIZJ().LJJIIJZLJL()));
        return null;
    }

    public static final Object invoke$42(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        AbstractC21344418Yd abstractC21344418Yd;
        C18ZD c18zd = (C18ZD) aObjectS522S0100000_44.l0;
        c18zd.q = 1;
        C18ZS c18zs = c18zd.B;
        if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
            abstractC21344418Yd.stop(1);
        }
        QmiHandler.removeMessages2(c18zd.u, 1);
        return Boolean.TRUE;
    }

    public static final Object invoke$0(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        boolean z;
        C21381818fF c21381818fF = (C21381818fF) aObjectS522S0100000_44.l0;
        c21381818fF.getClass();
        if (!((Boolean) LiteBidHotAddLogoSettings.LIZ.getValue()).booleanValue() && c21381818fF.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$1(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21381818fF c21381818fF = (C21381818fF) aObjectS522S0100000_44.l0;
        c21381818fF.getClass();
        if (!((Boolean) LiteBidHotAddLogoSettings.LIZ.getValue()).booleanValue()) {
            if (c21381818fF.LIZIZ == null) {
                c21381818fF.LIZIZ = new View(c21381818fF.LIZJ);
                return null;
            }
            return null;
        }
        if (c21381818fF.LIZIZ != null) {
            return Boolean.FALSE;
        }
        c21381818fF.LIZIZ = new View(c21381818fF.LIZJ);
        return null;
    }

    public static final Object invoke$12(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        c21604219a1.f4523J.LIZ(c21604219a1.LJJJLIIL(c21604219a1.h), c21604219a1.P, c21604219a1.h);
        if (C21618419cJ.LJIIIIZZ(c21604219a1.g)) {
            c21604219a1.f4523J.LJIILL = true;
            return null;
        }
        return null;
    }

    public static final Object invoke$16(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        RelativeLayout relativeLayout = c21604219a1.C;
        if (relativeLayout != null) {
            try {
                if (c21604219a1.g1) {
                    relativeLayout.setVisibility(4);
                }
                c21604219a1.C.setImportantForAccessibility(2);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee18", "lambda$updateFollowView$13", "java/lang/Exception", ProfileManager.VERSION);
                C1278390jGM.LIZJ("FeedAvatarView", e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$20(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        int i;
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        RelativeLayout relativeLayout = c21604219a1.C;
        if (relativeLayout != null && c21604219a1.h != null) {
            try {
                if (c21604219a1.g1) {
                    relativeLayout.setVisibility(0);
                }
                RelativeLayout relativeLayout2 = c21604219a1.C;
                if (c21604219a1.h.isDelete()) {
                    i = 2;
                } else {
                    i = 1;
                }
                relativeLayout2.setImportantForAccessibility(i);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee18", "lambda$updateFollowView$19", "java/lang/Exception", ProfileManager.VERSION);
                C1278390jGM.LIZJ("FeedAvatarView", e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$22(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        RelativeLayout relativeLayout = c21604219a1.C;
        if (relativeLayout != null) {
            try {
                if (c21604219a1.g1) {
                    relativeLayout.setVisibility(4);
                }
                c21604219a1.C.setImportantForAccessibility(2);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee18", "lambda$updateFollowView$21", "java/lang/Exception", ProfileManager.VERSION);
                C1278390jGM.LIZJ("FeedAvatarView", e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$26(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        Aweme aweme;
        int i;
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS522S0100000_44.l0;
        RelativeLayout relativeLayout = c21604219a1.C;
        if (relativeLayout != null && (aweme = c21604219a1.h) != null) {
            try {
                if (aweme.isDelete()) {
                    i = 2;
                } else {
                    i = 1;
                }
                relativeLayout.setImportantForAccessibility(i);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee18", "lambda$doOnFollowFailed$22", "java/lang/Exception", ProfileManager.VERSION);
                C1278390jGM.LIZJ("FeedAvatarView", e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$43(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C18ZD c18zd = (C18ZD) aObjectS522S0100000_44.l0;
        C18ZF c18zf = c18zd.z;
        if (c18zf != null) {
            c18zf.LJFF(2);
        }
        c18zd.q = 1;
        QmiHandler.removeMessages2(c18zd.u, 1);
        C18ZS c18zs = c18zd.B;
        if (c18zs != null) {
            int i = c18zd.q;
            AbstractC21344418Yd abstractC21344418Yd = c18zs.LIZIZ;
            if (abstractC21344418Yd != null) {
                abstractC21344418Yd.stop(i);
            }
        }
        return Boolean.TRUE;
    }

    public static final Object invoke$9(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C21605419aD c21605419aD = (C21605419aD) aObjectS522S0100000_44.l0;
        c21605419aD.a.b.LJIIJ(R.id.jbj).LJIILL(ContextCompat.getDrawable(c21605419aD.a.N, C21604219a1.LJJJLL()));
        c21605419aD.a.D.removeAnimatorListener(c21605419aD);
        return null;
    }

    public static final Object invoke$17(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        long formatId;
        long botId;
        HeadBubble bubble;
        Aweme aweme;
        C21604219a1 c21604219a1 = ((C21604519a4) aObjectS522S0100000_44.l0).a;
        User userLJJJLIIL = c21604219a1.LJJJLIIL(c21604219a1.h);
        int destType = 0;
        if (userLJJJLIIL != null && C1AVY.b.LIZJ(userLJJJLIIL, C11B2.LIZ)) {
            c21604219a1.LJJLIIIIJ(userLJJJLIIL, c21604219a1.H);
            c21604219a1.LJJJJLI(true);
        } else {
            c21604219a1.LJJLI(c21604219a1.y.getAvatarImageView());
            c21604219a1.LJJLI(c21604219a1.x);
            c21604219a1.LJJJJLI(false);
        }
        c21604219a1.P0.LIZ(c21604219a1.h, "AvatarAnimation", new ARunnableS380S0100000_44(c21604219a1, 55), "AvatarAnimation2");
        IAvatarDecorationViewService iAvatarDecorationViewService = c21604219a1.Q;
        if (iAvatarDecorationViewService != null) {
            iAvatarDecorationViewService.LIZLLL(c21604219a1.LJJJLIIL(c21604219a1.h), c21604219a1.h.getAid(), c21604219a1.i);
        }
        if (CommonAdDataBaseUtils.LJJJJL(c21604219a1.h) && c21604219a1.LJJLIIIJLJLI(c21604219a1.LJJJLIIL(c21604219a1.h))) {
            FeedRawAdLogServiceImpl.LJLLI().LJLI(c21604219a1.N, c21604219a1.h);
        }
        TreasureBoxView treasureBoxView = c21604219a1.G;
        if (treasureBoxView != null && (bubble = treasureBoxView.getBubble()) != null) {
            TreasureBoxView.u.getClass();
            if (C924930a4G.LIZ(bubble) && (aweme = c21604219a1.G.r) != null) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZ = "homepage_hot";
                liveLogParamLJFF.LIZIZ = "live_cell";
                liveLogParamLJFF.LJ = "click";
                liveLogParamLJFF.LIZJ("icon_name", "gem_task");
                liveLogParamLJFF.LIZJ("icon_position", "feed_livehead");
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_show", liveLogParamLJFF);
            }
        }
        User userLJJJLIIL2 = c21604219a1.LJJJLIIL(c21604219a1.h);
        String aid = c21604219a1.h.getAid();
        String previousPage = C1994307ko.Yk1(c21604219a1.N).getPreviousPage();
        if (userLJJJLIIL2 != null && !userLJJJLIIL2.isLive() && C21606219aL.LIZ(userLJJJLIIL2)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
            FormatData data = userLJJJLIIL2.formatData();
            long ownerUid = 0;
            if (data != null) {
                formatId = data.getFormatId();
            } else {
                formatId = 0;
            }
            eventMapBuilderNewBuilder.appendParam("format_id", formatId);
            FormatData data2 = userLJJJLIIL2.formatData();
            if (data2 != null) {
                botId = data2.getBotId();
            } else {
                botId = 0;
            }
            eventMapBuilderNewBuilder.appendParam("format_digital_human_id", botId);
            FormatData data3 = userLJJJLIIL2.formatData();
            if (data3 != null) {
                ownerUid = data3.getOwnerUid();
            }
            eventMapBuilderNewBuilder.appendParam("format_owner_id", ownerUid);
            FormatData data4 = userLJJJLIIL2.formatData();
            if (data4 != null) {
                destType = data4.getDestType();
            }
            eventMapBuilderNewBuilder.appendParam("dest_type", destType);
            if (previousPage == null) {
                previousPage = "";
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("format_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.FeedFormatUtils", "com.ss.android.ugc.aweme.feed.utils.FeedFormatUtils", "logFormatEntranceShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            return null;
        }
        return null;
    }

    public static final Object invoke$23(AObjectS522S0100000_44 aObjectS522S0100000_44) {
        C0V20 c0v20LIZ;
        String str;
        C21607119aU c21607119aU = (C21607119aU) aObjectS522S0100000_44.l0;
        String str2 = c21607119aU.h.diggBtnType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("binding: [");
        sb.append((Object) C1667410tNo.LIZ(c21607119aU.h));
        sb.append("], digg_btn_type: ");
        sb.append(str2);
        C21610719b4.LIZ(StringBuilderCache.release(sb));
        if (str2 != null && !str2.isEmpty()) {
            boolean zLIZJ = C21608419ah.LIZJ(10000, c21607119aU.h);
            if (!zLIZJ) {
                str2 = null;
            }
            Aweme aweme = c21607119aU.h;
            String str3 = c21607119aU.i;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            String str4 = aweme.diggBtnType;
            if (str4 != null) {
                if (!C2280281E7b.LIZ(str4)) {
                    str = "gecko_fail";
                } else if (!zLIZJ) {
                    str = "bind_fail";
                } else {
                    Task.callInBackground(new ACallableS0S3000000_12(aweme.getAid(), str3, str4, 0));
                }
                Task.callInBackground(new ACallableS0S4000000_12(str, aweme.getAid(), str3, str4, 0));
            }
        }
        DiggAnimationLayout diggAnimationLayout = (DiggAnimationLayout) c21607119aU.b.LJIIJ(R.id.f55).LJJIJIL();
        diggAnimationLayout.setType(str2);
        Aweme aweme2 = c21607119aU.h;
        InterfaceC792720UwV interfaceC792720UwV = c21607119aU.x;
        if (interfaceC792720UwV == null) {
            c0v20LIZ = null;
        } else {
            c0v20LIZ = interfaceC792720UwV.LIZ();
        }
        diggAnimationLayout.LIZJ(aweme2, c0v20LIZ);
        boolean z = true;
        if (c21607119aU.h.getUserDigg() != 1) {
            z = false;
        }
        c21607119aU.LJJLL(z, false, false, c21607119aU.h);
        Aweme aweme3 = c21607119aU.h;
        TextView textView = (TextView) c21607119aU.b.LJIIJ(R.id.f6g).LJJIJL();
        if (textView != null) {
            if (C814680Vqp.LIZ(aweme3)) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c21607119aU.C, R.color.__res_0x7f060095));
                textView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c21607119aU.C, R.color.__res_0x7f060261));
            } else {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                textView.setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("diggType: ");
        sb2.append(c21607119aU.h.diggBtnType);
        C1278390jGM.LIZJ("FeedDiggPresenter", StringBuilderCache.release(sb2));
        return null;
    }

    public AObjectS522S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS522S0100000_44(C21604219a1 c21604219a1, int i, int i2) {
        this.$t = i2;
        this.l0 = c21604219a1;
    }
}
