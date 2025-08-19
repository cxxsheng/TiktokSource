package X;

import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1E2J, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E2J extends C1627510sLS {
    public static final C1E2K l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f4762m;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE h = C1606420rnR.LIZ(this, IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.Unknown, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE i = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE k = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<InterfaceC2381851I5s> Zk1() {
        return (InterfaceC1162704Zy) this.j.LIZ(this, f4762m[8]);
    }

    public final InterfaceC1162704Zy<InterfaceC1580430r7W> al1() {
        return (InterfaceC1162704Zy) this.k.LIZ(this, f4762m[9]);
    }

    public final InterfaceC1162704Zy<IRoomChannelRtcExtInfo> bl1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, f4762m[3]);
    }

    public final InterfaceC1162204Zt<IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole> cl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, f4762m[6]);
    }

    public final InterfaceC1162204Zt<Long> dl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, f4762m[1]);
    }

    public final InterfaceC1702406ep<InterfaceC2381841I5r> el1() {
        return (InterfaceC1702406ep) this.b.LIZ(this, f4762m[0]);
    }

    public final InterfaceC1162204Zt<Long> getChannelId() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, f4762m[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1E2J.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1E2J.class, "roomId", "getRoomId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1E2J.class, "channelId", "getChannelId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1E2J.class, "currentRtcInfo", "getCurrentRtcInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1E2J.class, "currentRtcEngineConfig", "getCurrentRtcEngineConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1E2J.class, "currentUserLinkStatus", "getCurrentUserLinkStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C1E2J.class, "currentUserRtcRole", "getCurrentUserRtcRole()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C1E2J.class, "joinedTime", "getJoinedTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C1E2J.class, "chatChannel", "getChatChannel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C1E2J.class, "chatChannelManager", "getChatChannelManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        f4762m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
        l = new C1E2K();
    }
}
