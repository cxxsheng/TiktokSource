package com.bytedance.android.live.liveinteract.revenue.linkroomfight.core;

import X.AbstractC308590BwU;
import X.C0C58;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C21248617yr;
import X.C308630BwY;
import X.C308710Bwg;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC308700Bwf;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.livesdk.chatroom.model.InviteSource;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class LinkRoomFightContext extends C1627510sLS implements InterfaceC308700Bwf {
    public static final C308710Bwg i;
    public static final /* synthetic */ KProperty<Object>[] j;
    public boolean b;
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = C1606420rnR.LIZ(this, C21248617yr.LIZLLL(ILinkMicTeamFightInfo.class), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZ(this, C308630BwY.LIZJ, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g;
    public final C951570alE h;

    public final InterfaceC1162204Zt<ILinkMicTeamFightInfo> Zk1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, j[1]);
    }

    public final InterfaceC1162204Zt<AbstractC308590BwU> al1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, j[2]);
    }

    public static Long bl1() {
        Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry = C0C58.LJIIL().LJIILL;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LinkRoomFightContext.class, "widget", "getWidget()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LinkRoomFightContext.class, "fightInfo", "getFightInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LinkRoomFightContext.class, "fightState", "getFightState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LinkRoomFightContext.class, "linkRoomUpdateContent", "getLinkRoomUpdateContent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(LinkRoomFightContext.class, "stateChangeTransition", "getStateChangeTransition()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(LinkRoomFightContext.class, "requestPage", "getRequestPage()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(LinkRoomFightContext.class, "startFightTimestamp", "getStartFightTimestamp()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(LinkRoomFightContext.class, "dressId", "getDressId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        i = new C308710Bwg();
    }

    public LinkRoomFightContext() {
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(23));
        C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        InviteSource.Companion companion = InviteSource.Companion;
        new LinkedHashMap();
        this.h = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    }
}
