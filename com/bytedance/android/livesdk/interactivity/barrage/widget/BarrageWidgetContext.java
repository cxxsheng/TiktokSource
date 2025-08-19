package com.bytedance.android.livesdk.interactivity.barrage.widget;

import X.C06AH;
import X.C1552605vl;
import X.C1585160rF9;
import X.C1594060rTV;
import X.C1599150rbi;
import X.C1599510rcI;
import X.C1600300rdZ;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.C961520b1H;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1599330rc0;
import X.InterfaceC1599400rc7;
import X.InterfaceC1702406ep;
import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class BarrageWidgetContext extends C1627510sLS implements InterfaceC1599400rc7 {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final C951570alE A;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE h = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE i = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE k = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE l = C1606420rnR.LIZ(this, Float.valueOf(1.0f), AFLambdaS390S0000000_32.get$arr$(332));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6588m = C1606420rnR.LIZ(this, new C1552605vl(), AFLambdaS390S0000000_32.get$arr$(253));
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6589t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public final C951570alE z;

    @Override // X.InterfaceC1599400rc7
    public final boolean k30() {
        return isCleared();
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1702406ep<C1585160rF9> Hd0() {
        return (InterfaceC1702406ep) this.u.LIZ(this, B[19]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<C1552605vl> Nu() {
        return (InterfaceC1162204Zt) this.f6588m.LIZ(this, B[11]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<C961520b1H> S3() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, B[22]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<Boolean> Xk0() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, B[13]);
    }

    public final InterfaceC1162704Zy<C1599150rbi> Zk1() {
        return (InterfaceC1162704Zy) this.k.LIZ(this, B[9]);
    }

    public final InterfaceC1702406ep<C1599510rcI> al1() {
        return (InterfaceC1702406ep) this.h.LIZ(this, B[6]);
    }

    public final InterfaceC1162704Zy<C1600300rdZ> bl1() {
        return (InterfaceC1162704Zy) this.g.LIZ(this, B[5]);
    }

    public final InterfaceC1162204Zt<Float> cl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, B[10]);
    }

    public final InterfaceC1162704Zy<View> dl1() {
        return (InterfaceC1162704Zy) this.j.LIZ(this, B[8]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162704Zy<ChatCarnivalMessage> gs() {
        return (InterfaceC1162704Zy) this.f6589t.LIZ(this, B[18]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<Boolean> jZ0() {
        return (InterfaceC1162204Zt) this.n.LIZ(this, B[12]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<Integer> tV() {
        return (InterfaceC1162204Zt) this.w.LIZ(this, B[21]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1702406ep<InterfaceC1599330rc0> uw0() {
        return (InterfaceC1702406ep) this.z.LIZ(this, B[24]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<Boolean> xH() {
        return (InterfaceC1162204Zt) this.q.LIZ(this, B[15]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162204Zt<Boolean> y2() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, B[14]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1702406ep<C1594060rTV> z21() {
        return (InterfaceC1702406ep) this.v.LIZ(this, B[20]);
    }

    @Override // X.InterfaceC1599400rc7
    public final InterfaceC1162704Zy<String> zD0() {
        return (InterfaceC1162704Zy) this.y.LIZ(this, B[23]);
    }

    public final boolean LLJJIJIIJIL() {
        InterfaceC1591810rPs roomDataContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            return Intrinsics.areEqual(roomDataContext.LLJJIJIIJIL(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isAnchor() {
        InterfaceC1591810rPs roomDataContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            return Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isPortrait() {
        InterfaceC1591810rPs roomDataContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            return Intrinsics.areEqual(roomDataContext.LJJJJZI(), Boolean.TRUE);
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BarrageWidgetContext.class, "textDanmakuSettingConfig", "getTextDanmakuSettingConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BarrageWidgetContext.class, "adminDanmakuSettingConfig", "getAdminDanmakuSettingConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BarrageWidgetContext.class, "giftDanmakuSettingConfig", "getGiftDanmakuSettingConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BarrageWidgetContext.class, "businessDanmakuConfig", "getBusinessDanmakuConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(BarrageWidgetContext.class, "privilegeDanmakuSettingConfig", "getPrivilegeDanmakuSettingConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(BarrageWidgetContext.class, "normalDanmakuSettingConfig", "getNormalDanmakuSettingConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(BarrageWidgetContext.class, "danmakuAlpha", "getDanmakuAlpha()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(BarrageWidgetContext.class, "env", "getEnv()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(BarrageWidgetContext.class, "scrollBarrageView", "getScrollBarrageView()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(BarrageWidgetContext.class, "chatCarnivalStylePicker", "getChatCarnivalStylePicker()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(BarrageWidgetContext.class, "scaleRate", "getScaleRate()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(BarrageWidgetContext.class, "contour", "getContour()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(BarrageWidgetContext.class, "isCarnivalStarted", "isCarnivalStarted()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(BarrageWidgetContext.class, "isWarmingUp", "isWarmingUp()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(BarrageWidgetContext.class, "isInCarnival", "isInCarnival()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(BarrageWidgetContext.class, "isDanmakuVisible", "isDanmakuVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(BarrageWidgetContext.class, "isLandscapeDanmakuVisible", "isLandscapeDanmakuVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(BarrageWidgetContext.class, "isLandscapeCarnivalDisabled", "isLandscapeCarnivalDisabled()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(BarrageWidgetContext.class, "chatCarnivalMessage", "getChatCarnivalMessage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(BarrageWidgetContext.class, "chatCarnivalSyncModel", "getChatCarnivalSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(BarrageWidgetContext.class, "generalCarnivalSyncModel", "getGeneralCarnivalSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(BarrageWidgetContext.class, "waitDanmakuCountEnum", "getWaitDanmakuCountEnum()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(BarrageWidgetContext.class, "waitMessageState", "getWaitMessageState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(BarrageWidgetContext.class, "appData", "getAppData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(BarrageWidgetContext.class, "danmakuCarnivalManager", "getDanmakuCarnivalManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(BarrageWidgetContext.class, "defaultVisibleAlpha", "getDefaultVisibleAlpha()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26};
    }

    public BarrageWidgetContext() {
        boolean z;
        BarrageSetting barrageSettingLIZ;
        BarrageSetting barrageSettingLIZ2;
        Boolean bool = Boolean.FALSE;
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.p = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.q = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        if (C06AH.LIZ().LIZLLL() && (barrageSettingLIZ2 = InterfaceC1584170rDY.LIZLLL.LIZ()) != null && !barrageSettingLIZ2.isCarnivalBarrageOpen()) {
            z = false;
        } else {
            z = true;
        }
        this.r = C1606420rnR.LIZ(this, Boolean.valueOf(z), AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, Boolean.valueOf((!C06AH.LIZ().LIZLLL() || (barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ()) == null || barrageSettingLIZ.isCarnivalBarrageOpen()) ? false : true), AFLambdaS390S0000000_32.get$arr$(332));
        this.f6589t = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.v = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.w = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, new C961520b1H(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.z = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(255));
        this.A = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        al1().LIZLLL(new C1599510rcI(255));
    }
}
