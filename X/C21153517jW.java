package X;

import Y.AObjectS179S0300000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.panel.aio.PanelMode;
import com.bytedance.android.live.recharge.panel.aio.PanelProperties;
import com.bytedance.android.live.recharge.panel.dynamic.DynamicRechargePanelScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.annotations.SerializedName;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21153517jW implements C07VH, InterfaceC21154117jc {
    public final RechargeScope a;
    public final InterfaceC21145717iG b;
    public final InterfaceC21149817iv c;
    public final InterfaceC21154317je d;
    public final List<Function0<Unit>> e;
    public C21153617jX f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        C21153617jX c21153617jX = this.f;
        if (c21153617jX != null) {
            c21153617jX.dispose();
        }
        ((ArrayList) this.e).clear();
    }

    @Override // X.InterfaceC21154117jc
    public final Disposable LJJJJJL(AObjectS521S0100000_43 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).add(listener);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, listener, 22));
    }

    @Override // X.InterfaceC21154117jc
    public final void LJJ(boolean z) {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        C21120817eF.LIZ(0L, false, z, new AObjectS521S0100000_43(this, 135), 3);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.17jY] */
    public final C21153717jY LJJLIIJ(C21152417jL c21152417jL) {
        String name;
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById;
        C21155217jn c21155217jn = c21152417jL.LIZ;
        ?? r2 = new Object() { // from class: X.17jY

            @SerializedName("balance")
            public long LIZ;

            @SerializedName("lack_money")
            public long LIZIZ;

            @SerializedName("common_params")
            public InterfaceC21153417jV LIZJ;

            @SerializedName("panel_properties")
            public PanelProperties LIZLLL;

            @SerializedName("gift_params")
            public InterfaceC21153817jZ LJ;

            @SerializedName("no_passwd_scene")
            public int LJFF = NoPasswordScene.SCENE_UNKNOWN.ordinal();

            @SerializedName("cached_deal_set")
            public C21165417lR LJI;

            public final void LIZ(long j) {
                this.LIZ = j;
            }

            public final void LIZIZ(C21165417lR c21165417lR) {
                this.LJI = c21165417lR;
            }

            public final void LIZJ(InterfaceC21153417jV interfaceC21153417jV) {
                this.LIZJ = interfaceC21153417jV;
            }

            public final void LIZLLL(InterfaceC21153817jZ interfaceC21153817jZ) {
                this.LJ = interfaceC21153817jZ;
            }

            public final void LJ(long j) {
                this.LIZIZ = j;
            }

            public final void LJFF(int i) {
                this.LJFF = i;
            }

            public final void LJI(PanelProperties panelProperties) {
                this.LIZLLL = panelProperties;
            }
        };
        r2.LIZ(((Number) this.b.LIZJ().getValue()).longValue());
        r2.LJ(c21155217jn.LIZLLL);
        r2.LIZJ(c21152417jL.LIZIZ);
        r2.LJFF(this.c.LJJIIJ(c21155217jn).ordinal());
        PanelProperties panelProperties = new PanelProperties(null, null, null, null, null, PanelMode.NORMAL_MODE.getMode());
        C2401691ItI.LIZ(panelProperties, c21152417jL.LJIIIZ);
        r2.LJI(panelProperties);
        C21150017ix c21150017ix = c21155217jn.LJIIIZ;
        if (c21150017ix != null) {
            InterfaceC21153817jZ interfaceC21153817jZ = (InterfaceC21153817jZ) C21248617yr.LIZLLL(InterfaceC21153817jZ.class);
            interfaceC21153817jZ.setGiftId(c21150017ix.LJ);
            long j = c21150017ix.LJ;
            IGiftService iGiftService = (IGiftService) ServiceManager.getService(IGiftService.class);
            if (iGiftService == null || (iLiteGiftProtocolFindLiteGiftById = iGiftService.findLiteGiftById(j)) == null || (name = iLiteGiftProtocolFindLiteGiftById.getName()) == null) {
                name = "";
            }
            interfaceC21153817jZ.setGiftName(name);
            interfaceC21153817jZ.setGiftPrice(c21150017ix.LIZLLL);
            interfaceC21153817jZ.setGiftPayMoney(c21150017ix.LIZJ);
            interfaceC21153817jZ.setGiftSendType(c21150017ix.LIZIZ);
            interfaceC21153817jZ.setGiftRequestId(c21150017ix.LIZ);
            Map<String, String> mapEmptyMap = c21150017ix.LJI;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            interfaceC21153817jZ.setExtraParams(mapEmptyMap);
            r2.LIZLLL(interfaceC21153817jZ);
        }
        r2.LIZIZ(C21164717lK.LIZ((InterfaceC21156717k2) c21152417jL.LJFF.LIZIZ));
        return r2;
    }

    @Override // X.InterfaceC21154117jc
    public final void LJJJJIZL(int i, int i2, long j) {
        InterfaceC21151917jG interfaceC21151917jG;
        C21153617jX c21153617jX = this.f;
        if (c21153617jX != null && (interfaceC21151917jG = c21153617jX.b) != null) {
            interfaceC21151917jG.LIZIZ(i, i2, j);
        }
    }

    @Override // X.InterfaceC21154117jc
    public final C17MJ LJJI(Context context, C21155217jn entranceParams, C21151717jE rechargeListener) {
        boolean zLJJIIZI;
        long j;
        long j2;
        long j3;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(rechargeListener, "rechargeListener");
        C21143417ht c21143417ht = new C21143417ht();
        c21143417ht.LIZLLL.put("panel_type", "lynx");
        InterfaceC21147217iV interfaceC21147217iV = C21145217iB.LIZ;
        Intrinsics.checkNotNullParameter(interfaceC21147217iV, "<this>");
        if (interfaceC21147217iV.getEnable() && interfaceC21147217iV.getScheme().length() > 0 && !Intrinsics.areEqual(entranceParams.LIZIZ, "debug")) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
            if (interfaceC1640640sgd == null || !interfaceC1640640sgd.n9() || !((C17O1) C658270Pl8.LIZ(C17O1.class)).S10()) {
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (interfaceC1642330sjM != null) {
                    zLJJIIZI = interfaceC1642330sjM.LJJJJZI();
                } else {
                    zLJJIIZI = C1621630sBy.LJJIIZI();
                }
                if (!zLJJIIZI) {
                    InterfaceC1640640sgd interfaceC1640640sgd2 = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                    long availableDiamonds = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds();
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    String str2 = entranceParams.LIZIZ;
                    String str3 = entranceParams.LJII;
                    C21150017ix c21150017ix = entranceParams.LJIIIZ;
                    if (c21150017ix != null) {
                        j = c21150017ix.LJ;
                        j2 = c21150017ix.LIZLLL;
                        j3 = c21150017ix.LIZJ;
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    long j4 = entranceParams.LIZLLL;
                    if (c21150017ix != null) {
                        str = c21150017ix.LIZIZ;
                    } else {
                        str = null;
                    }
                    rxBusLIZJ.LIZ(new C1139804Rd("source_for_live_recharge", new C1645230so2(str2, str3, j, j2, j3, j4, str, availableDiamonds, false)));
                    C21155417jp.LJIIIZ(entranceParams);
                    if (interfaceC1640640sgd2 != null) {
                        interfaceC1640640sgd2.ye1();
                    }
                    VideoContext.getVideoContext(context).exitFullScreen();
                    return null;
                }
            }
            C21153617jX c21153617jX = this.f;
            if (c21153617jX != null && (!c21153617jX.isDisposed())) {
                c21153617jX.c.wo();
                return c21153617jX.c;
            }
            try {
                C21153617jX c21153617jXLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(context, entranceParams, rechargeListener, c21143417ht);
                this.f = c21153617jXLJJLIIIJLLLLLLLZ;
                DisposableKt.bind(Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, c21153617jXLJJLIIIJLLLLLLLZ, 21)), c21153617jXLJJLIIIJLLLLLLLZ.a);
                c21143417ht.LIZJ(C21143817hx.LIZ);
                return c21153617jXLJJLIIIJLLLLLLLZ.c;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.pa.dy.DynamicRechargePanelProvider", "provideDynamicRechargePanel", "java/lang/Throwable", ProfileManager.VERSION);
                C21223317um.LIZIZ("Recharge/DynamicRechargePanelProvider", "failed to create instance", th);
                return null;
            }
        }
        return null;
    }

    public C21153517jW(RechargeScope scope, InterfaceC21145717iG walletBalanceService, InterfaceC21149817iv noPasswordService, InterfaceC21154317je panelContextManager) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(walletBalanceService, "walletBalanceService");
        Intrinsics.checkNotNullParameter(noPasswordService, "noPasswordService");
        Intrinsics.checkNotNullParameter(panelContextManager, "panelContextManager");
        this.a = scope;
        this.b = walletBalanceService;
        this.c = noPasswordService;
        this.d = panelContextManager;
        this.e = new ArrayList();
    }

    public final C21153617jX LJJLIIIJLLLLLLLZ(Context context, C21155217jn c21155217jn, C21151717jE c21151717jE, C21143417ht c21143417ht) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        Disposables disposables = Disposables.INSTANCE;
        DisposableKt.bind(disposables.fromAction(new AObjectS345S0200000_43(c21151717jE, c21143417ht, 23)), compositeDisposable);
        try {
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserId);
            sb.append(jCurrentTimeMillis);
            c21155217jn.LJIILIIL = StringBuilderCache.release(sb);
            C21152417jL c21152417jL = new C21152417jL(c21155217jn, C21153317jU.LIZ(c21155217jn), c21143417ht, context);
            compositeDisposable.add(c21152417jL.LJ);
            this.d.LJJLIIIJLJLI(c21152417jL);
            RechargeScope scope = this.a;
            Intrinsics.checkNotNullParameter(scope, "scope");
            DynamicRechargePanelScope.__ScopeImpl __scopeimpl = new DynamicRechargePanelScope.__ScopeImpl(scope);
            __scopeimpl.setPanelContext(c21152417jL);
            __scopeimpl.__buildScope();
            C21234017wV.LIZ(__scopeimpl);
            DisposableKt.bind(disposables.fromAction(new AObjectS521S0100000_43(__scopeimpl, 134)), compositeDisposable);
            C1641610siC c1641610siC = new C1641610siC(C21145217iB.LIZ.getScheme());
            String json = Json.getGson().toJson(LJJLIIJ(c21152417jL));
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            c1641610siC.LIZIZ("initial_data", json);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC210086172z.class);
            if (objLJFF != null) {
                C21142817hn c21142817hnW7 = ((InterfaceC210086172z) objLJFF).W7(context, c1641610siC.LIZJ(), new AObjectS179S0300000_43(this, compositeDisposable, c21143417ht, 8));
                if (c21142817hnW7 != null) {
                    DisposableKt.bind(c21142817hnW7, compositeDisposable);
                    return new C21153617jX(compositeDisposable, c21155217jn, c21151717jE, c21142817hnW7, __scopeimpl);
                }
                "createDialogAndShowOrNull returned null".toString();
                throw new IllegalStateException("createDialogAndShowOrNull returned null");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.pa.dy.DynamicRechargePanelProvider", "createInstance", "java/lang/Throwable", ProfileManager.VERSION);
            compositeDisposable.dispose();
            throw th;
        }
    }
}
