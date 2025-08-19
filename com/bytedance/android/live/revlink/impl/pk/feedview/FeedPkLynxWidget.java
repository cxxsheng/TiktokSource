package com.bytedance.android.live.revlink.impl.pk.feedview;

import X.AbstractC20962916ts;
import X.AbstractC21034217Cv;
import X.AnonymousClass1700;
import X.AnonymousClass1721;
import X.AnonymousClass1764;
import X.C07Y1;
import X.C0B0P;
import X.C1486800ogV;
import X.C1546310qEU;
import X.C170G;
import X.C170I;
import X.C170T;
import X.C171G;
import X.C171K;
import X.C171O;
import X.C171S;
import X.C172M;
import X.C172O;
import X.C17AI;
import X.C17B2;
import X.C17CX;
import X.C17MI;
import X.C17NE;
import X.C20901916k2;
import X.C20905416kb;
import X.C20924616nh;
import X.C20954216sT;
import X.C20965616uJ;
import X.C20972216vN;
import X.C210060171z;
import X.C21028217An;
import X.C21028317Ao;
import X.C21142717hm;
import X.C21223317um;
import X.C515610K3w;
import X.InterfaceC1417900mtN;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20910516lQ;
import X.InterfaceC20971716vI;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS4S1100100_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS65S1100000_43;
import Y.AObjectS76S0400000_43;
import Y.ARunnableS92S0300000_43;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkLynxWidget;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting;
import com.bytedance.android.livesdk.link.model.IRoomLinkInfo;
import com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class FeedPkLynxWidget implements InterfaceC20971716vI {
    public final HashMap<String, BaseStatefulMethod.Provider> A;
    public boolean B;
    public boolean C;
    public final Lazy D;
    public final AObjectS180S0100000_43 E;
    public final Map<String, LiveData<Pair<String, JSONObject>>> F;
    public final FrameLayout a;
    public final C21028317Ao b;
    public final C21028217An c;
    public final C172M d;
    public final boolean e;
    public final boolean f;
    public final Function0<Pair<Integer, Integer>> g;
    public final C172O h;
    public final HashMap<String, C17MI> i;
    public final HashMap<String, C171K> j;
    public final HashMap<String, C0B0P> k;
    public final AnonymousClass1721 l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, ArrayList<JSONObject>> f6108m;
    public final ArrayList<String> n;
    public final CompositeDisposable o;
    public AnonymousClass1764 p;
    public final HashMap<String, LiveData<?>> q;
    public final C171G r;
    public final HashMap<String, LiveData<? extends Object>> s;

    /* renamed from: t, reason: collision with root package name */
    public final Context f6109t;
    public C17MI u;
    public final C171K v;
    public final HashMap<InterfaceC20910516lQ, JsonElement> w;
    public C17CX x;
    public IRoom y;
    public final ArrayList<JSONObject> z;

    @Override // X.InterfaceC20971716vI
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20971716vI
    public final void LJI() {
    }

    public static String LJIILLIIL() {
        if (AnonymousClass1700.LIZ.LJI()) {
            return "H5_revenueInteractData";
        }
        return "H5_webcastNotification";
    }

    public final boolean LJIJ() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    public final void LJIILJJIL() {
        if (!AnonymousClass1700.LIZ.LIZIZ() && this.C && this.B) {
            this.o.clear();
            this.o.add(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mtH
                @Override // X.InterfaceC1417910mtO
                public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                    return C1417660msz.LIZ(iJSBridgeManager);
                }

                @Override // X.InterfaceC1417910mtO
                public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                    return C1417660msz.LIZIZ(iJSBridgeManager);
                }

                @Override // X.InterfaceC1417900mtN
                public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC1417900mtN
                public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return this.a.LJIJJ();
                }
            }));
        }
    }

    public final Map<String, BaseStatefulMethod.Provider> LJIJJ() {
        HashMap map = new HashMap();
        map.put("revenue.getRevenueInteractData", new BaseStatefulMethod.Provider() { // from class: X.1726
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210064172d(C20901916k2.LJIIJ(), this.a);
            }
        });
        map.put("getAnchorPkInfo", new BaseStatefulMethod.Provider() { // from class: X.1725
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AnonymousClass1720(C20901916k2.LJIIJ(), this.a);
            }
        });
        map.put("handlePkLynxView", new BaseStatefulMethod.Provider() { // from class: X.171w
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210027170s(C20901916k2.LJIIJ(), this.a);
            }
        });
        map.put("observeRevenueInteractData", new BaseStatefulMethod.Provider() { // from class: X.1727
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210063172c(this.a);
            }
        });
        map.put("getLiveServiceTime", new BaseStatefulMethod.Provider() { // from class: X.0PG1
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646160PFz();
            }
        });
        map.put("sendDataToTargetLynx", new BaseStatefulMethod.Provider() { // from class: X.171x
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210045171k(C20901916k2.LJIIJ(), this.a);
            }
        });
        map.put("handlePkNativeView", new BaseStatefulMethod.Provider() { // from class: X.1722
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C172Y(C20901916k2.LJIIJ(), this.a.d, null, 4);
            }
        });
        map.put("handleBattleBgImage", new BaseStatefulMethod.Provider() { // from class: X.171y
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210051171q(C20901916k2.LJIIJ(), this.a.d);
            }
        });
        map.putAll(this.A);
        return map;
    }

    @Override // X.InterfaceC20971716vI
    public final void LJII(CallContext callContext) {
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        this.r.LIZLLL(callContext);
    }

    @Override // X.InterfaceC20971716vI
    public final JSONObject LIZJ(List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                jSONObject.put(str2, LJIILL(str2));
            }
            return jSONObject;
        }
        return jSONObject;
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZLLL(List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                C171K c171kLIZ = C20954216sT.LIZ(str);
                this.j.put(c171kLIZ.LJIILJJIL(), c171kLIZ);
            }
        }
    }

    public final void LJIILIIL(final String str) {
        if (this.p != null && AnonymousClass1700.LIZ.LIZLLL() > 0) {
            AnonymousClass1764 anonymousClass1764 = this.p;
            if (anonymousClass1764 != null) {
                anonymousClass1764.LIZIZ(new Runnable() { // from class: X.172K
                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedPkLynxWidget feedPkLynxWidget = this.a;
                        String str2 = str;
                        C172O c172o = feedPkLynxWidget.h;
                        if (c172o != null && c172o.LIZ()) {
                            feedPkLynxWidget.LJIIZILJ(str2);
                        }
                    }
                });
                return;
            }
            return;
        }
        LJIIZILJ(str);
    }

    @Override // X.InterfaceC20971716vI
    public final void LJ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                C171K c171kLIZ = C20954216sT.LIZ(str);
                this.j.remove(c171kLIZ.LJIILJJIL());
                C17MI c17miRemove = this.i.remove(c171kLIZ.LJIILJJIL());
                if (c17miRemove != null) {
                    LJJ(c171kLIZ, this.a, c17miRemove.Md());
                    if (!c17miRemove.isDisposed()) {
                        c17miRemove.dispose();
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIIIZZ(List<String> list) {
        View viewMd;
        C0B0P c0b0p;
        FrameLayout.LayoutParams layoutParams;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                C171K c171kLIZ = C20954216sT.LIZ(str);
                C17MI c17mi = this.i.get(c171kLIZ.LJIILJJIL());
                if (c17mi != null && (viewMd = c17mi.Md()) != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewMd.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && layoutParams2 != null) {
                        if (LJIJ()) {
                            c0b0p = this.k.get(c171kLIZ.LJIILJJIL());
                            if (c0b0p != null) {
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewMd, layoutParams2);
                        } else {
                            c0b0p = viewMd;
                        }
                        ViewGroup.LayoutParams layoutParams3 = c0b0p.getLayoutParams();
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            C171O.LIZ(c171kLIZ, layoutParams, this.a.getWidth(), this.a.getHeight());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0b0p, layoutParams);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewMd, layoutParams2);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20971716vI
    public final int LJIIIZ(C171S params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        List<String> list = params.LIZIZ;
        int i = 0;
        if (list != null) {
            for (String str : list) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "message_from_other");
                jSONObject.put("from", params.LIZ);
                jSONObject.put("data", params.LIZJ);
                if (this.i.get(str) == null) {
                    i = 1;
                } else {
                    C17MI c17mi = this.i.get(str);
                    String strLJIILLIIL = LJIILLIIL();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    LJJI(c17mi, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        }
        return i;
    }

    @Override // X.InterfaceC20971716vI
    public final String LJIIJ(List<String> list) throws JSONException {
        Object objLIZIZ;
        JSONObject jSONObjectLIZJ;
        Object value;
        if (list == null || list.size() == 0) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : list) {
            JSONObject jSONObjectLIZJ2 = null;
            if (this.q.containsKey(str)) {
                LiveData<?> liveData = this.q.get(str);
                if (liveData != null && (value = liveData.getValue()) != null) {
                    jSONObjectLIZJ = C20972216vN.LIZJ(value);
                } else {
                    jSONObjectLIZJ = null;
                }
                jSONObject.put(str, jSONObjectLIZJ);
            }
            if (Intrinsics.areEqual(str, "linkmic_score")) {
                objLIZIZ = this.c;
            } else if (Intrinsics.areEqual(str, "play_scores")) {
                MutableLiveData<C20965616uJ> mutableLiveData = this.c.LJII;
                if (mutableLiveData == null) {
                    jSONObject.put(str, jSONObjectLIZJ2);
                } else {
                    objLIZIZ = mutableLiveData.getValue();
                }
            } else {
                if (!Intrinsics.areEqual(str, "contribution_list")) {
                    if (Intrinsics.areEqual(str, "battle_settings")) {
                        objLIZIZ = this.b.LIZIZ();
                    } else if (Intrinsics.areEqual(str, "play_anchor_list")) {
                        objLIZIZ = this.b.LJFF;
                    }
                }
                objLIZIZ = "";
                jSONObjectLIZJ2 = C20972216vN.LIZJ(objLIZIZ);
                jSONObject.put(str, jSONObjectLIZJ2);
            }
            if (objLIZIZ != null) {
                jSONObjectLIZJ2 = C20972216vN.LIZJ(objLIZIZ);
            }
            jSONObject.put(str, jSONObjectLIZJ2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIL(List<String> list) {
        View viewMd;
        C17NE<?> c17neM8;
        C17NE<?> c17neM82;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                C171K c171kLIZ = C20954216sT.LIZ(str);
                if (this.i.containsKey(c171kLIZ.LJIILJJIL())) {
                    C17MI c17mi = this.i.get(c171kLIZ.LJIILJJIL());
                    if (c17mi != null && (viewMd = c17mi.Md()) != null) {
                        LJJ(c171kLIZ, this.a, viewMd);
                        C17MI c17mi2 = this.i.get(c171kLIZ.LJIILJJIL());
                        if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                            c17neM8.load();
                        }
                    }
                } else {
                    C07Y1 c07y1 = new C07Y1(c171kLIZ.LJ());
                    C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                    for (String str2 : c171kLIZ.LIZLLL()) {
                        Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                        String str3 = str2;
                        c07y1LIZLLL.LIZIZ(str3, LJIILL(str3));
                    }
                    this.n.add(c171kLIZ.LJIILJJIL());
                    C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context = this.f6109t;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    C21142717hm c21142717hmBD = c17ai.bD(context, c07y1.LIZJ(), new AObjectS204S0200000_43(this, c171kLIZ, 52));
                    this.i.put(c171kLIZ.LJIILJJIL(), c21142717hmBD);
                    this.j.put(c171kLIZ.LJIILJJIL(), c171kLIZ);
                    if (c21142717hmBD != null && (c17neM82 = c21142717hmBD.m8()) != null) {
                        ((C1546310qEU) c17neM82).load(null, null);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d8, code lost:
    
        if (r7.equals("channel_id_str") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f9, code lost:
    
        if (r7.equals("channel_id") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0127, code lost:
    
        r0 = r6.x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0129, code lost:
    
        if (r0 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x012b, code lost:
    
        r0 = r0.getChannelId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x012f, code lost:
    
        if (r0 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0131, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0132, code lost:
    
        return "";
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0100 A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:60:0x00fc, B:62:0x0100, B:64:0x0108, B:66:0x010e, B:68:0x0114), top: B:81:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILL(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkLynxWidget.LJIILL(java.lang.String):java.lang.String");
    }

    public final void LJIIZILJ(String str) {
        String str2;
        String str3;
        String anchorId;
        String str4;
        C17MI c17mi;
        C17NE<?> c17neM8;
        IRoomLinkExt iRoomLinkExt;
        IRoomLinkInfo linkMicInfo;
        ILinkMicBattleSetting battleSetting;
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        if (!anonymousClass1700.LJFF() || this.y == null || !this.C || !this.B || this.u != null) {
            return;
        }
        String strLJ = this.v.LJ();
        C07Y1 c07y1 = new C07Y1(strLJ);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        boolean z = this.e;
        String str5 = ProfileManager.VERSION;
        if (z) {
            str2 = "2";
        } else if (this.f) {
            str2 = "3";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c07y1LIZLLL.LIZIZ("load_source", str2);
        c07y1LIZLLL.LIZIZ("interact_time_cnt", String.valueOf(C170I.LIZ()));
        c07y1LIZLLL.LIZIZ("from_type", "");
        if (!anonymousClass1700.LJ()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c07y1LIZLLL.LIZIZ("control_native_enable", str3);
        IRoom iRoom = this.y;
        if (iRoom != null) {
            anchorId = iRoom.getAnchorId();
        } else {
            anchorId = null;
        }
        c07y1LIZLLL.LIZIZ("anchor_id", anchorId);
        IRoom iRoom2 = this.y;
        if (iRoom2 != null && (iRoomLinkExt = (IRoomLinkExt) iRoom2.castToOrNull(IRoomLinkExt.class)) != null && (linkMicInfo = iRoomLinkExt.getLinkMicInfo()) != null && (battleSetting = linkMicInfo.getBattleSetting()) != null) {
            c07y1LIZLLL.LIZIZ("battle_id", String.valueOf(battleSetting.getBattleId()));
            c07y1LIZLLL.LIZIZ("base_play_mode", String.valueOf(battleSetting.getPlayMode()));
            c07y1LIZLLL.LIZIZ("base_team_mode", String.valueOf(battleSetting.getTeamMode()));
            c07y1LIZLLL.LIZIZ("base_activity_mode", String.valueOf(battleSetting.getActivityMode()));
        }
        if (!anonymousClass1700.LJI()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        c07y1LIZLLL.LIZIZ("live_revenue_interact_dynamic_data_format", str4);
        if (!C170G.LIZ) {
            str5 = "0";
        }
        c07y1LIZLLL.LIZIZ("support_nine_linker", str5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init lynx from ");
        sb.append(str);
        C21223317um.LIZLLL("FeedPkLynxWidget", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (LJIJ()) {
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = this.f6109t;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.u = c17ai.IC0(context, c07y1.LIZJ(), new AObjectS4S1100100_43(this, strLJ, jElapsedRealtime, 2));
        } else {
            C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context2 = this.f6109t;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            this.u = c17ai2.bD(context2, c07y1.LIZJ(), new AObjectS4S1100100_43(this, strLJ, jElapsedRealtime, 3));
        }
        C17MI c17mi2 = this.u;
        if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
            c17neM8.load();
        }
        if (anonymousClass1700.LIZIZ() && (c17mi = this.u) != null) {
            c17mi.A20(new AObjectS332S0100000_43(this, 318));
        }
        this.b.LJIJJLI = new FeedPkLynxWidget$initHubLynx$5(this);
        this.b.LJIJI = this.u;
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZ(String event, String action) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIJJI(CallContext context, List<String> tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tags, "tags");
        C171G c171g = this.r;
        if (c171g != null) {
            c171g.LIZJ(context, tags);
        }
    }

    public final boolean LJIJI(C171K c171k, String str) {
        List<String> listLJIILIIL;
        if (c171k != null && (listLJIILIIL = c171k.LJIILIIL()) != null && listLJIILIIL.contains(str) && !ArraysKt___ArraysKt.contains(AnonymousClass1700.LIZ.LIZ(), str)) {
            return true;
        }
        return false;
    }

    public final void LJIJJLI(String str, String str2) {
        int i;
        C20924616nh c20924616nhA;
        String str3 = str;
        if (this.e) {
            i = 2;
        } else if (this.f) {
            i = 3;
        } else {
            i = 1;
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20924616nhA = interfaceC20901816k1LJIIJ.A()) != null) {
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (str2 != null) {
                str4 = str2;
            }
            C20924616nh.LJIILJJIL(c20924616nhA, "link_dynamic_central_load_failed", str3, str4, 0, i, 8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx load error errMsg = ");
        sb.append(str2);
        C21223317um.LIZJ(4, "LynxContainerWidget", StringBuilderCache.release(sb), null);
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.b.LJIJJ = false;
    }

    public final void LJJ(C171K c171k, ViewGroup viewGroup, View view) {
        ViewParent parent;
        if (LJIJ()) {
            C0B0P c0b0p = this.k.get(c171k.LJIILJJIL());
            if (c0b0p != null) {
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0b0p);
                }
                this.k.remove(c171k.LJIILJJIL());
                return;
            }
            return;
        }
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, viewGroup) || viewGroup == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
    }

    public final void LJJI(C17MI c17mi, String str, String str2) {
        if (c17mi == null) {
            return;
        }
        if (!LJIJ()) {
            C17NE<?> c17neM8 = c17mi.m8();
            if (c17neM8 != null) {
                c17neM8.sendJsEvent(str, str2);
                return;
            }
            return;
        }
        C17NE<?> c17neM82 = c17mi.m8();
        if (c17neM82 != null && !c17neM82.isDisposed()) {
            RxUtilKt.LIZIZ(Observable.just(str2).observeOn(Schedulers.single()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(c17mi, str, 12), 586), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(150), 587)), this.o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.lifecycle.LiveData] */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.lifecycle.LiveData] */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.lifecycle.MediatorLiveData] */
    public final void LJIL(View view, long j, String str) {
        HybridType hybridTypeJq0;
        char c;
        ?? mediatorLiveData;
        Pair pair;
        C17NE<?> c17neM8;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ;
        C20924616nh c20924616nhA;
        int iP70;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        anonymousClass1700.getClass();
        boolean zBooleanValue = ((Boolean) AnonymousClass1700.LJIIJJI.getValue(anonymousClass1700, AnonymousClass1700.LIZIZ[9])).booleanValue();
        boolean z = false;
        if (zBooleanValue && (interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ()) != null && (c20924616nhA = interfaceC20901816k1LJIIJ.A()) != null) {
            C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
            if (c20905416kbLJJJJL != null && (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) != null) {
                iP70 = interfaceC20905916kgLJII.P70();
            } else {
                iP70 = 0;
            }
            C20924616nh.LJIIL(c20924616nhA, iP70, SystemClock.elapsedRealtime() - j, 0);
        }
        C21223317um.LIZLLL("FeedPkLynxWidget", "lynx load success ");
        C17MI c17mi = this.u;
        View viewMd = null;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            hybridTypeJq0 = c17neM8.jq0();
        } else {
            hybridTypeJq0 = null;
        }
        C17MI c17mi2 = this.u;
        if (c17mi2 != null) {
            viewMd = c17mi2.Md();
        }
        if (hybridTypeJq0 == HybridType.H5) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.webkit.WebView");
            ((WebView) view).setBackgroundColor(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.a.getWidth() != 0 && this.a.getHeight() != 0) {
            C171O.LIZ(this.v, layoutParams, this.a.getWidth(), this.a.getHeight());
            LJFF(this.v, layoutParams, this.a, viewMd);
        } else {
            TimonTransmit.android_view_View_post(this.a, new ARunnableS92S0300000_43(this, layoutParams, viewMd, 1));
        }
        if (hybridTypeJq0 == HybridType.LYNX) {
            c = 1;
        } else {
            c = 2;
        }
        for (String str2 : this.q.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
            String tag = str2;
            if (AnonymousClass1700.LIZ.LJI()) {
                mediatorLiveData = (LiveData) ((LinkedHashMap) this.F).get(tag);
                if (mediatorLiveData != 0) {
                    pair = (Pair) mediatorLiveData.getValue();
                    if (pair == null && LJIJI(this.v, (String) pair.getFirst())) {
                        C17MI c17mi3 = this.u;
                        String strLJIILLIIL = LJIILLIIL();
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) pair.getSecond());
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        LJJI(c17mi3, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            } else {
                LiveData<?> liveData = this.q.get(tag);
                if (liveData != null) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    mediatorLiveData = new MediatorLiveData();
                    mediatorLiveData.addSource(liveData, new C170T(tag, mediatorLiveData));
                    pair = (Pair) mediatorLiveData.getValue();
                    if (pair == null) {
                    }
                }
            }
        }
        Iterator<JSONObject> it = this.z.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JSONObject next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C17MI c17mi4 = this.u;
            String strLJIILLIIL2 = LJIILLIIL();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(next);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            LJJI(c17mi4, strLJIILLIIL2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
        ArrayList<JSONObject> arrayList = this.z;
        if (arrayList != null) {
            arrayList.clear();
        }
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = this.f6109t;
            if (c == 1) {
                z = true;
            }
            c17ai.addHybridDebugTool(context, frameLayout, str, z);
        }
        this.b.LJIJJ = true;
        C171G c171g = this.r;
        if (c171g != null) {
            c171g.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(C171K c171k, FrameLayout.LayoutParams layoutParams, ViewGroup viewGroup, View view) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (view == null) {
            return;
        }
        if (LJIJ()) {
            C0B0P c0b0pRemove = this.k.remove(c171k.LJIILJJIL());
            if (c0b0pRemove != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0b0pRemove);
            }
            final Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MeasureOptFrameLayout measureOptFrameLayout = new MeasureOptFrameLayout(context) { // from class: X.0B0P
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.bytedance.android.livesdk.widget.opt.MeasureOptFrameLayout, com.bytedance.common.jato.views.JatoOptFrameLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PKMeasureOptFrameLayout", "com_bytedance_android_live_revlink_impl_pk_ui_PKMeasureOptFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.FrameLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    super.onMeasure(i, i2);
                }
            };
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view);
            }
            measureOptFrameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            measureOptFrameLayout.setHasFixSize(true);
            this.k.put(c171k.LJIILJJIL(), measureOptFrameLayout);
            measureOptFrameLayout.setTranslationZ(c171k.LJIJ());
            viewGroup.addView(measureOptFrameLayout, layoutParams);
            return;
        }
        if (!Intrinsics.areEqual(view.getParent(), viewGroup)) {
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
            }
            viewGroup.addView(view, layoutParams);
        }
        view.setTranslationZ(c171k.LJIJ());
    }

    public FeedPkLynxWidget(FrameLayout lynxContainer, C21028317Ao viewState, C21028217An bridget, C172M service, boolean z, boolean z2, Function0 getPlayerWH, C17B2 c17b2) {
        Intrinsics.checkNotNullParameter(lynxContainer, "lynxContainer");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(bridget, "bridget");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(getPlayerWH, "getPlayerWH");
        this.a = lynxContainer;
        this.b = viewState;
        this.c = bridget;
        this.d = service;
        this.e = z;
        this.f = z2;
        this.g = getPlayerWH;
        this.h = c17b2;
        this.i = new HashMap<>();
        this.j = new HashMap<>();
        this.k = new HashMap<>();
        AnonymousClass1721 anonymousClass1721 = new AnonymousClass1721(lynxContainer, viewState, bridget, service, getPlayerWH);
        this.l = anonymousClass1721;
        this.f6108m = new HashMap<>();
        this.n = new ArrayList<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.o = compositeDisposable;
        HashMap<String, LiveData<?>> map = new HashMap<>();
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        if (!anonymousClass1700.LJI()) {
            map.put("pk_status", C210060171z.LIZ(bridget.LJI, viewState, new AObjectS521S0100000_43(this, 154)));
            map.put("remain_time", bridget.LJFF);
            map.put("pk_score", bridget.LJII);
            MutableLiveData<AbstractC20962916ts> mutableLiveData = bridget.LJIIIZ;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.addSource(mutableLiveData, new AObjectS180S0100000_43(mediatorLiveData, (MediatorLiveData<Integer>) 6));
            map.put("pk_result", mediatorLiveData);
            map.put("team_task", bridget.LJIIIIZZ);
            map.put("pk_prop_card_info", bridget.LJIIJ);
        } else {
            map.put("channel_id", anonymousClass1721.LJ);
            map.put("sei", anonymousClass1721.LJFF);
            map.put("screen_info", anonymousClass1721.LJI);
            map.put("interact_timer_count", anonymousClass1721.LJIIIIZZ);
            map.put("interact_start_time", anonymousClass1721.LJII);
            map.put("clean_screen", anonymousClass1721.LJIIIZ);
            map.put("team_task", anonymousClass1721.LIZIZ.LJIIIIZZ);
            MutableLiveData<Integer> mutableLiveData2 = bridget.LJFF;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
            mediatorLiveData2.addSource(mutableLiveData2, new C515610K3w(new AObjectS204S0200000_43(mediatorLiveData2, bridget, 50)));
            map.put("play_remain_time", mediatorLiveData2);
            MutableLiveData<AbstractC21034217Cv> mutableLiveData3 = bridget.LJI;
            Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
            MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
            mediatorLiveData3.addSource(mutableLiveData3, new C515610K3w(new AObjectS76S0400000_43(bridget, compositeDisposable, mediatorLiveData3, viewState, 4)));
            map.put("play_status", mediatorLiveData3);
        }
        this.q = map;
        this.r = new C171G(map);
        HashMap<String, LiveData<? extends Object>> map2 = new HashMap<>();
        if (anonymousClass1700.LJI()) {
            map2.put("pk_status", C210060171z.LIZ(bridget.LJI, viewState, new AObjectS521S0100000_43(this, 155)));
            map2.put("remain_time", bridget.LJFF);
            map2.put("pk_score", bridget.LJII);
            MutableLiveData<AbstractC20962916ts> mutableLiveData4 = bridget.LJIIIZ;
            Intrinsics.checkNotNullParameter(mutableLiveData4, "<this>");
            MediatorLiveData mediatorLiveData4 = new MediatorLiveData();
            mediatorLiveData4.addSource(mutableLiveData4, new AObjectS180S0100000_43(mediatorLiveData4, (MediatorLiveData<Integer>) 6));
            map2.put("pk_result", mediatorLiveData4);
            map2.put("team_task", bridget.LJIIIIZZ);
            map2.put("pk_prop_card_info", bridget.LJIIJ);
        }
        this.s = map2;
        this.f6109t = lynxContainer.getContext();
        this.v = C20954216sT.LIZ(anonymousClass1700.LIZJ());
        this.w = new HashMap<>();
        this.z = new ArrayList<>();
        this.A = new HashMap<>();
        this.C = true;
        this.D = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(284));
        this.E = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 100);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C20972216vN.LIZIZ((LiveData) entry.getValue(), (String) entry.getKey(), FormatType.NEW));
        }
        this.F = linkedHashMap;
    }
}
