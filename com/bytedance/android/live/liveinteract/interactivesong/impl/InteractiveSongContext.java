package com.bytedance.android.live.liveinteract.interactivesong.impl;

import X.C0A8P;
import X.C0CID;
import X.C0CIO;
import X.C0QBD;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC306530BtA;
import X.InterfaceC644870PBa;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongSingState;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.live.datacontext.ConstantKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class InteractiveSongContext extends C1627510sLS {
    public static final C0CID x;
    public static final /* synthetic */ KProperty<Object>[] y;
    public static final ConcurrentHashMap<String, C0QBD> z;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final Lazy f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5883m;
    public final C951570alE n;
    public final Lazy o;
    public final Lazy p;
    public final ConcurrentHashMap<String, Integer> q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public String f5884t;
    public C0A8P u;
    public long v;
    public boolean w;

    public final InterfaceC1162204Zt<List<Long>> Zk1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, y[7]);
    }

    public final InterfaceC1162204Zt<List<Long>> al1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, y[9]);
    }

    public final ConcurrentHashMap<String, C0CIO> bl1() {
        return (ConcurrentHashMap) this.o.getValue();
    }

    public final InterfaceC1702406ep<InterfaceC306530BtA> cl1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, y[1]);
    }

    public final InterfaceC644870PBa dl1() {
        return (InterfaceC644870PBa) this.f.getValue();
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, y[3]);
    }

    public final InterfaceC1162204Zt<String> hl1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, y[12]);
    }

    public final InterfaceC1702306eo<Boolean> il1() {
        return (InterfaceC1702306eo) this.b.LIZ(this, y[0]);
    }

    public final InterfaceC1162204Zt<Boolean> jl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, y[4]);
    }

    public final InterfaceC1162204Zt<Boolean> kl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, y[2]);
    }

    public final int el1() {
        Integer num = this.q.get(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        if (num != null) {
            return num.intValue();
        }
        return RequestSongSingState.STATE_NOSING.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractiveSongContext.class, "isFeed", "isFeed()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractiveSongContext.class, "interactiveSongWidget", "getInteractiveSongWidget()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractiveSongContext.class, "isShowPlayer", "isShowPlayer()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InteractiveSongContext.class, "showOrderSingStage", "getShowOrderSingStage()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InteractiveSongContext.class, "isOpenInteractiveSong", "isOpenInteractiveSong()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InteractiveSongContext.class, "currentPlayMode", "getCurrentPlayMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InteractiveSongContext.class, "isHaveCurrentPlayMode", "isHaveCurrentPlayMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InteractiveSongContext.class, "currentGiftIdList", "getCurrentGiftIdList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InteractiveSongContext.class, "currentGiftNumList", "getCurrentGiftNumList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InteractiveSongContext.class, "currentTestGiftIdList", "getCurrentTestGiftIdList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InteractiveSongContext.class, "currentTestGiftNumList", "getCurrentTestGiftNumList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InteractiveSongContext.class, "showGiftInfo", "getShowGiftInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InteractiveSongContext.class, "singingGuestId", "getSingingGuestId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InteractiveSongContext.class, "isSeatEnlarge", "isSeatEnlarge()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
        x = new C0CID();
        z = new ConcurrentHashMap<>();
    }

    public InteractiveSongContext() {
        Boolean bool = Boolean.FALSE;
        this.b = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(128));
        this.g = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f5883m = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(NitaOptAB.OPEN_ALL));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(129));
        this.q = new ConcurrentHashMap<>();
        this.r = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final int gl1(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Integer num = this.q.get(userId);
        if (num == null) {
            this.q.put(userId, Integer.valueOf(RequestSongSingState.STATE_NOSING.getValue()));
            return RequestSongSingState.STATE_NOSING.getValue();
        }
        return num.intValue();
    }
}
