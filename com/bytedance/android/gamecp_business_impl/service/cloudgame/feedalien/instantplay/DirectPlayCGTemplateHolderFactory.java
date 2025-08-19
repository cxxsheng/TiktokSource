package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay;

import X.C1675270taU;
import X.C1675390tag;
import X.C1675400tah;
import X.C1675410tai;
import X.C2049007td;
import X.C501010Je4;
import X.C501020Je5;
import X.C501030Je6;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.uimodule.DirectPlayCGCardModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class DirectPlayCGTemplateHolderFactory extends AbsAlienCardTemplateHolderFactory {
    public static DirectPlayCGTemplateHolderFactory LJIIJJI() {
        return new DirectPlayCGTemplateHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CLOUD_GAME_INSTANT_PLAY;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final AbsACTContentModule LIZ() {
        return new DirectPlayCGCardModule(AFLambdaS391S0000000_33.get$arr$(6));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C2049007td LIZIZ() {
        return new C2049007td(AFLambdaS365S0000000_12.get$arr$(20), (DirectPlayCGTemplateHolderFactory$getACTBottomTipsConfig$2) new Function1<Aweme, Integer>() { // from class: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.DirectPlayCGTemplateHolderFactory$getACTBottomTipsConfig$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                try {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCGTemplateHolderFactory$getACTBottomTipsConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675270taU LIZLLL() {
        return new C1675270taU(true, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 254, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), AFLambdaS446S0000000_33.get$arr$(0));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C501030Je6 LJFF() {
        return new C501030Je6(new C501010Je4(AFLambdaS391S0000000_33.get$arr$(4), AFLambdaS353S0000000_1.get$arr$(6), 4), new C501020Je5(AFLambdaS391S0000000_33.get$arr$(5), AFLambdaS353S0000000_1.get$arr$(7), (Function1) null, 12));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675390tag LJ() {
        C1675400tah c1675400tah = new C1675400tah((DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$1) new Function1<Aweme, Integer>() { // from class: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                try {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$1", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    return null;
                }
            }
        }, (DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$2) new Function1<Aweme, Integer>() { // from class: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                try {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$2", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    return null;
                }
            }
        }, AFLambdaS391S0000000_33.get$arr$(1), AFLambdaS391S0000000_33.get$arr$(2), AFLambdaS446S0000000_33.get$arr$(1), 32);
        return new C1675390tag(AFLambdaS353S0000000_1.get$arr$(4), AFLambdaS353S0000000_1.get$arr$(5), new C1675410tai((DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$6) new Function1<Aweme, Integer>() { // from class: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                try {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }, (DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$7) new Function1<Aweme, Integer>() { // from class: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                try {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.DirectPlayCGTemplateHolderFactory$getACTInteractionConfig$7", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }, AFLambdaS391S0000000_33.get$arr$(3), AFLambdaS446S0000000_33.get$arr$(2), 40), c1675400tah);
    }
}
