package com.bytedance.android.gamecp.live_impl;

import X.C09WA;
import X.C09YQ;
import X.C0AED;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C19650511ng;
import X.C19701911vy;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.intruducecard2.IntroduceDispatchStrategyV2;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class RoomContext extends C1627510sLS {
    public static final C19650511ng g1;
    public static final /* synthetic */ KProperty<Object>[] p1;
    public boolean A;
    public boolean B;
    public String C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public String H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5516J;
    public JsonObject K;
    public boolean L;
    public boolean L0;
    public final C951570alE M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public JSONObject f5517O;
    public C19701911vy P;
    public String P0;
    public Function1<? super C19701911vy, Unit> Q;
    public long R;
    public long S;
    public boolean T;
    public final C951570alE U;
    public boolean V;
    public String V0;
    public final String W;

    /* renamed from: X, reason: collision with root package name */
    public int f5518X;

    /* renamed from: Y, reason: collision with root package name */
    public String f5519Y;
    public String Z;
    public boolean b;
    public String b1;
    public boolean c;
    public Disposable d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final C951570alE k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f5520m;
    public final C951570alE n;
    public final C951570alE o;
    public int p;
    public IntroduceDispatchStrategyV2 q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5521t;
    public final C951570alE u;
    public final C951570alE v;
    public long w;
    public final C951570alE x;
    public long y;
    public boolean z;

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, p1[0]);
    }

    public final InterfaceC1162204Zt<Map<String, Object>> al1() {
        return (InterfaceC1162204Zt) this.U.LIZ(this, p1[10]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, p1[3]);
    }

    public final InterfaceC1162204Zt<ArrayList<C0AED>> cl1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, p1[4]);
    }

    public final InterfaceC1162204Zt<Map<String, C09YQ>> dl1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, p1[8]);
    }

    public final InterfaceC1162204Zt<IntroduceCardDisplayInfo> el1() {
        return (InterfaceC1162204Zt) this.v.LIZ(this, p1[7]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.f5521t.LIZ(this, p1[5]);
    }

    public final InterfaceC1162704Zy<Boolean> gl1() {
        return (InterfaceC1162704Zy) this.o.LIZ(this, p1[2]);
    }

    public final InterfaceC1162204Zt<Boolean> hl1() {
        return (InterfaceC1162204Zt) this.n.LIZ(this, p1[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RoomContext.class, "hasGetIntroduceCardEnterData", "getHasGetIntroduceCardEnterData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RoomContext.class, "isIntroducingGameManually", "isIntroducingGameManually()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RoomContext.class, "isInResumeStatus", "isInResumeStatus()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RoomContext.class, "manualCloseGameCard", "getManualCloseGameCard()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RoomContext.class, "simplePromoteList", "getSimplePromoteList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RoomContext.class, "userMetaDataFetched", "getUserMetaDataFetched()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RoomContext.class, "userIntroCardConfig", "getUserIntroCardConfig()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RoomContext.class, "userIntroCardDisplayConfig", "getUserIntroCardDisplayConfig()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(RoomContext.class, "userGiftStatusMap", "getUserGiftStatusMap()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(RoomContext.class, "transferPageSchemaResponse", "getTransferPageSchemaResponse()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(RoomContext.class, "injectPreviewData", "getInjectPreviewData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        p1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        g1 = new C19650511ng();
    }

    public RoomContext() {
        Boolean bool = Boolean.FALSE;
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = "";
        this.f5520m = new ArrayList<>();
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(3));
        this.r = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f5521t = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.u = C1606420rnR.LIZ(this, new C09WA(), AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZ(this, new IntroduceCardDisplayInfo(), AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.C = "enter";
        this.D = true;
        this.E = true;
        this.H = 1;
        this.M = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.T = true;
        this.U = C1606420rnR.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.W = "default";
        this.f5518X = -1;
        this.f5519Y = "";
        this.Z = "";
        this.H0 = "";
        this.b1 = "";
    }
}
