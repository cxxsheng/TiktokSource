package X;

import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.host_api.model.intruducecard2.IntroduceDispatchStrategyV2;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.11vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19699211vX extends C1627510sLS {
    public static final C19647211n9 P0;
    public static final /* synthetic */ KProperty<Object>[] V0;
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public boolean H;
    public long H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f3991J;
    public long K;
    public long L;
    public final long L0;
    public String M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public long f3992O;
    public long P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public boolean U;
    public boolean V;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f3993X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f3994Y;
    public IntroduceDispatchStrategyV2 Z;
    public long b;
    public final C951570alE c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public Disposable h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f3995m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f3996t;
    public boolean u;
    public final C951570alE v;
    public final C951570alE w;
    public long x;
    public long y;
    public long z;

    public final InterfaceC1162204Zt<String> al1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, V0[5]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, V0[3]);
    }

    public final InterfaceC1162204Zt<Bundle> cl1() {
        return (InterfaceC1162204Zt) this.w.LIZ(this, V0[18]);
    }

    public final InterfaceC1162204Zt<Boolean> dl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, V0[4]);
    }

    public final InterfaceC1162204Zt<Boolean> el1() {
        return (InterfaceC1162204Zt) this.q.LIZ(this, V0[15]);
    }

    public final InterfaceC1162204Zt<GameIntroduceCardItem> fl1() {
        return (InterfaceC1162204Zt) this.i.LIZ(this, V0[1]);
    }

    public final InterfaceC1162204Zt<Boolean> gl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, V0[0]);
    }

    public final boolean hl1() {
        if (!gl1().getValue().booleanValue() || fl1().getValue().g != IntroduceShowType.AUTO) {
            return false;
        }
        return true;
    }

    public final Map<String, String> Zk1() {
        String str = "active";
        if (C19598611fJ.LIZ.getValue().booleanValue()) {
            if (!this.f3993X) {
                str = "passive";
            }
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration_type", str), TuplesKt.to("active_type", this.W));
        }
        if (!this.f3993X) {
            str = "passive";
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration_type", str), TuplesKt.to("active_type", this.W));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C19699211vX.class, "introduceCardVisible", "getIntroduceCardVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C19699211vX.class, "introduceCardItem", "getIntroduceCardItem()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C19699211vX.class, "waitingItem", "getWaitingItem()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C19699211vX.class, "cardShowWhenEnter", "getCardShowWhenEnter()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C19699211vX.class, "gamePromoteIconShown", "getGamePromoteIconShown()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C19699211vX.class, "autoIntroGameId", "getAutoIntroGameId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C19699211vX.class, "autoIntroGameName", "getAutoIntroGameName()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C19699211vX.class, "needCardPadLinkAnim", "getNeedCardPadLinkAnim()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C19699211vX.class, "gameCardAnimState", "getGameCardAnimState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C19699211vX.class, "gamePadAnimState", "getGamePadAnimState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C19699211vX.class, "gamePadEnterAnimShow", "getGamePadEnterAnimShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C19699211vX.class, "gameCardPadLinkAnimShow", "getGameCardPadLinkAnimShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C19699211vX.class, "updateIntroduceCardItem", "getUpdateIntroduceCardItem()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(C19699211vX.class, "cancelLinkAnim", "getCancelLinkAnim()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(C19699211vX.class, "inDegradeScene", "getInDegradeScene()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(C19699211vX.class, "hasIntroduceCard", "getHasIntroduceCard()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(C19699211vX.class, "gameDetailDismissed", "getGameDetailDismissed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(C19699211vX.class, "closeCardDirectly", "getCloseCardDirectly()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(C19699211vX.class, "externalEnterRoomData", "getExternalEnterRoomData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        V0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19};
        P0 = new C19647211n9();
    }

    public C19699211vX() {
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = true;
        this.i = C1606420rnR.LIZ(this, new GameIntroduceCardItem(), AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, new GameIntroduceCardItem(), AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.f3995m = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.p = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.q = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.r = "";
        this.s = "";
        this.f3996t = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, new Bundle(), AFLambdaS390S0000000_32.get$arr$(332));
        this.x = -1L;
        this.y = -1L;
        this.z = -1L;
        this.A = -1L;
        this.B = -1L;
        this.C = -1L;
        this.D = -1L;
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.f3991J = "";
        this.K = -1L;
        this.L = -1L;
        this.N = true;
        this.f3992O = -1L;
        this.P = -1L;
        this.Q = -1L;
        this.R = -1L;
        this.S = -1L;
        this.T = -1L;
        this.W = "";
        this.H0 = -1L;
        this.L0 = HostProxy.getHostService().getLiveService().getTimeStamp("enter_room", "start") + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis());
    }
}
