package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06Nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1641006Nx extends C1627510sLS {
    public static final C06HH h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final NextLiveData<Boolean> e;
    public final C951570alE f;
    public final C951570alE g;

    @JvmStatic
    public static final C1641006Nx dl1() {
        h.getClass();
        return C06HH.LIZ();
    }

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, i[0]);
    }

    public final InterfaceC1162204Zt<String> al1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, i[4]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, i[2]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, i[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1641006Nx.class, "castScreenMode", "getCastScreenMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1641006Nx.class, "needReturnSearchView", "getNeedReturnSearchView()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1641006Nx.class, "needReturnGuideView", "getNeedReturnGuideView()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1641006Nx.class, "replayShowDanmaku", "getReplayShowDanmaku()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1641006Nx.class, "jumpSchema", "getJumpSchema()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        h = new C06HH();
    }

    public C1641006Nx() {
        int iHashCode;
        Boolean bool = Boolean.FALSE;
        this.b = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = new NextLiveData<>();
        this.f = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        StringBuilder sb = StringBuilderCache.get();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            iHashCode = roomContextLIZLLL.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("CastScreenViewModel");
        C183Q.LIZ(StringBuilderCache.release(sb), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1641006Nx(com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            r7 = this;
            r7.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0 = 332(0x14c, float:4.65E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r0
            X.0alE r0 = X.C1606420rnR.LIZ(r7, r1, r0)
            r7.b = r0
            r0 = 332(0x14c, float:4.65E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r0
            X.0alE r0 = X.C1606420rnR.LIZ(r7, r1, r0)
            r7.c = r0
            r0 = 332(0x14c, float:4.65E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r0
            X.0alE r0 = X.C1606420rnR.LIZ(r7, r1, r0)
            r7.d = r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = new com.bytedance.ies.sdk.widgets.NextLiveData
            r0.<init>()
            r7.e = r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0 = 332(0x14c, float:4.65E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r0
            X.0alE r0 = X.C1606420rnR.LIZ(r7, r1, r0)
            r7.f = r0
            java.lang.String r1 = ""
            r0 = 332(0x14c, float:4.65E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r0
            X.0alE r0 = X.C1606420rnR.LIZ(r7, r1, r0)
            r7.g = r0
            r6 = 0
            java.lang.String r5 = "CastScreenViewModel"
            if (r8 == 0) goto L7d
            X.06HH r0 = X.C1641006Nx.h
            r0.getClass()
            X.05y3 r0 = com.bytedance.android.livesdk.chatroom.VSDataContext.f6253m
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.VSDataContext r0 = X.C1566805y3.LIZIZ(r8)
            r1 = 1
            if (r0 == 0) goto L76
            boolean r0 = r0.LLFZ()
            if (r0 != r1) goto L76
        L72:
            X.C183Q.LIZ(r5, r7)
            return
        L76:
            X.06iX r0 = X.C1756906nc.LIZLLL(r8)
            if (r0 == 0) goto L7d
            goto L72
        L7d:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r8, r1, r0)
            if (r0 == 0) goto L90
            int r6 = r0.hashCode()
        L90:
            r4.append(r6)
            r4.append(r5)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1641006Nx.<init>(com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
