package X;

import Y.AComparatorS83S0000000_32;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.config.LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeFeature;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.EnterAnimFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.EnterRoomDurationFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.FlowLikeFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.HotCommentFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.TapLikeFeatureLevel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609940rt7 implements InterfaceC1602690rhQ {
    public final C1609900rt3 LIZ;
    public final C1610090rtM LIZIZ;
    public final C1610100rtN LIZJ;
    public final AbstractC1609920rt5<C1608700rr7, TapLikeFeatureLevel> LIZLLL;
    public final AbstractC1609920rt5<C1608680rr5, FlowLikeFeatureLevel> LJ;
    public final C1602700rhR LJFF;
    public final C1602700rhR LJI;
    public final C1602700rhR LJII;
    public final C1609840rsx LJIIIIZZ;
    public final Map<DegradeScene, List<AbstractC1609920rt5<?, ?>>> LJIIIZ;
    public final Set<AbstractC1609920rt5<?, ?>> LJIIJ;

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1602690rhQ
    public final C1609840rsx LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT<C1598150ra6> LJFF() {
        return this.LJII;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT<C1591590rPW> LJII() {
        return this.LJI;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT<C1599340rc1> LJIIIIZZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1602690rhQ
    public final void init() {
        Iterator<AbstractC1609920rt5<?, ?>> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.InterfaceC1602690rhQ
    public final void release() {
        Iterator<AbstractC1609920rt5<?, ?>> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            it.next().LJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0rhR] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0rhR] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rhR] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0rtM] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0rtN] */
    public C1609940rt7() {
        AbstractC1609920rt5<C1608700rr7, TapLikeFeatureLevel> c1610080rtL;
        AbstractC1609920rt5<C1608680rr5, FlowLikeFeatureLevel> abstractC1609920rt5;
        final C1609900rt3 c1609900rt3 = new C1609900rt3();
        this.LIZ = c1609900rt3;
        boolean z = LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG.INSTANCE.getValue().useStrategyPlatform;
        final EnterAnimFeatureLevel enterAnimFeatureLevel = EnterAnimFeatureLevel.LEVEL_DEFAULT;
        ?? r10 = new AbstractC1609920rt5<C1604020rjZ, EnterAnimFeatureLevel>(enterAnimFeatureLevel, c1609900rt3) { // from class: X.0rtM
            public final DegradeFeature LJFF;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJFF;
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                EnterAnimFeatureLevel enterAnimFeatureLevel2 = EnterAnimFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getUserEcomAnimLevel() == 3) {
                    return EnterAnimFeatureLevel.LEVEL_ONE;
                }
                return enterAnimFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r8) {
                EnterAnimFeatureLevel level = (EnterAnimFeatureLevel) r8;
                Intrinsics.checkNotNullParameter(level, "level");
                if (C1610170rtU.LIZ[level.ordinal()] == 1) {
                    return new C1604020rjZ(true, false, false, false, false, 30);
                }
                return new C1604020rjZ(false, false, false, false, false, 31);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(enterAnimFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(enterAnimFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                this.LJFF = DegradeFeature.ENTER_ANIM;
            }
        };
        this.LIZIZ = r10;
        final HotCommentFeatureLevel hotCommentFeatureLevel = HotCommentFeatureLevel.LEVEL_DEFAULT;
        ?? r6 = new AbstractC1609920rt5<C1597560rZ9, HotCommentFeatureLevel>(hotCommentFeatureLevel, c1609900rt3) { // from class: X.0rtN
            public final DegradeFeature LJFF;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJFF;
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                HotCommentFeatureLevel hotCommentFeatureLevel2 = HotCommentFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getHotCommentDegradeLevel() == 2) {
                    return HotCommentFeatureLevel.LEVEL_ONE;
                }
                return hotCommentFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r4) {
                HotCommentFeatureLevel level = (HotCommentFeatureLevel) r4;
                Intrinsics.checkNotNullParameter(level, "level");
                if (C1610180rtV.LIZ[level.ordinal()] == 1) {
                    return new C1597560rZ9(true, 1);
                }
                return new C1597560rZ9(false, 3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(hotCommentFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(hotCommentFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                this.LJFF = DegradeFeature.HOT_COMMENT_TRAY;
            }
        };
        this.LIZJ = r6;
        if (z) {
            final TapLikeFeatureLevel tapLikeFeatureLevel = TapLikeFeatureLevel.LEVEL_DEFAULT;
            c1610080rtL = new AbstractC1609920rt5<C1608700rr7, TapLikeFeatureLevel>(tapLikeFeatureLevel, c1609900rt3) { // from class: X.0rtK
                public final DegradeFeature LJFF;
                public final List<C1610230rta> LJI;

                @Override // X.AbstractC1609920rt5
                public final DegradeFeature LIZLLL() {
                    return this.LJFF;
                }

                @Override // X.AbstractC1609920rt5
                public final Enum LJ() {
                    Object next;
                    TapLikeFeatureLevel tapLikeFeatureLevel2;
                    Iterator<T> it = this.LJI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1610230rta c1610230rta = (C1610230rta) next;
                            if (Intrinsics.areEqual(this.LIZJ.LIZIZ(c1610230rta.LIZ), c1610230rta.LIZIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1610230rta c1610230rta2 = (C1610230rta) next;
                    if (c1610230rta2 != null && (tapLikeFeatureLevel2 = c1610230rta2.LIZJ) != null) {
                        return tapLikeFeatureLevel2;
                    }
                    return TapLikeFeatureLevel.LEVEL_DEFAULT;
                }

                @Override // X.AbstractC1609920rt5
                public final InterfaceC1591640rPb LIZJ(Enum r9) {
                    TapLikeFeatureLevel level = (TapLikeFeatureLevel) r9;
                    Intrinsics.checkNotNullParameter(level, "level");
                    int i = C1610150rtS.LIZ[level.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return new C1608700rr7(0L, false, false, false, false, 63);
                            }
                            return new C1608700rr7(500L, true, false, true, true, 12);
                        }
                        return new C1608700rr7(400L, true, false, false, false, 60);
                    }
                    return new C1608700rr7(0L, true, false, false, false, 61);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(tapLikeFeatureLevel, c1609900rt3);
                    Intrinsics.checkNotNullParameter(tapLikeFeatureLevel, "curFeatureLevel");
                    Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                    this.LJFF = DegradeFeature.TAP_LIKE;
                    DegradeScene degradeScene = DegradeScene.STRATEGY_PLATFORM_TAP_LIKE_DEGRADE;
                    this.LJI = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.mutableListOf(new C1610230rta(degradeScene, DegradeSceneLevel.PlatformTapLikeDegradeLevel.LEVEL_ONE, TapLikeFeatureLevel.LEVEL_ONE), new C1610230rta(degradeScene, DegradeSceneLevel.PlatformTapLikeDegradeLevel.LEVEL_TWO, TapLikeFeatureLevel.LEVEL_TWO), new C1610230rta(DegradeScene.ECOM, DegradeSceneLevel.Ecom.HAPPEN, TapLikeFeatureLevel.LEVEL_THREE)), new AComparatorS83S0000000_32(12));
                }
            };
        } else {
            c1610080rtL = new C1610080rtL(TapLikeFeatureLevel.LEVEL_DEFAULT, c1609900rt3);
        }
        this.LIZLLL = c1610080rtL;
        if (z) {
            final FlowLikeFeatureLevel flowLikeFeatureLevel = FlowLikeFeatureLevel.LEVEL_DEFAULT;
            abstractC1609920rt5 = new AbstractC1609920rt5<C1608680rr5, FlowLikeFeatureLevel>(flowLikeFeatureLevel, c1609900rt3) { // from class: X.0rt9
                public final DegradeFeature LJFF;
                public final List<C1610220rtZ> LJI;

                @Override // X.AbstractC1609920rt5
                public final DegradeFeature LIZLLL() {
                    return this.LJFF;
                }

                @Override // X.AbstractC1609920rt5
                public final Enum LJ() {
                    Object next;
                    FlowLikeFeatureLevel flowLikeFeatureLevel2;
                    Iterator<T> it = this.LJI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1610220rtZ c1610220rtZ = (C1610220rtZ) next;
                            if (Intrinsics.areEqual(this.LIZJ.LIZIZ(c1610220rtZ.LIZ), c1610220rtZ.LIZIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1610220rtZ c1610220rtZ2 = (C1610220rtZ) next;
                    if (c1610220rtZ2 != null && (flowLikeFeatureLevel2 = c1610220rtZ2.LIZJ) != null) {
                        return flowLikeFeatureLevel2;
                    }
                    return FlowLikeFeatureLevel.LEVEL_DEFAULT;
                }

                @Override // X.AbstractC1609920rt5
                public final InterfaceC1591640rPb LIZJ(Enum r8) {
                    FlowLikeFeatureLevel level = (FlowLikeFeatureLevel) r8;
                    Intrinsics.checkNotNullParameter(level, "level");
                    int i = C1609980rtB.LIZ[level.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return new C1608680rr5(false, false, 0L, false, 15);
                                }
                                return new C1608680rr5(true, false, 0L, false, 14);
                            }
                            return new C1608680rr5(false, true, 800L, false, 9);
                        }
                        return new C1608680rr5(false, false, 800L, false, 11);
                    }
                    return new C1608680rr5(false, false, 400L, false, 11);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(flowLikeFeatureLevel, c1609900rt3);
                    Intrinsics.checkNotNullParameter(flowLikeFeatureLevel, "curFeatureLevel");
                    Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                    this.LJFF = DegradeFeature.FLOW_LIKE;
                    DegradeScene degradeScene = DegradeScene.STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE;
                    this.LJI = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.mutableListOf(new C1610220rtZ(degradeScene, DegradeSceneLevel.PlatformFlowLikeDegradeLevel.LEVEL_ONE, FlowLikeFeatureLevel.LEVEL_ONE), new C1610220rtZ(degradeScene, DegradeSceneLevel.PlatformFlowLikeDegradeLevel.LEVEL_TWO, FlowLikeFeatureLevel.LEVEL_TWO), new C1610220rtZ(degradeScene, DegradeSceneLevel.PlatformFlowLikeDegradeLevel.LEVEL_THREE, FlowLikeFeatureLevel.LEVEL_THREE), new C1610220rtZ(DegradeScene.ECOM, DegradeSceneLevel.Ecom.HAPPEN, FlowLikeFeatureLevel.LEVEL_FOUR)), new AComparatorS83S0000000_32(11));
                }
            };
        } else {
            final FlowLikeFeatureLevel flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_DEFAULT;
            abstractC1609920rt5 = new AbstractC1609920rt5<C1608680rr5, FlowLikeFeatureLevel>(flowLikeFeatureLevel2, c1609900rt3) { // from class: X.0rt8
                public final DegradeFeature LJFF;

                @Override // X.AbstractC1609920rt5
                public final DegradeFeature LIZLLL() {
                    return this.LJFF;
                }

                @Override // X.AbstractC1609920rt5
                public final Enum LJ() {
                    FlowLikeFeatureLevel flowLikeFeatureLevel3 = FlowLikeFeatureLevel.LEVEL_DEFAULT;
                    DegradeSceneLevel degradeSceneLevelLIZIZ = this.LIZJ.LIZIZ(DegradeScene.PERFORMANCE_FRAME);
                    if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getFlowLikeDegradeLevel() == 3) {
                        return FlowLikeFeatureLevel.LEVEL_FIVE;
                    }
                    if (this.LIZJ.LIZ() && this.LIZJ.LIZIZ(DegradeScene.LOW_PERFORMANCE_PHONE) == DegradeSceneLevel.LowPerformancePhone.HAPPEN) {
                        return FlowLikeFeatureLevel.LEVEL_FOUR;
                    }
                    if (this.LIZJ.LIZIZ(DegradeScene.LOW_PERFORMANCE_PHONE) != DegradeSceneLevel.LowPerformancePhone.HAPPEN && degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.ANCHOR_OVERHEAT) {
                        if (degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.LEVEL_TWO && degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.LOW_BATTERY) {
                            if (degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.LEVEL_ONE) {
                                return flowLikeFeatureLevel3;
                            }
                            return FlowLikeFeatureLevel.LEVEL_ONE;
                        }
                        return FlowLikeFeatureLevel.LEVEL_TWO;
                    }
                    return FlowLikeFeatureLevel.LEVEL_THREE;
                }

                @Override // X.AbstractC1609920rt5
                public final InterfaceC1591640rPb LIZJ(Enum r8) {
                    FlowLikeFeatureLevel level = (FlowLikeFeatureLevel) r8;
                    Intrinsics.checkNotNullParameter(level, "level");
                    int i = C1609970rtA.LIZ[level.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        return new C1608680rr5(false, false, 0L, false, 15);
                                    }
                                    return new C1608680rr5(true, false, 0L, false, 14);
                                }
                                return new C1608680rr5(false, true, 0L, true, 5);
                            }
                            return new C1608680rr5(false, false, 0L, true, 7);
                        }
                        return new C1608680rr5(false, true, 1000L, false, 9);
                    }
                    return new C1608680rr5(false, true, 500L, false, 9);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(flowLikeFeatureLevel2, c1609900rt3);
                    Intrinsics.checkNotNullParameter(flowLikeFeatureLevel2, "curFeatureLevel");
                    Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                    this.LJFF = DegradeFeature.FLOW_LIKE;
                }
            };
        }
        this.LJ = abstractC1609920rt5;
        InterfaceC1602720rhT.LIZ.getClass();
        this.LJFF = new InterfaceC1602720rhT<InterfaceC1591640rPb>() { // from class: X.0rhR
            @Override // X.InterfaceC1602720rhT
            public final void LIZ(InterfaceC1602710rhS<InterfaceC1591640rPb> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC1602720rhT
            public final void LIZIZ(InterfaceC1602710rhS<InterfaceC1591640rPb> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }
        };
        this.LJI = new InterfaceC1602720rhT<InterfaceC1591640rPb>() { // from class: X.0rhR
            @Override // X.InterfaceC1602720rhT
            public final void LIZ(InterfaceC1602710rhS<InterfaceC1591640rPb> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC1602720rhT
            public final void LIZIZ(InterfaceC1602710rhS<InterfaceC1591640rPb> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }
        };
        this.LJII = new InterfaceC1602720rhT<InterfaceC1591640rPb>() { // from class: X.0rhR
            @Override // X.InterfaceC1602720rhT
            public final void LIZ(InterfaceC1602710rhS<InterfaceC1591640rPb> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC1602720rhT
            public final void LIZIZ(InterfaceC1602710rhS<InterfaceC1591640rPb> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }
        };
        C1609840rsx c1609840rsx = new C1609840rsx(EnterRoomDurationFeatureLevel.OutEnterRoomDuration, c1609900rt3);
        this.LJIIIIZZ = c1609840rsx;
        Map<DegradeScene, List<AbstractC1609920rt5<?, ?>>> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(DegradeScene.PERFORMANCE_FRAME, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1609920rt5[]{c1610080rtL, abstractC1609920rt5})), TuplesKt.to(DegradeScene.ECOM, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1609920rt5[]{c1610080rtL, abstractC1609920rt5, r6, r10})), TuplesKt.to(DegradeScene.LOW_PERFORMANCE_PHONE, CollectionsKt__CollectionsJVMKt.listOf(abstractC1609920rt5)), TuplesKt.to(DegradeScene.STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE, CollectionsKt__CollectionsJVMKt.listOf(abstractC1609920rt5)), TuplesKt.to(DegradeScene.STRATEGY_PLATFORM_TAP_LIKE_DEGRADE, CollectionsKt__CollectionsJVMKt.listOf(c1610080rtL)), TuplesKt.to(DegradeScene.ENTER_ROOM_DURATION, CollectionsKt__CollectionsJVMKt.listOf(c1609840rsx)));
        this.LJIIIZ = mapMapOf;
        this.LJIIJ = CollectionsKt___CollectionsKt.toSet(CollectionsKt__IterablesKt.flatten(mapMapOf.values()));
    }

    @Override // X.InterfaceC1602690rhQ
    public final void LIZ(final C1609910rt4 request, Map<String, String> extraInfo) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        C1609890rt2.LIZ(request);
        C1609880rt1.LIZ(request, extraInfo);
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0rt6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZJ(request);
                List<AbstractC1609920rt5<?, ?>> list = this.a.LJIIIZ.get(request.LIZ);
                if (list == null) {
                    return;
                }
                Iterator<AbstractC1609920rt5<?, ?>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LJFF(request);
                }
            }
        });
    }
}
