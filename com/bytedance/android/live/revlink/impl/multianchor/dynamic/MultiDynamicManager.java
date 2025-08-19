package com.bytedance.android.live.revlink.impl.multianchor.dynamic;

import X.AnonymousClass1700;
import X.AnonymousClass1702;
import X.C1639270seQ;
import X.C1641610siC;
import X.C170G;
import X.C170I;
import X.C170P;
import X.C171G;
import X.C171H;
import X.C171J;
import X.C171K;
import X.C171M;
import X.C171Q;
import X.C171R;
import X.C171S;
import X.C171T;
import X.C17MI;
import X.C17NE;
import X.C20864816e3;
import X.C20884716hG;
import X.C20954216sT;
import X.C20971816vJ;
import X.C21000716zy;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641950sik;
import X.InterfaceC20891116iI;
import X.InterfaceC20968816up;
import X.InterfaceC20971716vI;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS2S0410000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS65S1100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.live.revlink.scopeui.LynxBizType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MultiDynamicManager implements InterfaceC20971716vI {
    public final Function0<Integer> a;
    public final InterfaceC20968816up b;
    public final InterfaceC1487320ohL c;
    public final C171M d;
    public final C171Q e;
    public final CompositeDisposable f;
    public final HashMap<String, C17MI> g;
    public final HashMap<String, C171K> h;
    public final HashMap<String, ArrayList<JSONObject>> i;
    public final ArrayList<String> j;
    public final MutableLiveData<JSONObject> k;
    public final ArrayList<JSONObject> l;

    /* renamed from: m, reason: collision with root package name */
    public final C171J f6093m;
    public C17MI n;
    public boolean o;
    public IRoom p;
    public InterfaceC20891116iI q;
    public final AObjectS180S0100000_43 r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, LiveData<?>> f6094t;
    public final C171G u;
    public final Map<String, LiveData<Pair<String, JSONObject>>> v;
    public final C171H w;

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

    public final void LJIILJJIL() {
        final boolean z;
        String strLIZJ;
        if ((!Intrinsics.areEqual(this.e, C170P.LIZIZ) && this.p == null) || !this.o || this.n != null) {
            return;
        }
        if (this.a.invoke().intValue() == 7) {
            z = true;
            strLIZJ = AnonymousClass1702.LIZ.LIZ().getDynamicUrl();
        } else {
            z = false;
            strLIZJ = AnonymousClass1700.LIZ.LIZJ();
        }
        this.n = LJFF((C171K) GsonProtectorUtils.fromJson(Json.getGson(), strLIZJ, TypesJVMKt.getJavaType(Reflection.typeOf(C171K.class))), true, new Function2() { // from class: X.171N
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MultiDynamicManager multiDynamicManager = this.a;
                C17MI c17mi = (C17MI) obj;
                multiDynamicManager.LJIJ(((Boolean) obj2).booleanValue(), z);
                C171M c171m = multiDynamicManager.d;
                if (c171m != null) {
                    c171m.fd(c17mi);
                }
                Iterator<JSONObject> it = multiDynamicManager.l.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    JSONObject next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C17MI c17mi2 = multiDynamicManager.n;
                    String strLJIILLIIL = MultiDynamicManager.LJIILLIIL();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(next);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    multiDynamicManager.LJIJJ(c17mi2, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                multiDynamicManager.l.clear();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            r6 = this;
            r3 = 1
            r6.o = r3
            X.171M r0 = r6.d
            if (r0 == 0) goto L12
            androidx.lifecycle.LiveData r1 = r0.La()
            if (r1 == 0) goto L12
            Y.AObjectS180S0100000_43 r0 = r6.r
            r1.observeForever(r0)
        L12:
            X.171Q r1 = r6.e
            X.170P r0 = X.C170P.LIZIZ
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = 0
            if (r1 == 0) goto L2d
            X.171M r1 = r6.d
            if (r1 == 0) goto L2d
            com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer r4 = r1.id()
            if (r4 == 0) goto L2d
            long r1 = java.lang.System.currentTimeMillis()
            r4.LJIIZILJ = r1
        L2d:
            X.171Q r2 = r6.e
            X.171T r1 = X.C171T.LIZIZ
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L50
            X.16zz r5 = X.C21000816zz.LIZ
            r5.getClass()
            kotlin.properties.ReadOnlyProperty r4 = X.C21000816zz.LJJIIZ
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C21000816zz.LIZIZ
            r1 = 28
            r1 = r2[r1]
            java.lang.Object r1 = r4.getValue(r5, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L9c
        L50:
            kotlin.jvm.functions.Function0<java.lang.Integer> r1 = r6.a
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != r3) goto Lf0
            X.1700 r5 = X.AnonymousClass1700.LIZ
            r5.getClass()
            kotlin.properties.ReadOnlyProperty r4 = X.AnonymousClass1700.LJI
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.AnonymousClass1700.LIZIZ
            r1 = 4
            r1 = r2[r1]
            java.lang.Object r1 = r4.getValue(r5, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lf0
            X.16iI r1 = r6.q
            if (r1 == 0) goto Lf0
            boolean r1 = r1.LJFF()
            if (r1 != r3) goto Lf0
            kotlin.jvm.functions.Function0<java.lang.Integer> r1 = r6.a
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r2 = r1.intValue()
            r1 = 7
            if (r2 == r1) goto L90
            r3 = 0
        L90:
            X.16iI r2 = r6.q
            if (r2 == 0) goto L9c
            X.171L r1 = new X.171L
            r1.<init>(r6, r3)
            r2.LJI(r1)
        L9c:
            X.171J r3 = r6.f6093m
            X.171M r1 = r3.LIZIZ
            if (r1 == 0) goto Lad
            androidx.lifecycle.LiveData r2 = r1.cd()
            if (r2 == 0) goto Lad
            Y.AObjectS180S0100000_43 r1 = r3.LJFF
            r2.observeForever(r1)
        Lad:
            Y.AObjectS180S0100000_43 r2 = r3.LJFF
            X.171M r1 = r3.LIZIZ
            if (r1 == 0) goto Lbf
            androidx.lifecycle.LiveData r1 = r1.cd()
            if (r1 == 0) goto Lbf
            java.lang.Object r0 = r1.getValue()
            X.16vJ r0 = (X.C20971816vJ) r0
        Lbf:
            r2.LIZ$3(r0)
            X.171G r0 = r6.u
            r0.LIZ()
            java.util.HashMap<java.lang.String, androidx.lifecycle.LiveData<?>> r0 = r6.f6094t
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r2 = r0.iterator()
        Ld1:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf4
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Map<java.lang.String, androidx.lifecycle.LiveData<kotlin.Pair<java.lang.String, org.json.JSONObject>>> r0 = r6.v
            java.lang.Object r1 = r0.get(r1)
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            if (r1 == 0) goto Ld1
            X.171H r0 = r6.w
            X.C20964416u7.LJII(r1, r0)
            goto Ld1
        Lf0:
            r6.LJIILJJIL()
            goto L9c
        Lf4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager.LJIILIIL():void");
    }

    public final void LJIILL() {
        LiveData<C20971816vJ> liveDataCd;
        LiveData<Boolean> liveDataLa;
        this.o = false;
        for (String str : this.f6094t.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            LiveData<Pair<String, JSONObject>> liveData = this.v.get(str);
            if (liveData != null) {
                liveData.removeObserver(this.w);
            }
        }
        this.f.clear();
        C171M c171m = this.d;
        if (c171m != null && (liveDataLa = c171m.La()) != null) {
            liveDataLa.removeObserver(this.r);
        }
        Collection<C17MI> collectionValues = this.g.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (InterfaceC1641950sik interfaceC1641950sik : collectionValues) {
            if (interfaceC1641950sik != null) {
                interfaceC1641950sik.dispose();
            }
        }
        this.g.clear();
        this.h.clear();
        this.i.clear();
        C171J c171j = this.f6093m;
        C171M c171m2 = c171j.LIZIZ;
        if (c171m2 != null && (liveDataCd = c171m2.cd()) != null) {
            liveDataCd.removeObserver(c171j.LJFF);
        }
        c171j.LIZLLL.clear();
        c171j.LIZ.removeAll();
        this.u.LIZIZ();
        this.n = null;
        this.p = null;
    }

    @Override // X.InterfaceC20971716vI
    public final void LJII(CallContext callContext) {
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        this.u.LIZLLL(callContext);
    }

    public final void LJIJJLI(C171K c171k) {
        C17MI c17mi = this.g.get(c171k.LJIILJJIL());
        if (c17mi == null) {
            return;
        }
        this.f6093m.LIZ(c171k, c17mi);
        this.h.put(c171k.LJIILJJIL(), c171k);
    }

    @Override // X.InterfaceC20971716vI
    public final JSONObject LIZJ(List<String> list) throws JSONException {
        String strGd;
        JSONObject jSONObject = new JSONObject();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                C171M c171m = this.d;
                if (c171m == null || (strGd = c171m.gd(str)) == null) {
                    strGd = "";
                }
                jSONObject.put(str, strGd);
            }
            return jSONObject;
        }
        return jSONObject;
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZLLL(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                C171K c171kLIZ = C20954216sT.LIZ(it.next());
                this.h.put(c171kLIZ.LJIILJJIL(), c171kLIZ);
            }
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIIIZZ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                LJIJJLI(C20954216sT.LIZ(it.next()));
            }
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIL(List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                Intrinsics.checkNotNullParameter(str, "<this>");
                LJFF(C20954216sT.LIZ(str), false, null);
            }
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                C171K c171kLIZ = C20954216sT.LIZ(it.next());
                this.h.remove(c171kLIZ.LJIILJJIL());
                C17MI c17miRemove = this.g.remove(c171kLIZ.LJIILJJIL());
                if (c17miRemove != null) {
                    C171J c171j = this.f6093m;
                    String tag = c171kLIZ.LJIILJJIL();
                    c171j.getClass();
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    c171j.LIZ.LIZLLL(c17miRemove, tag);
                    if (!c17miRemove.isDisposed()) {
                        c17miRemove.dispose();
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
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "message_from_other");
                jSONObject.put("from", params.LIZ);
                jSONObject.put("data", params.LIZJ);
                if (this.g.get(str) == null) {
                    i = 1;
                } else {
                    C17MI c17mi = this.g.get(str);
                    String strLJIILLIIL = LJIILLIIL();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    LJIJJ(c17mi, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        }
        return i;
    }

    @Override // X.InterfaceC20971716vI
    public final String LJIIJ(List<String> list) throws JSONException {
        boolean z;
        String strGd;
        JSONObject jSONObject = new JSONObject();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        for (String str : list) {
            C171M c171m = this.d;
            if (c171m == null || (strGd = c171m.gd(str)) == null) {
                strGd = "";
            }
            jSONObject.put(str, strGd);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIJJI(CallContext context, List<String> tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.u.LIZJ(context, tags);
    }

    public final boolean LJIIZILJ(C171K c171k, String str) {
        List<String> listLJIILIIL;
        List<String> listLJIILIIL2;
        if (Intrinsics.areEqual(this.e, C171T.LIZIZ)) {
            if (c171k != null && (listLJIILIIL2 = c171k.LJIILIIL()) != null && listLJIILIIL2.contains(str) && !ArraysKt___ArraysKt.contains(AnonymousClass1700.LIZ.LIZ(), str)) {
                return true;
            }
            return false;
        }
        if (c171k != null && (listLJIILIIL = c171k.LJIILIIL()) != null && listLJIILIIL.contains(str)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZ(String event, String action) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", event);
        jSONObject.put("data", action);
        for (Map.Entry<String, C171K> entry : this.h.entrySet()) {
            String key = entry.getKey();
            entry.getValue();
            C17MI c17mi = this.g.get(key);
            String strLJIILLIIL = LJIILLIIL();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LJIJJ(c17mi, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final void LJIJ(boolean z, boolean z2) {
        C20884716hG c20884716hGDd;
        MultiEnterRoomTracer multiEnterRoomTracerId;
        if (Intrinsics.areEqual(this.e, C170P.LIZIZ)) {
            if (z2) {
                C171M c171m = this.d;
                if (c171m != null && (multiEnterRoomTracerId = c171m.id()) != null && multiEnterRoomTracerId.LJIJ == 0 && z) {
                    multiEnterRoomTracerId.LJIJ = System.currentTimeMillis();
                    return;
                }
                return;
            }
            C171M c171m2 = this.d;
            if (c171m2 == null || (c20884716hGDd = c171m2.dd()) == null || c20884716hGDd.LJIIL != 0 || !z) {
                return;
            }
            c20884716hGDd.LJIIL = System.currentTimeMillis();
            c20884716hGDd.LJ();
        }
    }

    public final boolean LJIJI(C171K c171k, Function1<? super Boolean, Unit> function1) {
        Map<String, LiveData<Pair<String, JSONObject>>> map;
        C17NE<?> c17neM8;
        if (!this.o) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("block card load success for not in lifecycle for ");
            sb.append(c171k.LJIILJJIL());
            C21223317um.LIZJ(4, "MultiDynamicManager", StringBuilderCache.release(sb), null);
            return true;
        }
        this.j.remove(c171k.LJIILJJIL());
        this.h.put(c171k.LJIILJJIL(), c171k);
        C17MI c17mi = this.g.get(c171k.LJIILJJIL());
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.jq0();
        }
        C17MI c17mi2 = this.g.get(c171k.LJIILJJIL());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c171k.LJIILJJIL());
        sb2.append(" lynx load success ");
        C21223317um.LIZJ(4, "MultiDynamicManager", StringBuilderCache.release(sb2), null);
        this.f6093m.LIZ(c171k, c17mi2);
        C17MI c17mi3 = this.g.get(c171k.LJIILJJIL());
        if (c17mi3 != null && (map = this.v) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, LiveData<Pair<String, JSONObject>>> entry : map.entrySet()) {
                if (LJIIZILJ(c171k, entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                entry2.getKey();
                Pair pair = (Pair) ((LiveData) entry2.getValue()).getValue();
                if (pair != null) {
                    String str = (String) pair.getFirst();
                    JSONObject jSONObject = (JSONObject) pair.getSecond();
                    String strLJIILLIIL = LJIILLIIL();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    LJIJJ(c17mi3, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("send data ");
                    sb3.append(str);
                    sb3.append(" to view ");
                    sb3.append(c171k.LJIILJJIL());
                    C21223317um.LIZJ(4, "MultiDynamicManager", StringBuilderCache.release(sb3), null);
                }
            }
        }
        HybridType hybridType = HybridType.H5;
        String lynxUrl = c171k.LJ();
        String tag = c171k.LJIILJJIL();
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(tag, "tag");
        ArrayList<JSONObject> arrayList = this.i.get(tag);
        if (arrayList != null) {
            Iterator<JSONObject> it = arrayList.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                C17MI c17mi4 = this.g.get(tag);
                String strLJIILLIIL2 = LJIILLIIL();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(next);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                LJIJJ(c17mi4, strLJIILLIIL2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            }
        }
        this.i.remove(tag);
        this.f6093m.getClass();
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
            return false;
        }
        return false;
    }

    public final void LJIJJ(C17MI c17mi, String str, String str2) {
        if (!this.o || c17mi == null) {
            return;
        }
        if (!((Boolean) this.s.getValue()).booleanValue()) {
            C17NE<?> c17neM8 = c17mi.m8();
            if (c17neM8 != null) {
                c17neM8.sendJsEvent(str, str2);
                return;
            }
            return;
        }
        C17NE<?> c17neM82 = c17mi.m8();
        if (c17neM82 != null && !c17neM82.isDisposed()) {
            Observable observableJust = Observable.just(str2);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            Scheduler schedulerSingle = Schedulers.single();
            Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
            DisposableKt.bind(observableJust.observeOn(schedulerSingle).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(c17mi, str, 13), 764), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(205), 765)), this.f);
        }
    }

    public final C17MI LJFF(C171K c171k, boolean z, Function2<? super C17MI, ? super Boolean, Unit> function2) {
        boolean feedNativeControl;
        String str;
        String str2;
        String str3;
        C17NE<?> c17neM8;
        String strLIZ;
        String idString;
        String secUid;
        String str4;
        String strGd;
        C1641610siC c1641610siC = new C1641610siC(c171k.LJ());
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        for (String str5 : CollectionsKt___CollectionsKt.toList(c171k.LIZLLL())) {
            C171M c171m = this.d;
            if (c171m == null || (strGd = c171m.gd(str5)) == null) {
                strGd = "";
            }
            c1641610siCLIZLLL.LIZIZ(str5, strGd);
        }
        AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
        boolean debugMode = anonymousClass1702.LIZ().getDebugMode();
        String str6 = ProfileManager.VERSION;
        if (debugMode) {
            c1641610siCLIZLLL.LIZIZ("debug_mode", ProfileManager.VERSION);
        }
        c1641610siCLIZLLL.LIZIZ("load_source", String.valueOf(this.e.LIZ));
        C171Q c171q = this.e;
        if (Intrinsics.areEqual(c171q, C170P.LIZIZ)) {
            feedNativeControl = anonymousClass1702.LIZ().getLiveNativeControl();
        } else if (Intrinsics.areEqual(c171q, C171T.LIZIZ)) {
            feedNativeControl = anonymousClass1702.LIZ().getFeedNativeControl();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (C21000716zy.LIZ.LJIILIIL().getLivePkPropCardEnable()) {
            c1641610siCLIZLLL.LIZIZ("pk_prop_card_enable", ProfileManager.VERSION);
        }
        if (feedNativeControl) {
            c1641610siCLIZLLL.LIZIZ("control_native_enable", ProfileManager.VERSION);
        }
        c1641610siCLIZLLL.LIZIZ("live_pk_enable_double_lynx_mic", ProfileManager.VERSION);
        c1641610siCLIZLLL.LIZIZ("live_pk_enable_lynx_double_link_score", ProfileManager.VERSION);
        c1641610siCLIZLLL.LIZIZ("live_pk_enable_lynx_interact_comment", ProfileManager.VERSION);
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        String str7 = "0";
        if (!anonymousClass1700.LJI()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1641610siCLIZLLL.LIZIZ("live_revenue_interact_dynamic_data_format", str);
        if (!C170G.LIZ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1641610siCLIZLLL.LIZIZ("support_nine_linker", str2);
        c1641610siCLIZLLL.LIZIZ("android_use_scope", ProfileManager.VERSION);
        c1641610siCLIZLLL.LIZIZ("android_merge_data_source", ProfileManager.VERSION);
        c1641610siCLIZLLL.LIZIZ("android_kmp", ProfileManager.VERSION);
        if (C20864816e3.LIZ()) {
            c1641610siCLIZLLL.LIZIZ("interact_merge_scene", ProfileManager.VERSION);
        }
        if (!PadConfigUtils.LIZ()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1641610siCLIZLLL.LIZIZ("is_pad", str3);
        c1641610siCLIZLLL.LIZIZ("interact_time_cnt", String.valueOf(C170I.LIZ()));
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        String strLIZ2 = null;
        if (interfaceC1487320ohL != null && this.a.invoke().intValue() == 1) {
            IBaseUser owner = interfaceC1487320ohL.getRoomContext().sF0().getOwner();
            if (owner != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            c1641610siCLIZLLL.LIZIZ("anchor_id", idString);
            IBaseUser owner2 = interfaceC1487320ohL.getRoomContext().sF0().getOwner();
            if (owner2 != null) {
                secUid = owner2.getSecUid();
            } else {
                secUid = null;
            }
            c1641610siCLIZLLL.LIZIZ("sec_anchor_id", secUid);
            c1641610siCLIZLLL.LIZIZ("user_id", interfaceC1487320ohL.getRoomContext().SS().getIdString());
            c1641610siCLIZLLL.LIZIZ("sec_user_id", interfaceC1487320ohL.getRoomContext().SS().getSecUid());
            c1641610siCLIZLLL.LIZIZ("room_id", interfaceC1487320ohL.getRoomContext().sF0().getIdStr());
            c1641610siCLIZLLL.LIZIZ("load_source", "0");
            if (!anonymousClass1700.LJ()) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            c1641610siCLIZLLL.LIZIZ("control_native_enable", str4);
            if (!interfaceC1487320ohL.getRoomContext().Qv()) {
                str6 = "0";
            }
            c1641610siCLIZLLL.LIZIZ("is_anchor", str6);
        }
        if (((Boolean) AnonymousClass1700.LJIIZILJ.getValue(anonymousClass1700, AnonymousClass1700.LIZIZ[15])).booleanValue() && ((strLIZ = c1641610siCLIZLLL.LIZ("business_type")) == null || StringsKt__StringsKt.isBlank(strLIZ))) {
            c1641610siCLIZLLL.LIZIZ("business_type", "rev_link");
        }
        IRoom iRoom = this.p;
        if (iRoom != null) {
            IBaseUser owner3 = iRoom.getOwner();
            if (owner3 != null) {
                strLIZ2 = C1639270seQ.LIZ(owner3);
            }
            c1641610siCLIZLLL.LIZIZ("anchor_id", strLIZ2);
            String idStr = iRoom.getIdStr();
            if (idStr.length() != 0) {
                str7 = idStr;
            }
            c1641610siCLIZLLL.LIZIZ("room_id", str7);
        }
        this.j.add(c171k.LJIILJJIL());
        C171R c171r = new C171R();
        C17MI c17miLIZJ = this.b.LIZJ(LynxBizType.DynamicCentral, this.e, c1641610siC.LIZJ(), new AObjectS2S0410000_43(c171k, c171r, this, function2, z, 0));
        c171r.LIZ = c17miLIZJ;
        this.g.put(c171k.LJIILJJIL(), c17miLIZJ);
        if (c17miLIZJ != null && (c17neM8 = c17miLIZJ.m8()) != null) {
            c17neM8.load();
        }
        return c17miLIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.171H] */
    public MultiDynamicManager(Function0<Integer> scene, InterfaceC20968816up linkLynxCentralService, InterfaceC1487320ohL interfaceC1487320ohL, C171M c171m, C171Q loadSource) {
        Map<String, LiveData<Pair<String, JSONObject>>> mapJd;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkLynxCentralService, "linkLynxCentralService");
        Intrinsics.checkNotNullParameter(loadSource, "loadSource");
        this.a = scene;
        this.b = linkLynxCentralService;
        this.c = interfaceC1487320ohL;
        this.d = c171m;
        this.e = loadSource;
        this.f = new CompositeDisposable();
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new ArrayList<>();
        this.k = new MutableLiveData<>();
        this.l = new ArrayList<>();
        this.f6093m = new C171J(linkLynxCentralService, c171m, new MultiDynamicManager$layoutManager$1(this));
        this.r = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 8);
        this.s = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(344));
        HashMap<String, LiveData<?>> map = (c171m == null || (map = c171m.hd()) == null) ? new HashMap<>() : map;
        this.f6094t = map;
        this.u = new C171G(map);
        this.v = (c171m == null || (mapJd = c171m.jd()) == null) ? new HashMap<>() : mapJd;
        this.w = new Observer<Pair<? extends String, ? extends JSONObject>>() { // from class: X.171H
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    String str = (String) pair.getFirst();
                    JSONObject jSONObject = (JSONObject) pair.getSecond();
                    MultiDynamicManager multiDynamicManager = this.a;
                    HashMap<String, C171K> map2 = multiDynamicManager.h;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, C171K> entry : map2.entrySet()) {
                        entry.getKey();
                        if (multiDynamicManager.LJIIZILJ(entry.getValue(), str)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    MultiDynamicManager multiDynamicManager2 = this.a;
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        entry2.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("send data ");
                        sb.append(str);
                        sb.append(" to view ");
                        sb.append(str2);
                        C21223317um.LIZJ(4, "MultiDynamicManager", StringBuilderCache.release(sb), null);
                        C17MI c17mi = multiDynamicManager2.g.get(str2);
                        String strLJIILLIIL = MultiDynamicManager.LJIILLIIL();
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        multiDynamicManager2.LJIJJ(c17mi, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            }
        };
    }
}
