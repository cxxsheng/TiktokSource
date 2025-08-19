package com.bytedance.android.latch.internal.perf;

import X.C1537210pzo;
import X.C1537330q00;
import X.C1537340q01;
import X.C1537400q07;
import X.C1537500q0H;
import X.C607202Ih;
import X.InterfaceC1527580pkH;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LatchPerfMetricCollector {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public final List<C1537330q00> LJII = new ArrayList();
    public final List<C1537330q00> LJIIIIZZ = new ArrayList();
    public final Map<String, Long> LJIIL = new LinkedHashMap();
    public final Map<String, Long> LJIILIIL = new LinkedHashMap();
    public final Map<String, Long> LJIILJJIL = new LinkedHashMap();
    public String LJIILL = "fullscreen";
    public TransferType LJIILLIIL = TransferType.NORMAL;
    public String LJIIZILJ = "vmsdk";

    public enum PerfPoints {
        HANDLE_SCHEME_INIT,
        LATCH_START,
        WORKER_READY,
        FILES_LOADED,
        EVALUATE_LATCH_INIT_START,
        EVALUATE_PREFETCH_START,
        EVALUATE_PREFETCH_END,
        JSB_INIT,
        JSB_END,
        ATTACH_START,
        ATTACH_CALLBACK_START,
        ATTACH_CALLBACK_END_TIME,
        ATTACH_CALLBACK_END,
        SEND_JS_EVENT,
        RECEIVE_JS_EVENT
    }

    public enum TransferType {
        NORMAL(LiveAudienceAvatarConfig.DEFAULT),
        OPTIMIZE("optimize");

        public final String displayName;

        public final String getDisplayName() {
            return this.displayName;
        }

        TransferType(String str) {
            this.displayName = str;
        }
    }

    public final void LJ() {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0q03
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b = "native";

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIZILJ = this.b;
                }
            });
        } else {
            this.LJIIZILJ = "native";
        }
    }

    public final void LIZLLL(final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0q04
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILL = value;
                }
            });
        } else {
            this.LJIILL = value;
        }
    }

    public final void LJFF(final TransferType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILLIIL = value;
                }
            });
        } else {
            this.LJIILLIIL = value;
        }
    }

    public final void LIZJ(C1537400q07 c1537400q07, InterfaceC1527580pkH interfaceC1527580pkH) throws JSONException {
        long jMax;
        long jMax2;
        long jMax3;
        long jLongValue;
        Object next;
        long jLongValue2;
        Object next2;
        long jLongValue3;
        long j;
        long j2;
        C1537330q00 next3;
        long j3 = this.LIZ;
        if (j3 <= 0) {
            j3 = this.LIZIZ;
        }
        long j4 = this.LIZIZ;
        long j5 = j4 - j3;
        long jMax4 = Math.max(this.LIZJ - j4, 0L);
        long j6 = this.LIZJ;
        if (j6 > 0) {
            jMax = Math.max(this.LIZLLL - j6, 0L);
        } else {
            jMax = 0;
        }
        long jMax5 = Math.max(this.LIZLLL - this.LIZIZ, 0L);
        long j7 = this.LJ;
        if (j7 > 0) {
            jMax2 = Math.max(this.LJFF - j7, 0L);
        } else {
            jMax2 = 0;
        }
        long j8 = this.LJFF;
        if (j8 > 0) {
            jMax3 = Math.max(this.LJI - j8, 0L);
        } else {
            jMax3 = 0;
        }
        long j9 = this.LJI - this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        if (((ArrayList) this.LJII).isEmpty()) {
            jLongValue = 0;
        } else {
            List<C1537330q00> list = this.LJII;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<C1537330q00> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(it.next().LIZJ));
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                Object next4 = it2.next();
                while (it2.hasNext()) {
                    next4 = Long.valueOf(Math.min(((Number) next4).longValue(), ((Number) it2.next()).longValue()));
                }
                jLongValue = ((Number) next4).longValue() - this.LIZIZ;
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        }
        Iterator it3 = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it3.hasNext()) {
            C1537330q00 c1537330q00 = (C1537330q00) it3.next();
            Iterator<C1537330q00> it4 = this.LJII.iterator();
            while (true) {
                if (it4.hasNext()) {
                    next3 = it4.next();
                    if (Intrinsics.areEqual(next3.LIZ, c1537330q00.LIZ)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            C1537330q00 c1537330q002 = next3;
            if (c1537330q002 != null) {
                arrayList.add(new C1537340q01(c1537330q002.LIZ, c1537330q002.LIZIZ, c1537330q00.LIZJ - c1537330q002.LIZJ));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (this.LJIILLIIL == TransferType.NORMAL) {
            arrayList3.add(new C1537340q01("0", "", this.LJIIJJI - this.LJIIJ));
        }
        if (this.LJIIL.size() == 1) {
            for (Map.Entry entry : ((LinkedHashMap) this.LJIIL).entrySet()) {
                arrayList3.add(new C1537340q01((String) entry.getKey(), "", ((Number) entry.getValue()).longValue() - this.LJIIJ));
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LJIILJJIL).entrySet()) {
            Long l = (Long) ((LinkedHashMap) this.LJIILIIL).get(entry2.getKey());
            if (l != null) {
                arrayList3.add(new C1537340q01((String) entry2.getKey(), "", ((Number) entry2.getValue()).longValue() - l.longValue()));
            }
        }
        long j10 = this.LJIIJJI;
        Iterator it5 = ((LinkedHashMap) this.LJIILJJIL).entrySet().iterator();
        if (!it5.hasNext()) {
            next = null;
        } else {
            next = it5.next();
            if (it5.hasNext()) {
                long jLongValue4 = ((Number) ((Map.Entry) next).getValue()).longValue();
                do {
                    Object next5 = it5.next();
                    long jLongValue5 = ((Number) ((Map.Entry) next5).getValue()).longValue();
                    if (jLongValue4 < jLongValue5) {
                        next = next5;
                        jLongValue4 = jLongValue5;
                    }
                } while (it5.hasNext());
            }
        }
        Map.Entry entry3 = (Map.Entry) next;
        if (entry3 != null) {
            jLongValue2 = ((Number) entry3.getValue()).longValue();
        } else {
            jLongValue2 = 0;
        }
        Iterator it6 = ((LinkedHashMap) this.LJIIL).entrySet().iterator();
        if (!it6.hasNext()) {
            next2 = null;
        } else {
            next2 = it6.next();
            if (it6.hasNext()) {
                long jLongValue6 = ((Number) ((Map.Entry) next2).getValue()).longValue();
                do {
                    Object next6 = it6.next();
                    long jLongValue7 = ((Number) ((Map.Entry) next6).getValue()).longValue();
                    if (jLongValue6 < jLongValue7) {
                        next2 = next6;
                        jLongValue6 = jLongValue7;
                    }
                } while (it6.hasNext());
            }
        }
        Map.Entry entry4 = (Map.Entry) next2;
        if (entry4 != null) {
            jLongValue3 = ((Number) entry4.getValue()).longValue();
        } else {
            jLongValue3 = 0;
        }
        long jMax6 = Math.max(0L, Math.max(j10, Math.max(jLongValue2, jLongValue3)) - j3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pre_handle", j5);
        jSONObject.put("env_ready", jMax4);
        jSONObject.put("io", jMax);
        jSONObject.put("latch_ready", jMax5);
        jSONObject.put("evaluate_latch_init", jMax2);
        jSONObject.put("evaluate_prefetch", jMax3);
        jSONObject.put("1st_blood", jLongValue);
        jSONObject.put("all_latch_cost", j9);
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            C1537340q01 c1537340q01 = (C1537340q01) it7.next();
            StringBuilder sb = new StringBuilder();
            sb.append(c1537340q01.LIZIZ);
            sb.append('_');
            Object intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(c1537340q01.LIZ);
            if (intOrNull == null) {
                intOrNull = c1537340q01.LIZ;
            }
            sb.append(intOrNull);
            sb.append("_jsb_cost");
            jSONObject.put(sb.toString(), c1537340q01.LIZJ);
        }
        Iterator it8 = arrayList3.iterator();
        while (it8.hasNext()) {
            C1537340q01 c1537340q012 = (C1537340q01) it8.next();
            StringBuilder sb2 = new StringBuilder();
            Object intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(c1537340q012.LIZ);
            if (intOrNull2 == null) {
                intOrNull2 = c1537340q012.LIZ;
            }
            sb2.append(intOrNull2);
            sb2.append("_data_transfer");
            jSONObject.put(sb2.toString(), c1537340q012.LIZJ);
        }
        jSONObject.put("total_duration", jMax6);
        if (this.LJIILLIIL == TransferType.NORMAL) {
            if (((ArrayList) this.LJIIIIZZ).size() > 0) {
                j2 = this.LJI - ((C1537330q00) CollectionsKt___CollectionsKt.last((List) this.LJIIIIZZ)).LIZJ;
            } else {
                j2 = 0;
            }
            j = 0;
            jSONObject.put("transfer_profit", Math.max(0L, j2));
        } else {
            j = 0;
        }
        jSONObject.put("actual_profit", Math.max(j, this.LJIIIZ - this.LJFF));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("display_type", this.LJIILL);
        jSONObject2.put("transfer_type", this.LJIILLIIL.getDisplayName());
        jSONObject2.put("engine_type", this.LJIIZILJ);
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        long j11 = this.LIZ;
        if (j11 <= 0) {
            j11 = this.LIZIZ;
        }
        jSONObject5.put("start", j11);
        jSONObject5.put("end", this.LIZIZ);
        jSONObject4.put("pre_handle", jSONObject5);
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("start", this.LIZIZ);
        jSONObject6.put("end", this.LIZJ);
        jSONObject4.put("env_ready", jSONObject6);
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("start", this.LIZJ);
        jSONObject7.put("end", this.LIZLLL);
        jSONObject4.put("io", jSONObject7);
        JSONObject jSONObject8 = new JSONObject();
        jSONObject8.put("start", this.LJ);
        jSONObject8.put("end", this.LJFF);
        jSONObject4.put("evaluate_latch_init", jSONObject8);
        JSONObject jSONObject9 = new JSONObject();
        jSONObject9.put("start", this.LJFF);
        jSONObject9.put("end", this.LJI);
        jSONObject4.put("evaluate_prefetch", jSONObject9);
        JSONArray jSONArray = new JSONArray();
        for (Pair pair : SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(this.LJIIIIZZ), new ALambdaS915S0100000_31(this, 39))) {
            C1537330q00 c1537330q003 = (C1537330q00) pair.getFirst();
            C1537330q00 c1537330q004 = (C1537330q00) pair.getSecond();
            String str = c1537330q003.LIZ;
            String str2 = c1537330q003.LIZIZ;
            arrayList.add(new C1537340q01(str, str2, c1537330q004.LIZJ - c1537330q003.LIZJ));
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("method", str2);
            jSONObject10.put("callbackId", str);
            jSONObject10.put("jsb_start", c1537330q003.LIZJ);
            jSONObject10.put("jsb_end", c1537330q004.LIZJ);
            Long l2 = (Long) ((LinkedHashMap) this.LJIIL).get(str);
            Long l3 = (Long) ((LinkedHashMap) this.LJIILJJIL).get(str);
            Long l4 = (Long) ((LinkedHashMap) this.LJIILIIL).get(str);
            if (l2 != null) {
                jSONObject10.put("transfer_start", this.LJIIJ);
                jSONObject10.put("transfer_end", l2.longValue());
            } else if (l3 != null && l4 != null) {
                jSONObject10.put("transfer_start", l3.longValue());
                jSONObject10.put("transfer_end", l4.longValue());
            }
            jSONArray.put(jSONObject10);
        }
        Iterator it9 = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it9.hasNext()) {
            C1537330q00 c1537330q005 = (C1537330q00) it9.next();
            Iterator<C1537330q00> it10 = this.LJII.iterator();
            while (it10.hasNext() && !Intrinsics.areEqual(it10.next().LIZ, c1537330q005.LIZ)) {
            }
        }
        jSONObject4.put("jsb", jSONArray);
        JSONObject jSONObject11 = new JSONObject();
        jSONObject11.put("start", this.LJIIIZ);
        jSONObject4.put("lynx", jSONObject11);
        C1537500q0H c1537500q0H = new C1537500q0H(jSONObject, jSONObject2, jSONObject3, jSONObject4);
        if (c1537400q07 != null) {
            c1537400q07.LIZLLL(interfaceC1527580pkH, c1537500q0H);
        }
    }

    public final void LIZIZ(long j, PerfPoints perfPoints, String str, String str2) {
        switch (C1537210pzo.LIZ[perfPoints.ordinal()]) {
            case 1:
                this.LIZ = j;
                break;
            case 2:
                this.LIZIZ = j;
                break;
            case 3:
                this.LIZJ = j;
                break;
            case 4:
                this.LIZLLL = j;
                break;
            case 5:
                this.LJ = j;
                break;
            case 6:
                this.LJFF = j;
                break;
            case 7:
                this.LJI = j;
                break;
            case 8:
                this.LJIIIZ = System.currentTimeMillis();
                break;
            case 9:
                this.LJIIJ = j;
                break;
            case 10:
                this.LJIIL.put(str, Long.valueOf(j));
                break;
            case 11:
                this.LJIIJJI = j;
                break;
            case 12:
                ((ArrayList) this.LJII).add(new C1537330q00(str, str2, j));
                break;
            case 13:
                ((ArrayList) this.LJIIIIZZ).add(new C1537330q00(str, str2, j));
                break;
            case 14:
                this.LJIILIIL.put(str, Long.valueOf(j));
                break;
            case 15:
                this.LJIILJJIL.put(str, Long.valueOf(j));
                break;
        }
    }

    public static void LIZ(final LatchPerfMetricCollector latchPerfMetricCollector, final PerfPoints key, String str, String str2, long j, int i) {
        final long jCurrentTimeMillis = j;
        final String methodName = str2;
        final String callbackId = str;
        if ((i & 2) != 0) {
            callbackId = "";
        }
        if ((i & 4) != 0) {
            methodName = "";
        }
        if ((i & 8) != 0) {
            jCurrentTimeMillis = -1;
        }
        latchPerfMetricCollector.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0q02
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(jCurrentTimeMillis, key, callbackId, methodName);
                }
            });
        } else {
            latchPerfMetricCollector.LIZIZ(jCurrentTimeMillis, key, callbackId, methodName);
        }
    }
}
