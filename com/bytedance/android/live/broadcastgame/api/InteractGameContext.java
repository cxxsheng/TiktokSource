package com.bytedance.android.live.broadcastgame.api;

import X.C0CHH;
import X.C1460310nzm;
import X.C1460750o0U;
import X.C1465090o7U;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AObjectS509S0100000_30;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public abstract class InteractGameContext extends C1627510sLS {
    public static final Companion o;
    public static final /* synthetic */ KProperty<Object>[] p;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public Function0<Unit> i;
    public boolean j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5709m;
    public final C951570alE n;

    public static final class Companion {
        @JvmStatic
        public static InteractGameContext LIZJ() {
            return (InteractGameContext) C183P.LJ(InteractGameContext.class, "InteractGameContext");
        }

        @JvmStatic
        public static boolean LIZ() {
            boolean zLIZ = C1460310nzm.LIZ.getValue().LIZ();
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && interactGameContextLIZJ.j && zLIZ) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public static boolean LIZLLL() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162204ZtGl1 = interactGameContextLIZJ.gl1()) != null) {
                return interfaceC1162204ZtGl1.getValue().booleanValue();
            }
            return false;
        }

        @JvmStatic
        public static boolean LJ() {
            InterfaceC1162304Zu interfaceC1162304Zu;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactGameContextLIZJ.d.LIZ(interactGameContextLIZJ, InteractGameContext.p[2])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public static boolean LJFF() {
            InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
            C1460750o0U value;
            String str;
            InteractID interactID;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null && (str = value.LIZ) != null && str.length() > 0) {
                C1460750o0U value2 = interactGameContextLIZJ.bl1().getValue();
                if (value2 != null) {
                    interactID = value2.LIZJ;
                } else {
                    interactID = null;
                }
                if (interactID == InteractID.OpenGame) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @JvmStatic
        public static boolean LJI() {
            InteractID interactID;
            InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
            C1460750o0U value;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (LJIIIIZZ()) {
                if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
                    interactID = value.LIZJ;
                } else {
                    interactID = null;
                }
                if (interactID == InteractID.OpenMicroApp) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @JvmStatic
        public static boolean LJII() {
            InteractID interactID;
            InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
            C1460750o0U value;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (LJIIIIZZ()) {
                if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
                    interactID = value.LIZJ;
                } else {
                    interactID = null;
                }
                if (interactID == InteractID.OpenMicroGame) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @JvmStatic
        public static boolean LJIIIIZZ() {
            InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
            C1460750o0U value;
            String str;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ == null || (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) == null || (value = interfaceC1162704ZyBl1.getValue()) == null || (str = value.LIZ) == null || str.length() <= 0) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public static boolean LJIIJ() {
            InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
            C1460750o0U value;
            String str;
            InteractID interactID;
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null && (str = value.LIZ) != null && str.length() > 0) {
                C1460750o0U value2 = interactGameContextLIZJ.bl1().getValue();
                if (value2 != null) {
                    interactID = value2.LIZJ;
                } else {
                    interactID = null;
                }
                if (interactID == InteractID.SonicMiniGame) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @JvmStatic
        public static boolean LJIIIZ(String appId) {
            String str;
            InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
            C1460750o0U value;
            Intrinsics.checkNotNullParameter(appId, "appId");
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            return Intrinsics.areEqual(str, appId);
        }

        @JvmStatic
        public static void LIZIZ(Function0 action) {
            boolean zBooleanValue;
            Observable<Boolean> observableOnValueChanged;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
            Intrinsics.checkNotNullParameter(action, "action");
            InteractGameContext interactGameContextLIZJ = LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162204ZtHl12 = interactGameContextLIZJ.hl1()) != null) {
                zBooleanValue = interfaceC1162204ZtHl12.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            Observable observableJust = Observable.just(Boolean.valueOf(zBooleanValue));
            InteractGameContext interactGameContextLIZJ2 = LIZJ();
            if (interactGameContextLIZJ2 != null && (interfaceC1162204ZtHl1 = interactGameContextLIZJ2.hl1()) != null) {
                observableOnValueChanged = interfaceC1162204ZtHl1.onValueChanged();
            } else {
                observableOnValueChanged = null;
            }
            Observable observableMerge = Observable.merge(observableJust, observableOnValueChanged);
            final AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(46);
            Observable observableTake = observableMerge.filter(new Predicate(aFLambdaS356S0000000_4) { // from class: X.0msC
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS356S0000000_4, "function");
                    this.a = aFLambdaS356S0000000_4;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).take(1L);
            Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
            RxUtilKt.LJII(observableTake, new ALambdaS896S0100000_12(action, (Function0<Unit>) 32));
        }
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, p[8]);
    }

    public final InterfaceC1162704Zy<C1460750o0U> bl1() {
        return (InterfaceC1162704Zy) this.g.LIZ(this, p[5]);
    }

    public final InterfaceC1162704Zy<C0CHH> cl1() {
        return (InterfaceC1162704Zy) this.f5709m.LIZ(this, p[9]);
    }

    public final InterfaceC1162704Zy<Boolean> dl1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, p[1]);
    }

    public final InterfaceC1162704Zy<C1465090o7U> el1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, p[3]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, p[6]);
    }

    public final InterfaceC1162204Zt<Boolean> gl1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, p[0]);
    }

    public final InterfaceC1162204Zt<Boolean> hl1() {
        return (InterfaceC1162204Zt) this.n.LIZ(this, p[10]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractGameContext.class, "isPlayingGame", "isPlayingGame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractGameContext.class, "hasOpenGameLaunch", "getHasOpenGameLaunch()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractGameContext.class, "hasDebugFloatBallShow", "getHasDebugFloatBallShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InteractGameContext.class, "openGameLaunchResult", "getOpenGameLaunchResult()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InteractGameContext.class, "openGameLaunchProgress", "getOpenGameLaunchProgress()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InteractGameContext.class, "currentOpenPlatformAppInfo", "getCurrentOpenPlatformAppInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InteractGameContext.class, "panelShowing", "getPanelShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InteractGameContext.class, "xplayRunning", "getXplayRunning()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InteractGameContext.class, "clearScreen", "getClearScreen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InteractGameContext.class, "gameOpenInfo", "getGameOpenInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InteractGameContext.class, "isXPlayGameSessionRunning", "isXPlayGameSessionRunning()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        o = new Companion();
    }

    public InteractGameContext() {
        Boolean bool = Boolean.FALSE;
        this.b = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.h = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5709m = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    @JvmStatic
    public static final void Zk1(AObjectS509S0100000_30 block) {
        o.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        InteractGameContext interactGameContextLIZJ = Companion.LIZJ();
        if (interactGameContextLIZJ != null) {
            interactGameContextLIZJ.i = new ALambdaS555S0200000_30((Function0) block, (Function0<Unit>) interactGameContextLIZJ, (InteractGameContext) 24);
        }
    }
}
