package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1709906g2 extends C1627510sLS {
    public static final C1709406fx k;
    public static final /* synthetic */ KProperty<Object>[] l;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE h = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE i = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE j = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public final InterfaceC1162204Zt<Long> Zk1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, l[5]);
    }

    public final InterfaceC1162704Zy<InterfaceC1708806fr> al1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, l[0]);
    }

    public final InterfaceC1702406ep<InterfaceC1608350rqY> bl1() {
        return (InterfaceC1702406ep) this.j.LIZ(this, l[8]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, l[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1709906g2.class, "diggWidget", "getDiggWidget()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1709906g2.class, "avatarAnimationController", "getAvatarAnimationController()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1709906g2.class, "heartAnimationController", "getHeartAnimationController()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1709906g2.class, "thankAnimationController", "getThankAnimationController()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1709906g2.class, "diggCountFlipperLayoutController", "getDiggCountFlipperLayoutController()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1709906g2.class, "diggTime", "getDiggTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C1709906g2.class, "inDoubleLike", "getInDoubleLike()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C1709906g2.class, "vsLiveRoomDiggCountAnim", "getVsLiveRoomDiggCountAnim()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C1709906g2.class, "doubleLikeManager", "getDoubleLikeManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        k = new C1709406fx();
    }

    public C1709906g2() {
        IBaseDiggService iBaseDiggService;
        InterfaceC1608350rqY interfaceC1608350rqYProvideDoubleLikeManager;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (iBaseDiggService = (IBaseDiggService) ServiceManager.getService(IBaseDiggService.class)) != null && (interfaceC1608350rqYProvideDoubleLikeManager = iBaseDiggService.provideDoubleLikeManager(middlewareRoomContextLIZ)) != null) {
            bl1().LIZLLL(interfaceC1608350rqYProvideDoubleLikeManager);
        }
    }
}
