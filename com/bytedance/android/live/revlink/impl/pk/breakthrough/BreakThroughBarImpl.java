package com.bytedance.android.live.revlink.impl.pk.breakthrough;

import X.AbstractC20969316uu;
import X.C1614380s0H;
import X.C17AR;
import X.C17MI;
import X.C17NE;
import X.C20467714wC;
import X.C20887916hm;
import X.C20900316jm;
import X.C20966316uQ;
import X.C20969016ur;
import X.C20969116us;
import X.C21120817eF;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641530si4;
import X.InterfaceC20873516fS;
import X.InterfaceC20896516jA;
import X.InterfaceC20899116ja;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20912116lg;
import X.InterfaceC20966116uO;
import X.InterfaceC20966416uR;
import X.InterfaceC20968316uk;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.net.Uri;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.BreakThroughUIOperationImpl;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class BreakThroughBarImpl implements InterfaceC20873516fS {
    public final InterfaceC20966416uR a;
    public final InterfaceC20912116lg b;
    public final InterfaceC20905916kg c;
    public final InterfaceC20968316uk d;
    public final InterfaceC20966116uO e;
    public final InterfaceC20901816k1 f;
    public final InterfaceC1487320ohL g;
    public final Function3<AbstractC20969316uu<C20969116us>, Uri, Function1<? super InterfaceC1641530si4, Unit>, C17MI> h;
    public final boolean i;
    public final InterfaceC20896516jA j;
    public final String k;
    public C17MI l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque<String> f6100m;
    public final ArrayDeque<String> n;
    public boolean o;
    public boolean p;
    public final CompositeDisposable q;
    public boolean r;
    public final AObjectS180S0100000_43 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS180S0100000_43 f6101t;
    public final AObjectS180S0100000_43 u;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.f;
    }

    public final void LIZLLL() {
        C17NE<?> c17neM8;
        if (!this.p) {
            LIZ("reload");
        }
        this.e.LJIIIZ();
        this.o = false;
        C17MI c17mi = this.l;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.load(null, null);
        }
    }

    public final void LIZIZ() {
        this.b.Ia0().observeForever(this.s);
        this.b.y6().observeForever(this.f6101t);
        this.a.getPlayState().observeForever(this.u);
        this.u.LIZ$2(this.a.getPlayState().getValue());
        this.f6101t.LIZ$1(this.b.y6().getValue());
        if (C20887916hm.LIZ.LIZ()) {
            C21120817eF.LIZ(0L, false, true, new AObjectS521S0100000_43(this, 89), 3);
        } else {
            LIZ("onCreate");
        }
        if (this.d.LIZ()) {
            InterfaceC20966116uO interfaceC20966116uO = this.e;
            this.d.isPortrait();
            interfaceC20966116uO.LJII();
        }
        DisposableKt.bind(C1614380s0H.LIZ(this.j.getCleanMode()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 90), 241)), this.q);
        DisposableKt.bind(C17AR.LIZLLL(this.e.LIZJ(), new BreakThroughBarImpl$attach$3(this)), this.q);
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

    public final void LIZ(String str) {
        C17NE<?> c17neM8;
        if (this.p) {
            return;
        }
        C17MI c17mi = this.l;
        if (c17mi != null) {
            c17mi.dispose();
        }
        C17MI c17miInvoke = this.h.invoke(new C20969016ur(), null, new AObjectS332S0100000_43(this, 89));
        this.l = c17miInvoke;
        if (c17miInvoke != null && (c17neM8 = c17miInvoke.m8()) != null) {
            c17neM8.load();
        }
        if (this.l != null) {
            this.p = true;
        }
        this.e.LJIIIIZZ(str);
        if (this.e.LJFF()) {
            C20900316jm.LJJJZ(this).LIZIZ("BreakThroughBarService");
        }
    }

    public final String LIZJ(IBreakthroughConfig iBreakthroughConfig, IBreakthroughInfo iBreakthroughInfo, List<? extends InterfaceC20899116ja> list, IBattleTitleConfig iBattleTitleConfig) throws JSONException {
        String nickName;
        String nickName2;
        IBaseUser owner;
        JSONObject jSONObject = new JSONObject();
        String json = GsonProtectorUtils.toJson(Json.getGson(), iBreakthroughConfig);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        jSONObject.put("config", json);
        String json2 = GsonProtectorUtils.toJson(Json.getGson(), iBreakthroughInfo);
        Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(obj)");
        jSONObject.put("info", json2);
        String json3 = GsonProtectorUtils.toJson(Json.getGson(), list);
        Intrinsics.checkNotNullExpressionValue(json3, "gson.toJson(obj)");
        jSONObject.put("score", json3);
        String json4 = GsonProtectorUtils.toJson(Json.getGson(), iBattleTitleConfig);
        Intrinsics.checkNotNullExpressionValue(json4, "gson.toJson(obj)");
        jSONObject.put(MiPushMessage.KEY_TITLE, json4);
        JSONObject jSONObject2 = new JSONObject();
        IRoom iRoom = (IRoom) this.g.getRoomContext().sF0();
        jSONObject2.put("channel_id", String.valueOf(C20900316jm.LJIJJ(this).LIZJ()));
        jSONObject2.put("oppo_anchor_id", String.valueOf(C20900316jm.LJJLIIIIJ(this).LIZLLL()));
        String str = "";
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            nickName = "";
        }
        jSONObject2.put("self_anchor_name", nickName);
        IBaseUser iBaseUser = (IBaseUser) this.c.R3().getValue();
        if (iBaseUser != null && (nickName2 = iBaseUser.getNickName()) != null) {
            str = nickName2;
        }
        jSONObject2.put("oppo_anchor_name", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObject.put("pkInfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    public BreakThroughBarImpl(InterfaceC20966416uR breakThroughViewModel, InterfaceC20912116lg pkBaseDataContext, InterfaceC20905916kg pkDataContext, C20966316uQ layoutManager, BreakThroughUIOperationImpl uiOperation, InterfaceC20901616jz linkInstanceService, InterfaceC1487320ohL revRoomService, Function3 createCardFunc, boolean z, InterfaceC20896516jA linkDataSet) {
        Intrinsics.checkNotNullParameter(breakThroughViewModel, "breakThroughViewModel");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(pkDataContext, "pkDataContext");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(uiOperation, "uiOperation");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(createCardFunc, "createCardFunc");
        Intrinsics.checkNotNullParameter(linkDataSet, "linkDataSet");
        this.a = breakThroughViewModel;
        this.b = pkBaseDataContext;
        this.c = pkDataContext;
        this.d = layoutManager;
        this.e = uiOperation;
        this.f = linkInstanceService;
        this.g = revRoomService;
        this.h = createCardFunc;
        this.i = z;
        this.j = linkDataSet;
        this.k = C20467714wC.LIZ.LIZ();
        this.f6100m = new ArrayDeque<>();
        this.n = new ArrayDeque<>();
        this.q = new CompositeDisposable();
        this.s = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 36);
        this.f6101t = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 34);
        this.u = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 35);
    }
}
