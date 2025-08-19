package X;

import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeFeature;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.CommentCarnivalFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.EnterAnimFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.EnterRoomDurationFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.FlowLikeFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.HotCommentFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.PortraitDanmakuFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.PublicScreenFeatureLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.TapLikeFeatureLevel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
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

/* renamed from: X.0rtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610000rtD implements InterfaceC1602690rhQ {
    public final C1609900rt3 LIZ;
    public final C1610060rtJ LIZIZ;
    public final C1610020rtF LIZJ;
    public final C1610080rtL LIZLLL;
    public final C1610010rtE LJ;
    public final C1610040rtH LJFF;
    public final C1610050rtI LJI;
    public final C1610030rtG LJII;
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
    public final InterfaceC1602720rhT LJFF() {
        return this.LJII;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LJII() {
        return this.LJI;
    }

    @Override // X.InterfaceC1602690rhQ
    public final InterfaceC1602720rhT LJIIIIZZ() {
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
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0rtJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0rtI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0rtH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0rtG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0rtb] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0rtE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0rtF, java.lang.Object] */
    public C1610000rtD() {
        final C1609900rt3 c1609900rt3 = new C1609900rt3();
        this.LIZ = c1609900rt3;
        final ?? r4 = new InterfaceC1610260rtd() { // from class: X.0rtb
            @Override // X.InterfaceC1610260rtd
            public final void LIZ(C1609910rt4 request, Map<String, String> extraInfo) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                this.LIZ.LIZ(request, extraInfo);
            }
        };
        final EnterAnimFeatureLevel enterAnimFeatureLevel = EnterAnimFeatureLevel.LEVEL_DEFAULT;
        ?? r10 = new AbstractC1609920rt5<C1604020rjZ, EnterAnimFeatureLevel>(enterAnimFeatureLevel, c1609900rt3, r4) { // from class: X.0rtJ
            public final InterfaceC1610260rtd LJFF;
            public final DegradeFeature LJI;
            public final CompositeDisposable LJII;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJI;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJI() {
                super.LJI();
                this.LJII.clear();
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                EnterAnimFeatureLevel enterAnimFeatureLevel2 = EnterAnimFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getUserEcomAnimLevel() == 3) {
                    enterAnimFeatureLevel2 = EnterAnimFeatureLevel.LEVEL_ONE;
                }
                if (this.LIZJ.LIZIZ(DegradeScene.GAME) == DegradeSceneLevel.Game.HAPPEN) {
                    enterAnimFeatureLevel2 = EnterAnimFeatureLevel.LEVEL_SMART;
                }
                DegradeSceneLevel degradeSceneLevelLIZIZ = this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_HIGH_LEVEL_ECOM_ANIM);
                DegradeSceneLevel.AudienceExpLevel audienceExpLevel = DegradeSceneLevel.AudienceExpLevel.Degrade;
                if (degradeSceneLevelLIZIZ == audienceExpLevel) {
                    enterAnimFeatureLevel2 = EnterAnimFeatureLevel.LEVEL_ONE;
                }
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_HIGH_LEVEL_ENTER_ANIM) == audienceExpLevel) {
                    enterAnimFeatureLevel2 = EnterAnimFeatureLevel.LEVEL_TWO;
                }
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_DISABLE_HIGH_LEVEL_ENTER) == audienceExpLevel) {
                    return EnterAnimFeatureLevel.LEVEL_THREE;
                }
                return enterAnimFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJII() {
                super.LJII();
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610970rum c1610970rum = C1610970rum.LJ;
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService.registerExpBizListener(C1611040rut.LIZ(c1610970rum), new C1610110rtO(DegradeScene.AUDIENCE_EXP_HIGH_LEVEL_ECOM_ANIM, C1611040rut.LIZ(c1610970rum), this.LJFF)), this.LJII);
                ILiveExpMiddlewareService iLiveExpMiddlewareService2 = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610420rtt c1610420rtt = new C1611030rus() { // from class: X.0rtt
                };
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService2.registerExpBizListener(c1610420rtt, new C1610110rtO(DegradeScene.AUDIENCE_EXP_HIGH_LEVEL_ENTER_ANIM, c1610420rtt, this.LJFF)), this.LJII);
                ILiveExpMiddlewareService iLiveExpMiddlewareService3 = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610360rtn c1610360rtn = new C1611030rus() { // from class: X.0rtn
                };
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService3.registerExpBizListener(c1610360rtn, new C1610110rtO(DegradeScene.AUDIENCE_EXP_DISABLE_HIGH_LEVEL_ENTER, c1610360rtn, this.LJFF)), this.LJII);
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r9) {
                EnterAnimFeatureLevel level = (EnterAnimFeatureLevel) r9;
                Intrinsics.checkNotNullParameter(level, "level");
                int i = C1610130rtQ.LIZ[level.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return new C1604020rjZ(false, false, false, false, false, 31);
                            }
                            return new C1604020rjZ(false, false, false, false, new SSettingKey<C1610390rtq>() { // from class: X.0rtg
                                {
                                    new C1610390rtq(false);
                                    new C1610390rtq(false);
                                }
                            }.getValue().LIZ(), 15);
                        }
                        return new C1604020rjZ(true, true, true, true, false, 16);
                    }
                    return new C1604020rjZ(true, true, false, false, false, 28);
                }
                return new C1604020rjZ(true, false, false, false, false, 30);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(enterAnimFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(enterAnimFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                Intrinsics.checkNotNullParameter(r4, "degradeRequester");
                this.LJFF = r4;
                this.LJI = DegradeFeature.ENTER_ANIM;
                this.LJII = new CompositeDisposable();
            }
        };
        this.LIZIZ = r10;
        final HotCommentFeatureLevel hotCommentFeatureLevel = HotCommentFeatureLevel.LEVEL_DEFAULT;
        ?? r9 = new AbstractC1609920rt5<C1597560rZ9, HotCommentFeatureLevel>(hotCommentFeatureLevel, c1609900rt3, r4) { // from class: X.0rtF
            public final InterfaceC1610260rtd LJFF;
            public final DegradeFeature LJI;
            public final CompositeDisposable LJII;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJI;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJI() {
                super.LJI();
                this.LJII.clear();
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                HotCommentFeatureLevel hotCommentFeatureLevel2 = HotCommentFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getHotCommentDegradeLevel() == 2) {
                    hotCommentFeatureLevel2 = HotCommentFeatureLevel.LEVEL_ONE;
                }
                if (this.LIZJ.LIZIZ(DegradeScene.GAME) == DegradeSceneLevel.Game.HAPPEN) {
                    hotCommentFeatureLevel2 = HotCommentFeatureLevel.LEVEL_SMART;
                }
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_HOT_COMMENT_TRAY) == DegradeSceneLevel.AudienceExpLevel.Degrade) {
                    return HotCommentFeatureLevel.LEVEL_TWO;
                }
                return hotCommentFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJII() {
                InterfaceC1702406ep<InterfaceC1455860nsb> interfaceC1702406epDl1;
                InterfaceC1455860nsb value;
                Disposable disposableMO0;
                super.LJII();
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610340rtl c1610340rtl = new C1611030rus() { // from class: X.0rtl
                };
                DegradeScene degradeScene = DegradeScene.AUDIENCE_EXP_HOT_COMMENT_TRAY;
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService.registerExpBizListener(c1610340rtl, new C1610110rtO(degradeScene, c1610340rtl, this.LJFF)), this.LJII);
                if (C1455840nsZ.LIZ()) {
                    C1610110rtO c1610110rtO = new C1610110rtO(degradeScene, c1610340rtl, this.LJFF);
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702406epDl1 = roomContextLIZLLL.dl1()) != null && (value = interfaceC1702406epDl1.getValue()) != null && (disposableMO0 = value.MO0(AnchorStrategy.StableMode, new C1455990nso(c1610110rtO, new AbstractC1455930nsi() { // from class: X.0nsj
                    }))) != null) {
                        RxUtilKt.LIZIZ(disposableMO0, this.LJII);
                    }
                }
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r5) {
                HotCommentFeatureLevel level = (HotCommentFeatureLevel) r5;
                Intrinsics.checkNotNullParameter(level, "level");
                int i = C1610160rtT.LIZ[level.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return new C1597560rZ9(false, 3);
                        }
                        return new C1597560rZ9(new SSettingKey<C1610380rtp>() { // from class: X.0rti
                            {
                                new C1610380rtp(false);
                                new C1610380rtp(false);
                            }
                        }.getValue().LIZ(), 1);
                    }
                    return new C1597560rZ9(false, 2);
                }
                return new C1597560rZ9(true, 1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(hotCommentFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(hotCommentFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                Intrinsics.checkNotNullParameter(r4, "degradeRequester");
                this.LJFF = r4;
                this.LJI = DegradeFeature.HOT_COMMENT_TRAY;
                this.LJII = new CompositeDisposable();
            }
        };
        this.LIZJ = r9;
        C1610080rtL c1610080rtL = new C1610080rtL(TapLikeFeatureLevel.LEVEL_DEFAULT, c1609900rt3);
        this.LIZLLL = c1610080rtL;
        final FlowLikeFeatureLevel flowLikeFeatureLevel = FlowLikeFeatureLevel.LEVEL_DEFAULT;
        ?? r7 = new AbstractC1609920rt5<C1608680rr5, FlowLikeFeatureLevel>(flowLikeFeatureLevel, c1609900rt3, r4) { // from class: X.0rtE
            public final InterfaceC1610260rtd LJFF;
            public final DegradeFeature LJI;
            public final CompositeDisposable LJII;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJI;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJI() {
                super.LJI();
                this.LJII.clear();
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                FlowLikeFeatureLevel flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_DEFAULT;
                DegradeSceneLevel degradeSceneLevelLIZIZ = this.LIZJ.LIZIZ(DegradeScene.PERFORMANCE_FRAME);
                if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getFlowLikeDegradeLevel() == 3) {
                    flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_FIVE;
                } else if (this.LIZJ.LIZ() && this.LIZJ.LIZIZ(DegradeScene.LOW_PERFORMANCE_PHONE) == DegradeSceneLevel.LowPerformancePhone.HAPPEN) {
                    flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_FOUR;
                } else if (this.LIZJ.LIZIZ(DegradeScene.LOW_PERFORMANCE_PHONE) != DegradeSceneLevel.LowPerformancePhone.HAPPEN && degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.ANCHOR_OVERHEAT) {
                    if (degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.LEVEL_TWO && degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.LOW_BATTERY) {
                        if (degradeSceneLevelLIZIZ == DegradeSceneLevel.PerformanceFrame.LEVEL_ONE) {
                            flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_ONE;
                        } else if (this.LIZJ.LIZIZ(DegradeScene.GAME) == DegradeSceneLevel.Game.HAPPEN) {
                            flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_SMART;
                        }
                    } else {
                        flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_TWO;
                    }
                } else {
                    flowLikeFeatureLevel2 = FlowLikeFeatureLevel.LEVEL_THREE;
                }
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_LIKE_FLOW) == DegradeSceneLevel.AudienceExpLevel.Degrade) {
                    return FlowLikeFeatureLevel.LEVEL_FIVE;
                }
                return flowLikeFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJII() {
                InterfaceC1702406ep<InterfaceC1455860nsb> interfaceC1702406epDl1;
                InterfaceC1455860nsb value;
                Disposable disposableMO0;
                super.LJII();
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610430rtu c1610430rtu = new C1611030rus() { // from class: X.0rtu
                };
                DegradeScene degradeScene = DegradeScene.AUDIENCE_EXP_LIKE_FLOW;
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService.registerExpBizListener(c1610430rtu, new C1610110rtO(degradeScene, c1610430rtu, this.LJFF)), this.LJII);
                if (C1455840nsZ.LIZ()) {
                    C1610110rtO c1610110rtO = new C1610110rtO(degradeScene, c1610430rtu, this.LJFF);
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702406epDl1 = roomContextLIZLLL.dl1()) != null && (value = interfaceC1702406epDl1.getValue()) != null && (disposableMO0 = value.MO0(AnchorStrategy.StableMode, new C1455990nso(c1610110rtO, new AbstractC1455930nsi() { // from class: X.0nsk
                    }))) != null) {
                        RxUtilKt.LIZIZ(disposableMO0, this.LJII);
                    }
                }
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r92) {
                FlowLikeFeatureLevel level = (FlowLikeFeatureLevel) r92;
                Intrinsics.checkNotNullParameter(level, "level");
                switch (C1609990rtC.LIZ[level.ordinal()]) {
                    case 1:
                        return new C1608680rr5(false, true, 500L, false, 9);
                    case 2:
                        return new C1608680rr5(false, true, 1000L, false, 9);
                    case 3:
                        return new C1608680rr5(false, false, 0L, true, 7);
                    case 4:
                        return new C1608680rr5(false, true, 0L, true, 5);
                    case 5:
                        return new C1608680rr5(true, false, 0L, false, 14);
                    case 6:
                        C1610320rtj value = new SSettingKey<C1610320rtj>() { // from class: X.0rth
                            {
                                new C1610320rtj(false, 200L);
                                new C1610320rtj(false, 200L);
                            }
                        }.getValue();
                        return new C1608680rr5(false, value.LIZ(), value.LIZIZ(), false, 9);
                    default:
                        return new C1608680rr5(false, false, 0L, false, 15);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(flowLikeFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(flowLikeFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                Intrinsics.checkNotNullParameter(r4, "degradeRequester");
                this.LJFF = r4;
                this.LJI = DegradeFeature.HOT_COMMENT_TRAY;
                this.LJII = new CompositeDisposable();
            }
        };
        this.LJ = r7;
        final CommentCarnivalFeatureLevel commentCarnivalFeatureLevel = CommentCarnivalFeatureLevel.LEVEL_DEFAULT;
        ?? r13 = new AbstractC1609920rt5<C1599340rc1, CommentCarnivalFeatureLevel>(commentCarnivalFeatureLevel, c1609900rt3, r4) { // from class: X.0rtH
            public final InterfaceC1610260rtd LJFF;
            public final DegradeFeature LJI;
            public final CompositeDisposable LJII;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJI;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJI() {
                super.LJI();
                this.LJII.clear();
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                CommentCarnivalFeatureLevel commentCarnivalFeatureLevel2 = CommentCarnivalFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_COMMENT_CARNIVAL) == DegradeSceneLevel.AudienceExpLevel.Degrade) {
                    return CommentCarnivalFeatureLevel.LEVEL_ONE;
                }
                return commentCarnivalFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJII() {
                super.LJII();
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610330rtk c1610330rtk = new C1611030rus() { // from class: X.0rtk
                };
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService.registerExpBizListener(c1610330rtk, new C1610110rtO(DegradeScene.AUDIENCE_EXP_COMMENT_CARNIVAL, c1610330rtk, this.LJFF)), this.LJII);
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r3) {
                CommentCarnivalFeatureLevel level = (CommentCarnivalFeatureLevel) r3;
                Intrinsics.checkNotNullParameter(level, "level");
                if (C1610190rtW.LIZ[level.ordinal()] == 1) {
                    return new C1599340rc1(false);
                }
                return new C1599340rc1(true);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commentCarnivalFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(commentCarnivalFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                Intrinsics.checkNotNullParameter(r4, "degradeRequester");
                this.LJFF = r4;
                this.LJI = DegradeFeature.COMMENT_CARNIVAL;
                this.LJII = new CompositeDisposable();
            }
        };
        this.LJFF = r13;
        final PublicScreenFeatureLevel publicScreenFeatureLevel = PublicScreenFeatureLevel.LEVEL_DEFAULT;
        ?? r12 = new AbstractC1609920rt5<C1591590rPW, PublicScreenFeatureLevel>(publicScreenFeatureLevel, c1609900rt3, r4) { // from class: X.0rtI
            public final InterfaceC1610260rtd LJFF;
            public final DegradeFeature LJI;
            public final CompositeDisposable LJII;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJI;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJI() {
                super.LJI();
                this.LJII.clear();
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                PublicScreenFeatureLevel publicScreenFeatureLevel2 = PublicScreenFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_PUBLIC_SCREEN_ANIM) == DegradeSceneLevel.AudienceExpLevel.Degrade) {
                    return PublicScreenFeatureLevel.LEVEL_ONE;
                }
                return publicScreenFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJII() {
                super.LJII();
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610370rto c1610370rto = new C1611030rus() { // from class: X.0rto
                };
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService.registerExpBizListener(c1610370rto, new C1610110rtO(DegradeScene.AUDIENCE_EXP_PUBLIC_SCREEN_ANIM, c1610370rto, this.LJFF)), this.LJII);
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r3) {
                PublicScreenFeatureLevel level = (PublicScreenFeatureLevel) r3;
                Intrinsics.checkNotNullParameter(level, "level");
                if (C1610200rtX.LIZ[level.ordinal()] == 1) {
                    return new C1591590rPW(1);
                }
                return new C1591590rPW(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(publicScreenFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(publicScreenFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                Intrinsics.checkNotNullParameter(r4, "degradeRequester");
                this.LJFF = r4;
                this.LJI = DegradeFeature.PUBLIC_SCREEN;
                this.LJII = new CompositeDisposable();
            }
        };
        this.LJI = r12;
        final PortraitDanmakuFeatureLevel portraitDanmakuFeatureLevel = PortraitDanmakuFeatureLevel.LEVEL_DEFAULT;
        ?? r2 = new AbstractC1609920rt5<C1598150ra6, PortraitDanmakuFeatureLevel>(portraitDanmakuFeatureLevel, c1609900rt3, r4) { // from class: X.0rtG
            public final InterfaceC1610260rtd LJFF;
            public final DegradeFeature LJI;
            public final CompositeDisposable LJII;

            @Override // X.AbstractC1609920rt5
            public final DegradeFeature LIZLLL() {
                return this.LJI;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJI() {
                super.LJI();
                this.LJII.clear();
            }

            @Override // X.AbstractC1609920rt5
            public final Enum LJ() {
                PortraitDanmakuFeatureLevel portraitDanmakuFeatureLevel2 = PortraitDanmakuFeatureLevel.LEVEL_DEFAULT;
                if (this.LIZJ.LIZIZ(DegradeScene.AUDIENCE_EXP_PORTRAIT_DANMAKU) == DegradeSceneLevel.AudienceExpLevel.Degrade) {
                    return PortraitDanmakuFeatureLevel.LEVEL_ONE;
                }
                return portraitDanmakuFeatureLevel2;
            }

            @Override // X.AbstractC1609920rt5
            public final void LJII() {
                InterfaceC1702406ep<InterfaceC1455860nsb> interfaceC1702406epDl1;
                InterfaceC1455860nsb value;
                Disposable disposableMO0;
                super.LJII();
                ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.LJIIJ(ILiveExpOptService.class);
                C1610350rtm c1610350rtm = new C1611030rus() { // from class: X.0rtm
                };
                DegradeScene degradeScene = DegradeScene.AUDIENCE_EXP_PORTRAIT_DANMAKU;
                RxUtilKt.LIZIZ(iLiveExpMiddlewareService.registerExpBizListener(c1610350rtm, new C1610110rtO(degradeScene, c1610350rtm, this.LJFF)), this.LJII);
                if (C1455840nsZ.LIZ()) {
                    C1610110rtO c1610110rtO = new C1610110rtO(degradeScene, c1610350rtm, this.LJFF);
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702406epDl1 = roomContextLIZLLL.dl1()) != null && (value = interfaceC1702406epDl1.getValue()) != null && (disposableMO0 = value.MO0(AnchorStrategy.StableMode, new C1455990nso(c1610110rtO, new AbstractC1455930nsi() { // from class: X.0nsl
                    }))) != null) {
                        RxUtilKt.LIZIZ(disposableMO0, this.LJII);
                    }
                }
            }

            @Override // X.AbstractC1609920rt5
            public final InterfaceC1591640rPb LIZJ(Enum r42) {
                PortraitDanmakuFeatureLevel level = (PortraitDanmakuFeatureLevel) r42;
                Intrinsics.checkNotNullParameter(level, "level");
                if (C1610210rtY.LIZ[level.ordinal()] == 1) {
                    return new C1598150ra6(true, true, false);
                }
                return new C1598150ra6(true, true, true);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(portraitDanmakuFeatureLevel, c1609900rt3);
                Intrinsics.checkNotNullParameter(portraitDanmakuFeatureLevel, "curFeatureLevel");
                Intrinsics.checkNotNullParameter(c1609900rt3, "statusHolder");
                Intrinsics.checkNotNullParameter(r4, "degradeRequester");
                this.LJFF = r4;
                this.LJI = DegradeFeature.PORARAIT_DANMAKU;
                this.LJII = new CompositeDisposable();
            }
        };
        this.LJII = r2;
        C1609840rsx c1609840rsx = new C1609840rsx(EnterRoomDurationFeatureLevel.OutEnterRoomDuration, c1609900rt3);
        this.LJIIIIZZ = c1609840rsx;
        Map<DegradeScene, List<AbstractC1609920rt5<?, ?>>> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(DegradeScene.AUDIENCE_EXP_DISABLE_HIGH_LEVEL_ENTER, CollectionsKt__CollectionsJVMKt.listOf(r10)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_HIGH_LEVEL_ENTER_ANIM, CollectionsKt__CollectionsJVMKt.listOf(r10)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_HIGH_LEVEL_ECOM_ANIM, CollectionsKt__CollectionsJVMKt.listOf(r10)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_HOT_COMMENT_TRAY, CollectionsKt__CollectionsJVMKt.listOf(r9)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_PORTRAIT_DANMAKU, CollectionsKt__CollectionsJVMKt.listOf(r2)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_LIKE_FLOW, CollectionsKt__CollectionsJVMKt.listOf(r7)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_COMMENT_CARNIVAL, CollectionsKt__CollectionsJVMKt.listOf(r13)), TuplesKt.to(DegradeScene.AUDIENCE_EXP_PUBLIC_SCREEN_ANIM, CollectionsKt__CollectionsJVMKt.listOf(r12)), TuplesKt.to(DegradeScene.ENTER_ROOM_DURATION, CollectionsKt__CollectionsJVMKt.listOf(c1609840rsx)), TuplesKt.to(DegradeScene.PERFORMANCE_FRAME, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1609920rt5[]{c1610080rtL, r7})), TuplesKt.to(DegradeScene.ECOM, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1609920rt5[]{c1610080rtL, r7, r9, r10})), TuplesKt.to(DegradeScene.LOW_PERFORMANCE_PHONE, CollectionsKt__CollectionsJVMKt.listOf(r7)), TuplesKt.to(DegradeScene.STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE, CollectionsKt__CollectionsJVMKt.listOf(r7)), TuplesKt.to(DegradeScene.STRATEGY_PLATFORM_TAP_LIKE_DEGRADE, CollectionsKt__CollectionsJVMKt.listOf(c1610080rtL)), TuplesKt.to(DegradeScene.GAME, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1609920rt5[]{c1610080rtL, r7, r10, c1609840rsx, r9})));
        this.LJIIIZ = mapMapOf;
        this.LJIIJ = CollectionsKt___CollectionsKt.toSet(CollectionsKt__IterablesKt.flatten(mapMapOf.values()));
    }

    @Override // X.InterfaceC1602690rhQ
    public final void LIZ(final C1609910rt4 request, Map<String, String> extraInfo) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        C1609890rt2.LIZ(request);
        C1609880rt1.LIZ(request, extraInfo);
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0rtR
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
