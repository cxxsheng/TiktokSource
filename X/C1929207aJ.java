package X;

import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.07aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1929207aJ extends InteractGameContext {
    public static final C1929307aK w;
    public static final /* synthetic */ KProperty<Object>[] x;
    public final C951570alE q = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE r = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f1271t;
    public final C951570alE u;
    public final C951570alE v;

    @JvmStatic
    public static final C1929207aJ kl1() {
        w.getClass();
        return C1929307aK.LIZ();
    }

    public final InterfaceC1162704Zy<C0CHE> il1() {
        return (InterfaceC1162704Zy) this.r.LIZ(this, x[1]);
    }

    public final InterfaceC1162704Zy<C1464280o6B> jl1() {
        return (InterfaceC1162704Zy) this.q.LIZ(this, x[0]);
    }

    public final InterfaceC1162704Zy<C828130WTw> ll1() {
        return (InterfaceC1162704Zy) this.u.LIZ(this, x[4]);
    }

    public final InterfaceC1162204Zt<Boolean> ml1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, x[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1929207aJ.class, "currentGame", "getCurrentGame()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1929207aJ.class, "anchorCurrentGameIconInfo", "getAnchorCurrentGameIconInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1929207aJ.class, "openInteractGameIconShouldShow", "getOpenInteractGameIconShouldShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1929207aJ.class, "openInteractGameIcon", "getOpenInteractGameIcon()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1929207aJ.class, "gameIntroCardInfo", "getGameIntroCardInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1929207aJ.class, "disableEntrance", "getDisableEntrance()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        w = new C1929307aK();
    }

    public C1929207aJ() {
        Boolean bool = Boolean.FALSE;
        this.s = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f1271t = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
