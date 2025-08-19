package com.bytedance.android.live.revlink.impl.pk.scopeservice;

import X.AbstractC20930516oe;
import X.AbstractC20969316uu;
import X.C0Q6T;
import X.C1614380s0H;
import X.C1639270seQ;
import X.C17AR;
import X.C17MI;
import X.C17NE;
import X.C17PT;
import X.C20467714wC;
import X.C20887916hm;
import X.C20900116jk;
import X.C20900316jm;
import X.C20917016mT;
import X.C20959516tK;
import X.C20966316uQ;
import X.C20968716uo;
import X.C20969016ur;
import X.C20969116us;
import X.C21120817eF;
import X.C21223317um;
import X.C671130QEa;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641530si4;
import X.InterfaceC20873516fS;
import X.InterfaceC20896516jA;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20912116lg;
import X.InterfaceC20965716uK;
import X.InterfaceC20966216uP;
import X.InterfaceC20968316uk;
import X.InterfaceC210086172z;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS157S0100000_19;
import Y.AObjectS180S0100000_43;
import Y.AObjectS310S0100000_19;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.net.Uri;
import android.os.SystemClock;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.LynxUIOperationImpl;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.Uris;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkLynxInfoImpl implements InterfaceC20873516fS {
    public final AObjectS180S0100000_43 A;
    public final AObjectS180S0100000_43 B;
    public final AObjectS180S0100000_43 C;
    public final AObjectS157S0100000_19 D;
    public final InterfaceC20912116lg a;
    public final InterfaceC20905916kg b;
    public final InterfaceC20965716uK c;
    public final InterfaceC20968316uk d;
    public final InterfaceC20901816k1 e;
    public final InterfaceC20966216uP f;
    public final boolean g;
    public final InterfaceC20896516jA h;
    public final InterfaceC1487320ohL i;
    public final Function3<AbstractC20969316uu<C20969116us>, Uri, Function1<? super InterfaceC1641530si4, Unit>, C17MI> j;
    public final String k;
    public C17MI l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque<String> f6115m;
    public final ArrayDeque<ArrayList<String>> n;
    public boolean o;
    public boolean p;
    public LynxPkState q;
    public PkBaseResult r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6116t;
    public boolean u;
    public final AObjectS180S0100000_43 v;
    public final AObjectS180S0100000_43 w;
    public final AObjectS180S0100000_43 x;
    public final AObjectS180S0100000_43 y;
    public boolean z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LynxPkResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LynxPkResult[] $VALUES;
        public static final LynxPkResult FAILURE;
        public static final LynxPkResult SUCCESS;
        public static final LynxPkResult TIE;
        public static final LynxPkResult UNDEFINE;
        public final int code;

        public static EnumEntries<LynxPkResult> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static LynxPkResult[] values() {
            return (LynxPkResult[]) $VALUES.clone();
        }

        static {
            LynxPkResult lynxPkResult = new LynxPkResult("UNDEFINE", 0, -1);
            UNDEFINE = lynxPkResult;
            LynxPkResult lynxPkResult2 = new LynxPkResult("SUCCESS", 1, 1);
            SUCCESS = lynxPkResult2;
            LynxPkResult lynxPkResult3 = new LynxPkResult("FAILURE", 2, 2);
            FAILURE = lynxPkResult3;
            LynxPkResult lynxPkResult4 = new LynxPkResult("TIE", 3, 3);
            TIE = lynxPkResult4;
            LynxPkResult[] lynxPkResultArr = {lynxPkResult, lynxPkResult2, lynxPkResult3, lynxPkResult4};
            $VALUES = lynxPkResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lynxPkResultArr);
        }

        public static LynxPkResult valueOf(String str) {
            return (LynxPkResult) Enum.valueOf(LynxPkResult.class, str);
        }

        public LynxPkResult(String str, int i, int i2) {
            this.code = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LynxPkState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LynxPkState[] $VALUES;
        public static final LynxPkState LINKING;
        public static final LynxPkState NONE;
        public static final LynxPkState PK;
        public static final LynxPkState PK_SETTLE;
        public static final LynxPkState PUNISH;
        public final int code;

        public static EnumEntries<LynxPkState> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static LynxPkState[] values() {
            return (LynxPkState[]) $VALUES.clone();
        }

        static {
            LynxPkState lynxPkState = new LynxPkState("NONE", 0, 0);
            NONE = lynxPkState;
            LynxPkState lynxPkState2 = new LynxPkState("PK", 1, 1);
            PK = lynxPkState2;
            LynxPkState lynxPkState3 = new LynxPkState("PK_SETTLE", 2, 2);
            PK_SETTLE = lynxPkState3;
            LynxPkState lynxPkState4 = new LynxPkState("PUNISH", 3, 3);
            PUNISH = lynxPkState4;
            LynxPkState lynxPkState5 = new LynxPkState("LINKING", 4, 4);
            LINKING = lynxPkState5;
            LynxPkState[] lynxPkStateArr = {lynxPkState, lynxPkState2, lynxPkState3, lynxPkState4, lynxPkState5};
            $VALUES = lynxPkStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lynxPkStateArr);
        }

        public static LynxPkState valueOf(String str) {
            return (LynxPkState) Enum.valueOf(LynxPkState.class, str);
        }

        public LynxPkState(String str, int i, int i2) {
            this.code = i2;
        }
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.e;
    }

    public final void LJI() {
        LynxPkResult lynxPkResult;
        if (this.q == LynxPkState.PUNISH) {
            C20900116jk c20900116jkLJJI = C20900316jm.LJJI(this);
            if (c20900116jkLJJI != null && c20900116jkLJJI.LIZLLL()) {
                return;
            }
            C20900116jk c20900116jkLJJI2 = C20900316jm.LJJI(this);
            if (c20900116jkLJJI2 != null && c20900116jkLJJI2.LJIIIIZZ()) {
                return;
            }
            int i = C20917016mT.LIZ[this.r.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        lynxPkResult = LynxPkResult.UNDEFINE;
                    } else {
                        lynxPkResult = LynxPkResult.TIE;
                    }
                } else {
                    lynxPkResult = LynxPkResult.FAILURE;
                }
            } else {
                lynxPkResult = LynxPkResult.SUCCESS;
            }
            if (lynxPkResult == LynxPkResult.UNDEFINE) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "pk_result");
            jSONObject.put("data", lynxPkResult.getCode());
            LJ(jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() throws JSONException {
        this.a.n61().observeForever(this.v);
        this.a.Ia0().observeForever(this.w);
        this.a.cP0().observeForever(this.y);
        this.b.bn0().observeForever(this.A);
        String str = (String) this.c.Gg1().getValue();
        if (str != null) {
            LIZJ(str);
        }
        this.c.Gg1().observeForever(this.x);
        ArrayList<String> value = this.c.ms().getValue();
        if (value != null && !C20900316jm.LJJI(this).LIZLLL() && !C20900316jm.LJJI(this).LJIIIIZZ()) {
            if (this.o) {
                LIZLLL(value);
            } else if (!value.isEmpty()) {
                this.n.addLast(value);
            }
        }
        this.c.ms().observeForever(this.B);
        this.c.XQ().observeForever(this.D);
        this.c.I00().observeForever(this.C);
        this.s.add(this.b.XI0().subscribe(new AConsumerS106S0100000_19((Object) new AObjectS310S0100000_19(this, 26), 232)));
        if (C20887916hm.LIZ.LIZ()) {
            C21120817eF.LIZ(0L, false, true, new AObjectS521S0100000_43(this, 156), 3);
        } else {
            LIZ("onCreate");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load start time = ");
        Intrinsics.checkNotNullParameter(C20968716uo.LIZ, "<this>");
        sb.append(SystemClock.elapsedRealtime());
        C21223317um.LIZLLL("PkLynxInfoWidget", StringBuilderCache.release(sb));
        if (this.d.LIZ()) {
            InterfaceC20966216uP interfaceC20966216uP = this.f;
            this.d.isPortrait();
            interfaceC20966216uP.LJI();
        }
        DisposableKt.bind(C1614380s0H.LIZ(this.h.getCleanMode()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 320), 588)), this.s);
        C671130QEa.LIZ.getClass();
        if (C671130QEa.LIZLLL.getPkLynxOpt()) {
            this.f.LJII();
        }
        DisposableKt.bind(C17AR.LIZLLL(this.f.LIZJ(), new PkLynxInfoImpl$attach$7(this)), this.s);
    }

    public final void LJ(JSONObject jSONObject) {
        C17NE<?> c17neM8;
        C17MI c17mi = this.l;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c17neM8.sendJsEvent("H5_webcastNotification", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final void LJFF(JSONObject jSONObject) {
        AbstractC20930516oe abstractC20930516oeOv0 = this.a.Ov0();
        abstractC20930516oeOv0.getClass();
        if (abstractC20930516oeOv0 instanceof C20959516tK) {
            return;
        }
        LJ(jSONObject);
    }

    public final void LIZJ(String message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.a.Ov0().LIZIZ()) {
            return;
        }
        if (this.o) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "refresh");
            jSONObject.put("data", message);
            jSONObject.put("show_like_reword", false);
            LJFF(jSONObject);
            return;
        }
        this.f6115m.addLast(message);
    }

    public final void LIZLLL(ArrayList<String> arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "consecutive_win");
        jSONObject.put("data", new JSONArray((Collection) arrayList));
        LJFF(jSONObject);
    }

    public final void LJII(IBattleShellConfig iBattleShellConfig) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "shell_config");
        if (iBattleShellConfig != null) {
            String json = GsonProtectorUtils.toJson(Json.getGson(), iBattleShellConfig);
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            jSONObject.put("data", json);
        }
        LJ(jSONObject);
    }

    public final void LIZ(String str) {
        String idString;
        C17NE<?> c17neM8;
        IBaseUser currentUser;
        if (this.f.LJFF()) {
            C20900316jm.LJJJZ(this).LIZIZ("PkLynxInfoWidget");
            return;
        }
        if (this.p) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init lynx from ");
        sb.append("onCreate");
        C21223317um.LIZLLL("PkLynxInfoWidget", StringBuilderCache.release(sb));
        Uris uris = Uris.INSTANCE;
        Uri.Builder builderBuildUpon = uris.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon();
        Uri uri = uris.parse(this.k);
        Uri.Builder builderBuildUpon2 = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        if (!queryParameterNames.contains("team_task_type")) {
            C0Q6T c0q6t = C0Q6T.LIZ;
            c0q6t.getClass();
            builderBuildUpon2.appendQueryParameter("team_task_type", String.valueOf(((Number) C0Q6T.LIZLLL.getValue(c0q6t, C0Q6T.LIZIZ[1])).intValue()));
        }
        builderBuildUpon2.appendQueryParameter("mode_type", String.valueOf(this.a.pB0().getType()));
        IBaseUser owner = this.i.getRoomContext().sF0().getOwner();
        String secUid = null;
        if (owner != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        builderBuildUpon2.appendQueryParameter("anchor_id", idString);
        IBaseUser owner2 = this.i.getRoomContext().sF0().getOwner();
        if (owner2 != null) {
            secUid = owner2.getSecUid();
        }
        builderBuildUpon2.appendQueryParameter("sec_anchor_id", secUid);
        builderBuildUpon2.appendQueryParameter("user_id", this.i.getRoomContext().SS().getIdString());
        builderBuildUpon2.appendQueryParameter("sec_user_id", this.i.getRoomContext().SS().getSecUid());
        C17PT c17pt = C20900316jm.LJJLIIIJLJLI(this).LIZIZ;
        if (c17pt != null && (currentUser = c17pt.getCurrentUser()) != null) {
            String strLIZ = C1639270seQ.LIZ(currentUser);
            if (strLIZ != null && strLIZ.length() != 0) {
                builderBuildUpon2.appendQueryParameter("user_id", C1639270seQ.LIZ(currentUser));
            }
            String secUid2 = currentUser.getSecUid();
            if (secUid2 != null && secUid2.length() != 0) {
                builderBuildUpon2.appendQueryParameter("sec_user_id", currentUser.getSecUid());
            }
        }
        builderBuildUpon2.appendQueryParameter("room_id", this.i.getRoomContext().sF0().getIdStr());
        builderBuildUpon2.appendQueryParameter("live_pk_enable_contribute_list", ProfileManager.VERSION);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC210086172z.class);
        if (objLJFF != null) {
            String string = builderBuildUpon2.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri uriBuild = builderBuildUpon.appendQueryParameter("url", ((InterfaceC210086172z) objLJFF).appendCommonParams(string)).build();
            C17MI c17mi = this.l;
            if (c17mi != null) {
                c17mi.dispose();
            }
            Function3<AbstractC20969316uu<C20969116us>, Uri, Function1<? super InterfaceC1641530si4, Unit>, C17MI> function3 = this.j;
            Intrinsics.checkNotNull(uriBuild);
            C17MI c17miInvoke = function3.invoke(new C20969016ur(), uriBuild, new AObjectS332S0100000_43(this, 321));
            this.l = c17miInvoke;
            if (c17miInvoke != null && (c17neM8 = c17miInvoke.m8()) != null) {
                c17neM8.load();
            }
            if (this.l != null) {
                this.p = true;
            }
            this.f.LIZLLL();
            if (this.f.LJFF()) {
                C20900316jm.LJJJZ(this).LIZIZ("PkLynxInfoWidget");
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
    }

    public PkLynxInfoImpl(InterfaceC20912116lg pkBaseDataContext, InterfaceC20905916kg pkDataContext, InterfaceC20965716uK pkLynxInfoViewModel, C20966316uQ layoutManager, InterfaceC20901616jz linkInstanceService, LynxUIOperationImpl uiOperation, boolean z, InterfaceC20896516jA linkDataSet, InterfaceC1487320ohL revRoomService, Function3 createCardFunc) {
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(pkDataContext, "pkDataContext");
        Intrinsics.checkNotNullParameter(pkLynxInfoViewModel, "pkLynxInfoViewModel");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(uiOperation, "uiOperation");
        Intrinsics.checkNotNullParameter(linkDataSet, "linkDataSet");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(createCardFunc, "createCardFunc");
        this.a = pkBaseDataContext;
        this.b = pkDataContext;
        this.c = pkLynxInfoViewModel;
        this.d = layoutManager;
        this.e = linkInstanceService;
        this.f = uiOperation;
        this.g = z;
        this.h = linkDataSet;
        this.i = revRoomService;
        this.j = createCardFunc;
        C20467714wC c20467714wC = C20467714wC.LIZ;
        c20467714wC.getClass();
        this.k = (String) C20467714wC.LIZJ.getValue(c20467714wC, C20467714wC.LIZIZ[0]);
        this.f6115m = new ArrayDeque<>();
        this.n = new ArrayDeque<>();
        this.q = LynxPkState.NONE;
        this.r = PkBaseResult.NOT_FINISH;
        this.s = new CompositeDisposable();
        this.v = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 11);
        this.w = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 107);
        this.x = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 105);
        this.y = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 104);
        this.A = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 106);
        this.B = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 103);
        this.C = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 102);
        this.D = new AObjectS157S0100000_19(this, 113);
    }
}
