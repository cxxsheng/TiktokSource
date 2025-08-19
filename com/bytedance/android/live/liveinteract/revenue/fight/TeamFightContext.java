package com.bytedance.android.live.liveinteract.revenue.fight;

import X.C0C6Q;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C21248617yr;
import X.C306630BtK;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class TeamFightContext extends C1627510sLS implements C0C6Q {
    public static final C306630BtK j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public boolean b;
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(22));
    public final C951570alE f = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;

    @Override // X.C0C6Q
    public final boolean LLLLIL() {
        j.getClass();
        return C306630BtK.LJIIIIZZ();
    }

    public final InterfaceC1162204Zt<Integer> Zk1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, k[3]);
    }

    public final InterfaceC1162204Zt<Integer> al1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, k[1]);
    }

    public final InterfaceC1162204Zt<String> bl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, k[7]);
    }

    @Override // X.C0C6Q
    public final boolean nR() {
        j.getClass();
        return C306630BtK.LJI();
    }

    @Override // X.C0C6Q
    public final ILinkMicTeamFightInfo zT0() {
        return (ILinkMicTeamFightInfo) ((InterfaceC1162304Zu) this.g.LIZ(this, k[5])).getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TeamFightContext.class, "widget", "getWidget()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TeamFightContext.class, "fightStatus", "getFightStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TeamFightContext.class, "stateChangeEffect", "getStateChangeEffect()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TeamFightContext.class, "currentApplyTeam", "getCurrentApplyTeam()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TeamFightContext.class, "fightStartTime", "getFightStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TeamFightContext.class, "teamFightInfo", "getTeamFightInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(TeamFightContext.class, "serverConfig", "getServerConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(TeamFightContext.class, "requestPage", "getRequestPage()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(TeamFightContext.class, "dressId", "getDressId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        j = new C306630BtK();
    }

    public TeamFightContext() {
        C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, C21248617yr.LIZLLL(ILinkMicTeamFightInfo.class), AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.h = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        new LinkedHashMap();
        this.i = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    }
}
