package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppStartPredictConfig;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.135N, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135N extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int A = 0;
    public boolean e;
    public SmartAppStartPredictConfig f;
    public int g;
    public int h;
    public int i;
    public int j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f4071m;
    public float n;
    public boolean o;
    public boolean p;
    public boolean q;
    public List<Integer> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4072t;
    public long u;
    public boolean v;
    public boolean w;
    public boolean x;
    public SmartOutputData y;
    public long z;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.y;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        if (this.f != null) {
            return !r0.getDisable();
        }
        return false;
    }

    public C135N() {
        super("smart_app_start_predict");
        this.k = 1.0f;
        this.l = 0.4f;
        this.f4071m = 0.8f;
        this.n = 0.33f;
        this.r = CollectionsKt__CollectionsKt.emptyList();
        this.u = 60000L;
        this.x = true;
        this.z = System.currentTimeMillis();
    }

    public final SmartOutputData LJIILJJIL() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.r.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(this.z + (it.next().intValue() * 1000)));
        }
        SmartOutputData smartOutputData = new SmartOutputData(0);
        smartOutputData.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("app_start_predict_list", arrayList));
        return smartOutputData;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01a1 A[LOOP:2: B:38:0x019f->B:39:0x01a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C135N.LJIILL():void");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LIZIZ(final InterfaceC19956812vz interfaceC19956812vz) {
        if (interfaceC19956812vz != null) {
            synchronized (this.a) {
                if (!this.a.contains(interfaceC19956812vz)) {
                    this.a.add(interfaceC19956812vz);
                    if (this.v) {
                        C20010613Bd.LIZIZ(new Runnable() { // from class: X.135R
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C135N c135n = this.a;
                                if (c135n.q) {
                                    interfaceC19956812vz.LJIIZILJ(c135n.LJIILJJIL());
                                } else {
                                    interfaceC19956812vz.LJIIZILJ(c135n.y);
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SmartOutputData smartOutputData = new SmartOutputData(0);
        int i = (C135P.LIZIZ * 1440) / C135P.LIZ;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        C135P.LJI = arrayList;
        int size = C135P.LIZJ.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iLongValue = ((int) ((C135P.LIZJ.get(i3).longValue() - 1) - C135P.LJFF)) / ((C135P.LIZ * 60) * 1000);
            ArrayList arrayList2 = (ArrayList) C135P.LJI;
            arrayList2.set(iLongValue, Integer.valueOf(((Number) arrayList2.get(iLongValue)).intValue() + 1));
        }
        int i4 = 1440 / C135P.LIZ;
        ArrayList arrayList3 = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            arrayList3.add(0);
        }
        C135P.LJII = arrayList3;
        int size2 = ((ArrayList) C135P.LJI).size();
        for (int i6 = 0; i6 < size2; i6++) {
            if (((Number) ((ArrayList) C135P.LJI).get(i6)).intValue() > 0) {
                int i7 = i6 % i4;
                ArrayList arrayList4 = (ArrayList) C135P.LJII;
                arrayList4.set(i7, Integer.valueOf(((Number) arrayList4.get(i7)).intValue() + 1));
            }
        }
        int i8 = 1440 / C135P.LIZ;
        ArrayList arrayList5 = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            arrayList5.add(0);
        }
        C135P.LJIIIIZZ = arrayList5;
        int size3 = ((ArrayList) C135P.LJI).size();
        for (int i10 = 0; i10 < size3; i10++) {
            int i11 = i10 % i8;
            ArrayList arrayList6 = (ArrayList) C135P.LJIIIIZZ;
            arrayList6.set(i11, Integer.valueOf(((Number) arrayList6.get(i11)).intValue() + ((Number) ((ArrayList) C135P.LJI).get(i10)).intValue()));
        }
        float f = this.l;
        List<Integer> startupDays = C135P.LJII;
        Intrinsics.checkNotNullParameter(startupDays, "startupDays");
        float f2 = f * C135P.LIZIZ;
        int size4 = ((ArrayList) startupDays).size();
        for (int i12 = 0; i12 < size4; i12++) {
            if (((Number) r8.get(i12)).intValue() >= f2) {
                ((ArrayList) C135P.LJIIIZ).add(Integer.valueOf(i12));
            }
        }
        int i13 = this.g;
        float fFloatValue = 0.0f;
        if (i13 != 1) {
            if (i13 == 2) {
                List<Integer> startupDays2 = C135P.LJII;
                List<Integer> startupTimes = C135P.LJIIIIZZ;
                float f3 = this.n;
                boolean z = this.p;
                Intrinsics.checkNotNullParameter(startupDays2, "startupDays");
                Intrinsics.checkNotNullParameter(startupTimes, "startupTimes");
                if (z) {
                    startupDays2 = startupTimes;
                }
                int size5 = startupDays2.size();
                for (int i14 = 0; i14 < size5; i14++) {
                    fFloatValue += startupDays2.get(i14).floatValue();
                }
                if (fFloatValue >= 1.0f) {
                    int size6 = startupDays2.size();
                    for (int i15 = 0; i15 < size6; i15++) {
                        boolean z2 = C20011013Bh.LIZ;
                        if (startupDays2.get(i15).floatValue() / fFloatValue >= f3) {
                            ((ArrayList) C135P.LJIIJ).add(Integer.valueOf(i15));
                            ((ArrayList) C135P.LJIIJJI).add(Float.valueOf(startupDays2.get(i15).floatValue() / fFloatValue));
                        }
                    }
                }
            }
        } else {
            float f4 = this.f4071m;
            List<Integer> startupTimes2 = C135P.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(startupTimes2, "startupTimes");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList7 = (ArrayList) startupTimes2;
            int size7 = arrayList7.size();
            float fFloatValue2 = 0.0f;
            for (int i16 = 0; i16 < size7; i16++) {
                linkedHashMap.put(Integer.valueOf(i16), arrayList7.get(i16));
                fFloatValue2 += ((Number) arrayList7.get(i16)).floatValue();
            }
            List<Map.Entry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.entrySet(), new Comparator() { // from class: X.02C2
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t3).getValue(), (Integer) ((Map.Entry) t2).getValue());
                }
            });
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
            for (Map.Entry entry : listSortedWith) {
                linkedHashMap2.put(Integer.valueOf(((Number) entry.getKey()).intValue()), Integer.valueOf(((Number) entry.getValue()).intValue()));
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                fFloatValue += ((Number) entry2.getValue()).floatValue();
                ((ArrayList) C135P.LJIIJ).add(entry2.getKey());
                ((ArrayList) C135P.LJIIJJI).add(Float.valueOf(((Number) entry2.getValue()).floatValue() / fFloatValue2));
                if (fFloatValue >= fFloatValue2 * f4) {
                    break;
                }
            }
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        List<Integer> list = C135P.LJIIIZ;
        List<Integer> list2 = C135P.LJIIJ;
        List<Float> list3 = C135P.LJIIJJI;
        ArrayList arrayList10 = (ArrayList) list;
        int size8 = arrayList10.size();
        for (int i17 = 0; i17 < size8; i17++) {
            ArrayList arrayList11 = (ArrayList) list2;
            if (arrayList11.contains(arrayList10.get(i17))) {
                int iIndexOf = arrayList11.indexOf(arrayList10.get(i17));
                arrayList8.add(arrayList10.get(i17));
                arrayList9.add(((ArrayList) list3).get(iIndexOf));
            }
        }
        ArrayList arrayList12 = new ArrayList();
        Iterator it = arrayList8.iterator();
        while (it.hasNext()) {
            Intrinsics.checkNotNullExpressionValue(it.next(), "next(...)");
            arrayList12.add(Long.valueOf(C135P.LJ + (((Number) r1).intValue() * C135P.LIZ * 60 * 1000)));
        }
        if (this.s) {
            ArrayList arrayList13 = new ArrayList();
            ArrayList arrayList14 = new ArrayList();
            int size9 = arrayList12.size();
            for (int i18 = 0; i18 < size9; i18++) {
                if (!DateUtils.LJI(((Number) arrayList12.get(i18)).longValue(), this.z)) {
                    arrayList13.add(arrayList12.get(i18));
                    arrayList14.add(arrayList9.get(i18));
                }
            }
            smartOutputData.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start_strategy", Integer.valueOf(this.g)), TuplesKt.to("app_start_predict_list", arrayList13), TuplesKt.to("score", arrayList14));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip today result: ");
            sb.append(smartOutputData.LIZLLL);
            sb.append(", cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        } else {
            smartOutputData.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start_strategy", Integer.valueOf(this.g)), TuplesKt.to("app_start_predict_list", arrayList12), TuplesKt.to("score", arrayList9));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("result: ");
            sb2.append(smartOutputData.LIZLLL);
            sb2.append(", cost: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb2);
        }
        this.y = smartOutputData;
        return smartOutputData;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background")) {
            if (!AppMonitor.INSTANCE.isAppBackground() && this.x) {
                this.z = System.currentTimeMillis();
                LJIILL();
                this.x = false;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event, "app_enter_background")) {
            return;
        }
        C19946012uF.LIZ(new Runnable() { // from class: X.08Dh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C135N c135n = this.a;
                c135n.getClass();
                String strLJI = C199926134f.LJI("last_app_start_predict", "");
                String strLJI2 = C199926134f.LJI("last_app_start_predict_score", "");
                if (!Intrinsics.areEqual(strLJI, "") && !Intrinsics.areEqual(strLJI2, "")) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<List<Long>>() { // from class: X.08Ap
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    List list = (List) objFromJson;
                    Object objFromJson2 = GsonProtectorUtils.fromJson(new Gson(), strLJI2, new TypeToken<List<Float>>() { // from class: X.08Aq
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    List list2 = (List) objFromJson2;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (c135n.u + jCurrentTimeMillis >= ((Number) list.get(0)).longValue()) {
                            list.remove(0);
                            ((Number) list2.remove(0)).floatValue();
                        } else {
                            SmartOutputData smartOutputData = new SmartOutputData(0);
                            smartOutputData.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start_strategy", Integer.valueOf(c135n.g)), TuplesKt.to("app_start_predict_list", list), TuplesKt.to("score", list2));
                            c135n.LJIIIIZZ(smartOutputData);
                            String json = GsonProtectorUtils.toJson(new Gson(), list);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            C199926134f.LJIILIIL("last_app_start_predict", json);
                            String json2 = GsonProtectorUtils.toJson(new Gson(), list2);
                            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                            C199926134f.LJIILIIL("last_app_start_predict_score", json2);
                            return;
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        C20010613Bd.LIZJ(j, new Runnable() { // from class: X.135Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartOutputData smartOutputDataRunSync = this.a.runSync(smartInputData);
                C135N c135n = this.a;
                if (c135n.q) {
                    this.a.LJIIIIZZ(c135n.LJIILJJIL());
                } else {
                    c135n.LJIIIIZZ(smartOutputDataRunSync);
                }
                SmartService.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onSmartResult(smartOutputDataRunSync);
                }
            }
        });
    }
}
