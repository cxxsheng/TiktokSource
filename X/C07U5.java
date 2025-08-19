package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.07U5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07U5 extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final C951570alE b = C1606420rnR.LIZ(this, new C07UR(PaidSceneEnum.ALL, PaidSceneViewEntry.UNKNOWN), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, PaidSceneState.None.INSTANCE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZ(this, new Triple(-1L, -1L, -1L), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE h = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f1258m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public boolean r;
    public Pair<String, Long> s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, String> f1259t;
    public final JSONObject u;
    public final C951570alE v;
    public final C951570alE w;
    public boolean x;

    public final InterfaceC1162204Zt<String> Zk1() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, y[14]);
    }

    public final InterfaceC1162204Zt<PaidSceneState> al1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, y[1]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.v.LIZ(this, y[16]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.i.LIZ(this, y[7]);
    }

    public final InterfaceC1162204Zt<Boolean> dl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, y[10]);
    }

    public final InterfaceC1162204Zt<Long> el1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, y[5]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, y[9]);
    }

    public final InterfaceC1162704Zy<C1750406mZ> gl1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, y[2]);
    }

    public final InterfaceC1162204Zt<Triple<Long, Long, Long>> hl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, y[3]);
    }

    public final InterfaceC1162204Zt<C07UR> il1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, y[0]);
    }

    public final InterfaceC1162704Zy<C07W3> jl1() {
        return (InterfaceC1162704Zy) this.f1258m.LIZ(this, y[11]);
    }

    public final InterfaceC1162204Zt<Long> kl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, y[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C07U5.class, "sceneStateMachine", "getSceneStateMachine()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C07U5.class, "currentState", "getCurrentState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C07U5.class, "paidTempWatchEndViewState", "getPaidTempWatchEndViewState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C07U5.class, "paidTempWatchRemainTime", "getPaidTempWatchRemainTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C07U5.class, "mTempWatchStartTime", "getMTempWatchStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C07U5.class, "mTempWatchEndTime", "getMTempWatchEndTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C07U5.class, "tempWatchMaskShowDuration", "getTempWatchMaskShowDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C07U5.class, "hasLogPreviewMaskDuration", "getHasLogPreviewMaskDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C07U5.class, "needDeliveryNotice", "getNeedDeliveryNotice()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C07U5.class, "needRefreshStreamMask", "getNeedRefreshStreamMask()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C07U5.class, "hasRoomEnter", "getHasRoomEnter()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C07U5.class, "shareTicketInfo", "getShareTicketInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C07U5.class, "shareTicketAutoGrab", "getShareTicketAutoGrab()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(C07U5.class, "tempWatchCardForceVisible", "getTempWatchCardForceVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(C07U5.class, "cacheTicketIds", "getCacheTicketIds()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(C07U5.class, "shareTicketDialogClose", "getShareTicketDialogClose()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(C07U5.class, "debugMode", "getDebugMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(C07U5.class, "isEntBillFloatWindowShow", "isEntBillFloatWindowShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18};
    }

    public C07U5() {
        Boolean bool = Boolean.FALSE;
        this.i = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f1258m = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.p = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.q = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.r = true;
        this.f1259t = new LinkedHashMap();
        this.u = new JSONObject();
        this.v = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
