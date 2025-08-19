package com.bytedance.android.livesdk.chatroom.viewmodel;

import X.C1606450rnU;
import X.C1627510sLS;
import X.C275970Aky;
import X.C951570alE;
import X.InterfaceC1616790s4A;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class UserRoomActionContext extends C1627510sLS {
    public static final C275970Aky f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE d = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    public final InterfaceC1616790s4A<Room> Zk1() {
        return (InterfaceC1616790s4A) this.c.LIZ(this, g[1]);
    }

    public final InterfaceC1616790s4A<Boolean> al1() {
        return (InterfaceC1616790s4A) this.e.LIZ(this, g[3]);
    }

    public final InterfaceC1616790s4A<Object> bl1() {
        return (InterfaceC1616790s4A) this.b.LIZ(this, g[0]);
    }

    public final InterfaceC1616790s4A<Boolean> getOnDrawerOpen() {
        return (InterfaceC1616790s4A) this.d.LIZ(this, g[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UserRoomActionContext.class, "onSlide", "getOnSlide()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UserRoomActionContext.class, "onEnterRoom", "getOnEnterRoom()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UserRoomActionContext.class, "onDrawerOpen", "getOnDrawerOpen()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UserRoomActionContext.class, "onLeave", "getOnLeave()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new C275970Aky();
    }
}
