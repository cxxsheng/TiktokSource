package com.bytedance.android.live.revlink.link.domain.streammix;

import X.AbstractC20975316vs;
import X.AbstractC643770P6u;
import X.AnonymousClass1705;
import X.AnonymousClass1706;
import X.AnonymousClass1707;
import X.C0P7E;
import X.C170C;
import X.C170E;
import X.C170F;
import X.C170M;
import X.C17AR;
import X.C1881170ywa;
import X.C20864816e3;
import X.C20889616i3;
import X.C20900316jm;
import X.C20905316ka;
import X.C20926316ny;
import X.C20938216pt;
import X.C20950016rn;
import X.C20954816sZ;
import X.C20974716vm;
import X.C20976116w0;
import X.C20976316w2;
import X.C20976516w4;
import X.C20976616w5;
import X.C20976916w8;
import X.C20977516wE;
import X.C20977916wI;
import X.C20986716xi;
import X.C20993616yp;
import X.C21000316zu;
import X.C21000416zv;
import X.C21000516zw;
import X.C21223317um;
import X.C643760P6t;
import X.C645160PCd;
import X.C857250XdI;
import X.InterfaceC1487320ohL;
import X.InterfaceC20900416jn;
import X.InterfaceC20901816k1;
import X.InterfaceC20993016yj;
import X.InterfaceC643860P7d;
import Y.AComparatorS93S0000000_43;
import Y.AObjectS332S0100000_43;
import android.graphics.RectF;
import com.bytedance.android.live.revlink.impl.pk.mixer.mapping.LayoutMode;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class NormalStreamMixStrategy extends AbstractC643770P6u implements InterfaceC20900416jn {
    public final AnchorUILayoutManager b;
    public final RevLinkDomainAnchorService c;
    public final C20974716vm d;
    public final InterfaceC1487320ohL e;
    public C20977516wE f;
    public final CompositeDisposable g;
    public C170F h;
    public final HashMap<String, Boolean> i;
    public final C170C j;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public C20974716vm getContext() {
        return this.d;
    }

    public final void detach() {
        this.g.clear();
    }

    @Override // X.InterfaceC20873516fS
    public InterfaceC20901816k1 getLinkInstanceService() {
        return getContext();
    }

    public final C0P7E K5() {
        AnchorUILayoutManager uiLayoutManager = this.b;
        C20974716vm context = getContext();
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC20975316vs abstractC20975316vs = uiLayoutManager.i;
        if (abstractC20975316vs instanceof C20976116w0) {
            Intrinsics.checkNotNull(abstractC20975316vs, "null cannot be cast to non-null type com.bytedance.android.live.revlink.link.core.UILayout.Full_RECORD");
            if (((C20976116w0) abstractC20975316vs).LJ) {
                return new C0P7E() { // from class: X.170H
                    @Override // X.C0P7E, X.InterfaceC406280Fpf
                    public Object LIZ() {
                        Pair<Integer, Integer> pairLIZLLL = C20986716xi.LIZLLL();
                        Intrinsics.checkNotNull(pairLIZLLL, "null cannot be cast to non-null type kotlin.Any");
                        return pairLIZLLL;
                    }

                    @Override // X.C0P7E
                    public int getHeight() {
                        Pair<Integer, Integer> pairLIZLLL = C20986716xi.LIZLLL();
                        if (pairLIZLLL != null) {
                            return pairLIZLLL.getSecond().intValue();
                        }
                        return 0;
                    }

                    @Override // X.C0P7E
                    public int getWidth() {
                        Pair<Integer, Integer> pairLIZLLL = C20986716xi.LIZLLL();
                        if (pairLIZLLL != null) {
                            return pairLIZLLL.getFirst().intValue();
                        }
                        return 0;
                    }
                };
            }
        }
        return C645160PCd.LIZ(context);
    }

    public final void LIZIZ() {
        if (C20864816e3.LIZ()) {
            NextLiveData<AbstractC20975316vs> uiLayout = getContext().getUiLayout();
            NormalStreamMixStrategy$attach$1 normalStreamMixStrategy$attach$1 = new NormalStreamMixStrategy$attach$1(this);
            Intrinsics.checkNotNullParameter(uiLayout, "<this>");
            DisposableKt.bind(C17AR.LIZJ(uiLayout, new AObjectS332S0100000_43(normalStreamMixStrategy$attach$1, (Function0<Unit>) 275)), this.g);
        } else {
            DisposableKt.bind(C17AR.LJI(getContext().LJJIII(), new NormalStreamMixStrategy$attach$2(this)), this.g);
        }
        LJJJJJL();
    }

    public final void LJJJJJL() {
        C170F c170f;
        if (C20864816e3.LIZ()) {
            AbstractC20975316vs abstractC20975316vs = this.b.i;
            if (!(abstractC20975316vs instanceof C20976916w8) && !(abstractC20975316vs instanceof C20976616w5) && !(abstractC20975316vs instanceof C20976316w2)) {
                C170F c170f2 = this.h;
                if (c170f2 == null || !(c170f2 instanceof C21000316zu)) {
                    this.h = new C21000316zu(this.b, this.c, getContext(), K5(), this.e);
                    return;
                }
                return;
            }
            C170F c170f3 = this.h;
            if (c170f3 != null && (c170f3 instanceof C21000416zv)) {
                return;
            }
            C20974716vm context = getContext();
            InterfaceC1487320ohL interfaceC1487320ohL = this.e;
            this.h = new C21000416zv(this.b, this.c, context, K5(), interfaceC1487320ohL);
            return;
        }
        if (getContext().getScene() == 7 && ((c170f = this.h) == null || !(c170f instanceof C21000316zu))) {
            this.h = new C21000316zu(this.b, this.c, getContext(), K5(), this.e);
        } else {
            if (getContext().getScene() != 1) {
                return;
            }
            C170F c170f4 = this.h;
            if (c170f4 != null && (c170f4 instanceof C21000416zv)) {
                return;
            }
            C20974716vm context2 = getContext();
            InterfaceC1487320ohL interfaceC1487320ohL2 = this.e;
            this.h = new C21000416zv(this.b, this.c, context2, K5(), interfaceC1487320ohL2);
        }
    }

    public final void LJJJJZI(C20977516wE layoutFrame) {
        Intrinsics.checkNotNullParameter(layoutFrame, "layoutFrame");
        this.f = layoutFrame;
    }

    public String LJJII(String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return C20889616i3.LIZ(this, receiver);
    }

    public String LJJIIZI(String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return C20889616i3.LIZIZ(this, receiver);
    }

    public final IRegion.Status LJJ(String interactId) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (this.i.containsKey(interactId) && (bool = this.i.get(interactId)) != null) {
            if (bool.booleanValue()) {
                return IRegion.Status.BACKGROUND;
            }
            return IRegion.Status.FOREGROUND;
        }
        return IRegion.Status.FOREGROUND;
    }

    public final boolean LJJJIL(String str) {
        IRoom iRoomK9;
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(this);
        if (iPKLinkBizDataServiceLJJJLL == null || (iRoomK9 = iPKLinkBizDataServiceLJJJLL.K9()) == null || !Intrinsics.areEqual(LJJIIZI(str), iRoomK9.getOwnerUserIdString())) {
            return false;
        }
        return iRoomK9.isLiveTypeAudio();
    }

    public final GridWindowType LJJJJI(String str) {
        if (C20900316jm.LJJIIZ(this).getGuestInfo(null, str) != null) {
            return GridWindowType.Anchor;
        }
        if (C20905316ka.LIZ(str) != null) {
            return GridWindowType.Audience;
        }
        if (Intrinsics.areEqual(str, "pk_cloud_game_id")) {
            return GridWindowType.Game;
        }
        return GridWindowType.Anchor;
    }

    public final String LJJJ(List<? extends IRegion> list) throws JSONException {
        float f;
        float width;
        float height;
        AnonymousClass1707 mixStrategy;
        double dLIZLLL;
        String strLJFF;
        IRegion.Status status;
        IRegion.Type type;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        float width2;
        float height2;
        float width3;
        float height3;
        Pair pair;
        Object next;
        C20977516wE c20977516wE = this.f;
        String str = "";
        if (c20977516wE == null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((IRegion) next).getInteractId(), getContext().Gc1())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IRegion iRegion = (IRegion) next;
            if (iRegion != null) {
                iRegion.LLLI(0.0d, 0.0d);
                iRegion.LJLIIL(1.0d, 1.0d);
            }
            return "";
        }
        Map<String, C20977916wI> map = c20977516wE.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), ((C20977916wI) entry.getValue()).LIZIZ);
        }
        Map<String, C20977916wI> map2 = c20977516wE.LIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
        Iterator<T> it3 = map2.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            linkedHashMap2.put(entry2.getKey(), ((C20977916wI) entry2.getValue()).LIZJ);
        }
        Map<String, C20977916wI> map3 = c20977516wE.LIZ;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map3.size()));
        Iterator<T> it4 = map3.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it4.next();
            linkedHashMap3.put(entry3.getKey(), ((C20977916wI) entry3.getValue()).LIZLLL);
        }
        Map<String, C20977916wI> map4 = c20977516wE.LIZ;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map4.size()));
        Iterator<T> it5 = map4.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it5.next();
            linkedHashMap4.put(entry4.getKey(), ((C20977916wI) entry4.getValue()).LIZ);
        }
        List<C20977916wI> list2 = c20977516wE.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (IRegion iRegion2 : list) {
            C20938216pt c20938216ptLIZ = C20905316ka.LIZ(iRegion2.getInteractId());
            if (c20938216ptLIZ != null) {
                Iterator<T> it6 = list2.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        Object next2 = it6.next();
                        if (((C20977916wI) next2).LIZ.LJFF == c20938216ptLIZ.LIZJ) {
                            if (next2 != null && (pair = TuplesKt.to(iRegion2.getInteractId(), TuplesKt.to(next2, c20938216ptLIZ))) != null) {
                                arrayList.add(pair);
                            }
                        }
                    }
                }
            }
        }
        Map map5 = MapsKt__MapsKt.toMap(arrayList);
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map5.size()));
        for (Map.Entry entry5 : map5.entrySet()) {
            linkedHashMap5.put(entry5.getKey(), ((C20977916wI) ((Pair) entry5.getValue()).getFirst()).LIZIZ);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map5.size()));
        for (Map.Entry entry6 : map5.entrySet()) {
            linkedHashMap6.put(entry6.getKey(), ((C20977916wI) ((Pair) entry6.getValue()).getFirst()).LIZJ);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map5.size()));
        for (Map.Entry entry7 : map5.entrySet()) {
            linkedHashMap7.put(entry7.getKey(), ((C20977916wI) ((Pair) entry7.getValue()).getFirst()).LIZLLL);
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map5.size()));
        for (Map.Entry entry8 : map5.entrySet()) {
            linkedHashMap8.put(entry8.getKey(), ((C20977916wI) ((Pair) entry8.getValue()).getFirst()).LIZ);
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map5.size()));
        for (Map.Entry entry9 : map5.entrySet()) {
            linkedHashMap9.put(entry9.getKey(), ((Pair) entry9.getValue()).getSecond());
        }
        AbstractC20975316vs abstractC20975316vs = this.b.i;
        C0P7E c0p7eK5 = K5();
        C20993616yp c20993616yp = c20977516wE.LIZLLL;
        C0P7E c0p7eK52 = K5();
        boolean z5 = abstractC20975316vs instanceof C20976116w0;
        if (z5 && !((C20976116w0) abstractC20975316vs).LJ) {
            if (c0p7eK52 != null) {
                width3 = c0p7eK52.getWidth();
                height3 = c0p7eK52.getHeight();
            } else {
                width3 = 1.0f;
                height3 = 1.0f;
            }
            f = width3 / height3;
        } else {
            f = 0.5625f;
        }
        AnonymousClass1706 anonymousClass1706 = new AnonymousClass1706(linkedHashMap2, linkedHashMap6, c0p7eK5, c20993616yp, f);
        C0P7E c0p7eK53 = K5();
        C0P7E.LLLJL.getClass();
        if (!Intrinsics.areEqual(c0p7eK53, C643760P6t.LJII) && !Intrinsics.areEqual(c0p7eK53, C643760P6t.LJI)) {
            AnonymousClass1705 anonymousClass1705 = new AnonymousClass1705(anonymousClass1706);
            anonymousClass1705.LIZIZ = false;
            if (c0p7eK53 != null) {
                width2 = c0p7eK53.getWidth();
                height2 = c0p7eK53.getHeight();
            } else {
                width2 = 1.0f;
                height2 = 1.0f;
            }
            anonymousClass1705.LIZJ = Float.valueOf(width2 / height2);
            anonymousClass1705.LIZLLL = new LayoutMode[]{LayoutMode.CenterHorizontal};
            anonymousClass1705.LJ = anonymousClass1706.LJFF;
            mixStrategy = anonymousClass1705.LIZ();
        } else {
            AnonymousClass1705 anonymousClass17052 = new AnonymousClass1705(anonymousClass1706);
            anonymousClass17052.LIZIZ = true;
            if (c0p7eK53 != null) {
                width = c0p7eK53.getWidth();
                height = c0p7eK53.getHeight();
            } else {
                width = 1.0f;
                height = 1.0f;
            }
            anonymousClass17052.LIZJ = Float.valueOf(width / height);
            anonymousClass17052.LIZLLL = new LayoutMode[]{LayoutMode.Center};
            mixStrategy = anonymousClass17052.LIZ();
        }
        for (IRegion iRegion3 : list) {
            Object obj = linkedHashMap2.get(iRegion3.getInteractId());
            C170M c170m = (C170M) linkedHashMap.get(iRegion3.getInteractId());
            if (obj != null && c170m != null) {
                mixStrategy.LIZIZ(iRegion3, iRegion3.getInteractId());
                C170F c170f = this.h;
                if (c170f != null) {
                    int iLIZIZ = c170m.LIZIZ();
                    list.size();
                    c170f.LIZ(iRegion3, iLIZIZ);
                }
                iRegion3.LJJIJIIJIL(IRegion.Type.VIDEO);
                C170F c170f2 = this.h;
                if (c170f2 != null && c170f2.LIZLLL(iRegion3)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                iRegion3.LJJLI(z3);
                C170F c170f3 = this.h;
                if (c170f3 != null) {
                    c170f3.LIZJ(iRegion3);
                }
                C20954816sZ c20954816sZ = (C20954816sZ) linkedHashMap4.get(iRegion3.getInteractId());
                if (c20954816sZ != null) {
                    i = c20954816sZ.LJI;
                } else {
                    i = 0;
                }
                iRegion3.LJJZ(i);
                iRegion3.LLIZLLLIL(LJJ(iRegion3.getInteractId()));
                boolean zLIZIZ = this.c.LIZIZ(iRegion3.getInteractId());
                if (iRegion3.getInteractId() != getContext().Gc1()) {
                    C20926316ny c20926316nyLIZJ = this.c.LIZJ(null, iRegion3.getInteractId());
                    if ((c20926316nyLIZJ != null && C20950016rn.LIZ(c20926316nyLIZJ)) || zLIZIZ) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iRegion3.LLJZ(z4);
                }
            } else {
                iRegion3.LJJLI(false);
                iRegion3.LLLI(1.0d, 1.0d);
                iRegion3.LJLIIL(0.1d, 0.1d);
            }
        }
        for (IRegion iRegion4 : list) {
            C20938216pt c20938216pt = (C20938216pt) linkedHashMap9.get(iRegion4.getInteractId());
            Object obj2 = linkedHashMap6.get(iRegion4.getInteractId());
            C170M c170m2 = (C170M) linkedHashMap5.get(iRegion4.getInteractId());
            if (c20938216pt != null && obj2 != null && c170m2 != null) {
                mixStrategy.LIZIZ(iRegion4, iRegion4.getInteractId());
                C170F c170f4 = this.h;
                if (c170f4 != null) {
                    c170f4.LJ(iRegion4, c170m2.LIZIZ());
                }
                if (c20938216pt.LIZLLL) {
                    status = IRegion.Status.BACKGROUND;
                } else {
                    status = IRegion.Status.FOREGROUND;
                }
                iRegion4.LLIZLLLIL(status);
                if (c20938216pt.LJ == 1) {
                    type = IRegion.Type.VIDEO;
                } else {
                    type = IRegion.Type.AUDIO;
                }
                iRegion4.LJJIJIIJIL(type);
                if (c20938216pt.LJFF != 0) {
                    z = true;
                } else {
                    z = false;
                }
                iRegion4.LLJZ(z);
                C170F c170f5 = this.h;
                if (c170f5 != null && c170f5.LIZLLL(iRegion4)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iRegion4.LJJLI(z2);
                iRegion4.LJJZ(0);
            }
        }
        C170C c170c = this.j;
        c170c.getClass();
        Intrinsics.checkNotNullParameter(mixStrategy, "mixStrategy");
        JSONArray jSONArray = new JSONArray();
        RectF rectF = mixStrategy.LIZIZ;
        Object[] array = list.toArray(new IRegion[0]);
        ArraysKt___ArraysJvmKt.sortWith(array, new AComparatorS93S0000000_43(6));
        List<IRegion> list3 = ArraysKt___ArraysKt.toList(array);
        for (IRegion iRegion5 : list3) {
            C170M c170m3 = (C170M) linkedHashMap3.get(iRegion5.getInteractId());
            if (c170m3 != null || (c170m3 = (C170M) linkedHashMap7.get(iRegion5.getInteractId())) != null) {
                RectF seiRectF = C20976516w4.LIZIZ(c170m3);
                if (!(c170c.b.i instanceof C20976116w0)) {
                    float f2 = seiRectF.left;
                    float f3 = anonymousClass1706.LJI;
                    float f4 = seiRectF.top;
                    float f5 = anonymousClass1706.LJFF;
                    seiRectF = mixStrategy.LIZ(new RectF(f2 - f3, (f4 - f5) / 0.5625f, seiRectF.right - f3, (seiRectF.bottom - f5) / 0.5625f));
                }
                boolean zBooleanValue = c170c.d.invoke(iRegion5.getInteractId()).booleanValue();
                Intrinsics.checkNotNullParameter(seiRectF, "seiRectF");
                if (iRegion5.LJJJJIZL() || Intrinsics.areEqual(iRegion5.getInteractId(), c170c.a.Gc1())) {
                    RectF rectFLIZ = C857250XdI.LIZ(seiRectF, rectF);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", iRegion5.getMediaType().toSeiFormat());
                    jSONObject.put("alpha", 1);
                    jSONObject.put("w", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.width())));
                    jSONObject.put("h", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.height())));
                    jSONObject.put("x", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.left)));
                    jSONObject.put("y", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.top)));
                    jSONObject.put("account", 0);
                    jSONObject.put("uid", 0);
                    jSONObject.put("uid_str", iRegion5.getInteractId());
                    jSONObject.put("zorder", 0);
                    jSONObject.put("stat", iRegion5.getStatus().toSeiFormat());
                    jSONObject.put("talk", 0);
                    jSONObject.put("mute_audio", iRegion5.LLILZLL() ? 1 : 0);
                    jSONObject.put("is_audio", zBooleanValue ? 1 : 0);
                    jSONObject.put("w_type", c170c.e.invoke(iRegion5.getInteractId()).ordinal());
                    jSONArray.put(jSONObject);
                }
            }
        }
        Iterator it7 = list3.iterator();
        int i2 = 0;
        while (true) {
            if (it7.hasNext()) {
                if (Intrinsics.areEqual(((IRegion) it7.next()).getInteractId(), c170c.a.Gc1())) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, 0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list3) {
            IRegion iRegion6 = (IRegion) obj3;
            if (iRegion6.LJJJJIZL() || Intrinsics.areEqual(iRegion6.getInteractId(), c170c.a.Gc1())) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it8 = arrayList2.iterator();
        while (it8.hasNext()) {
            IRegion iRegion7 = (IRegion) it8.next();
            Intrinsics.checkNotNullParameter(iRegion7, "<this>");
            arrayList3.add(new RectF((float) iRegion7.getX(), (float) iRegion7.getY(), (float) (iRegion7.getX() + iRegion7.getWidth()), (float) (iRegion7.getY() + iRegion7.getHeight())));
        }
        C170E c170e = new C170E(jSONArray, iCoerceAtLeast, C20976516w4.LIZLLL(CollectionsKt___CollectionsKt.toList(arrayList3)));
        if (z5 && ((C20976116w0) abstractC20975316vs).LJ) {
            RectF rectF2 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            JSONArray mixGrids = c170e.LIZ;
            int i3 = c170e.LIZIZ;
            Intrinsics.checkNotNullParameter(mixGrids, "mixGrids");
            c170e = new C170E(mixGrids, i3, rectF2);
        }
        C170F c170f6 = this.h;
        if (c170f6 != null && (strLJFF = c170f6.LJFF(list, linkedHashMap3, anonymousClass1706, mixStrategy, c170e)) != null) {
            str = strLJFF;
        }
        if (z5 && ((C20976116w0) abstractC20975316vs).LJ) {
            String strGc1 = getContext().Gc1();
            Pair<Integer, Integer> pairLIZLLL = C20986716xi.LIZLLL();
            if (pairLIZLLL == null) {
                pairLIZLLL = new Pair<>(0, 0);
            }
            int iIntValue = pairLIZLLL.getFirst().intValue();
            int iIntValue2 = pairLIZLLL.getSecond().intValue();
            if (C20986716xi.LIZLLL() == null) {
                dLIZLLL = C21000516zw.LIZ.LIZLLL();
            } else {
                Pair<Integer, Integer> pairLIZLLL2 = C20986716xi.LIZLLL();
                if (pairLIZLLL2 == null) {
                    pairLIZLLL2 = new Pair<>(0, 0);
                }
                double dIntValue = pairLIZLLL2.getSecond().intValue() / pairLIZLLL2.getFirst().intValue();
                dLIZLLL = dIntValue / (1.7777777777777777d + dIntValue);
                C21000516zw c21000516zw = C21000516zw.LIZ;
                c21000516zw.getClass();
                if (!((Boolean) C21000516zw.LJIILL.getValue(c21000516zw, C21000516zw.LIZIZ[13])).booleanValue() || dLIZLLL > 1.0d) {
                    dLIZLLL = c21000516zw.LIZLLL();
                }
            }
            double dDoubleValue = ((13 * dLIZLLL) * pairLIZLLL.getFirst().doubleValue()) / (pairLIZLLL.getSecond().intValue() * 9);
            double d = 1;
            double d2 = d - dLIZLLL;
            double dDoubleValue2 = (((pairLIZLLL.getFirst().doubleValue() * d2) * iIntValue2) / iIntValue) / pairLIZLLL.getSecond().doubleValue();
            for (IRegion iRegion8 : list) {
                if (Intrinsics.areEqual(iRegion8.getInteractId(), strGc1)) {
                    iRegion8.LLLI(0.0d, (d - dDoubleValue2) / 2);
                    iRegion8.LJLIIL(d2, dDoubleValue2);
                    iRegion8.LLLFZ(0.0d, 0.0d, 1.0d, 1.0d);
                } else {
                    iRegion8.LLLI(d2, (d - dDoubleValue) / 2);
                    iRegion8.LJLIIL(dLIZLLL, dDoubleValue);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMixStream sei: ");
        sb.append(str);
        C21223317um.LIZJ(4, "NormalStreamMixStrategy", StringBuilderCache.release(sb), null);
        return str;
    }

    @Override // X.AbstractC643770P6u
    public boolean LJIL(InterfaceC643860P7d interfaceC643860P7d, InterfaceC20993016yj interfaceC20993016yj) {
        C170F c170f = this.h;
        if (c170f != null) {
            return c170f.LJI(interfaceC643860P7d, interfaceC20993016yj);
        }
        return false;
    }

    public final void LJJJLIIL(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.i.put(interactId, Boolean.valueOf(!z));
    }

    @Override // X.AbstractC643770P6u
    public String LJIJJ(int i, int i2, List<? extends IRegion> regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        try {
            return LJJJ(regions);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.dom.str12.nor21", "mixstr1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mixStream crashed with ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            C21223317um.LIZJ(4, "NormalStreamMixStrategy", StringBuilderCache.release(sb), null);
            return "";
        }
    }

    public NormalStreamMixStrategy(AnchorUILayoutManager uiLayoutManager, RevLinkDomainAnchorService domainService, C20974716vm context, InterfaceC1487320ohL interfaceC1487320ohL) {
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = uiLayoutManager;
        this.c = domainService;
        this.d = context;
        this.e = interfaceC1487320ohL;
        this.g = new CompositeDisposable();
        this.i = new HashMap<>();
        this.j = new C170C(getContext(), uiLayoutManager, K5(), new NormalStreamMixStrategy$mixSeiInfoGenerator$1(this), new NormalStreamMixStrategy$mixSeiInfoGenerator$2(this));
    }
}
