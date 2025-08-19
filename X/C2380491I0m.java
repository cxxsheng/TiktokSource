package X;

import android.os.Build;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.monitor.JankFrameData;
import com.ss.android.ugc.aweme.search.monitor.JankReason;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380491I0m {
    public static C1214560hbP LIZ(long j, List datas) throws JSONException {
        Object next;
        Object next2;
        Object next3;
        C2380421I0f c2380421I0f;
        String str;
        C1G9V c1g9v;
        Object next4;
        C2380421I0f c2380421I0f2;
        String str2;
        C1G9V c1g9v2;
        Object next5;
        String str3;
        Object next6;
        String str4;
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        List<C2380511I0o> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        Iterator it = datas.iterator();
        List<JankFrameData> list = null;
        while (it.hasNext()) {
            C0Z8Q c0z8q = (C0Z8Q) it.next();
            if (c0z8q instanceof C2380551I0s) {
                C2380551I0s c2380551I0s = (C2380551I0s) c0z8q;
                List<C2380421I0f> list2 = c2380551I0s.LIZ;
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new C2380521I0p((C2380421I0f) it2.next()));
                    }
                }
                List<C2380421I0f> list3 = c2380551I0s.LIZIZ;
                if (list3 != null) {
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList7.add(new C2380511I0o((C2380421I0f) it3.next(), TraceType.CARDS_RECYCLED));
                    }
                }
                List<C2380421I0f> list4 = c2380551I0s.LIZJ;
                if (list4 != null) {
                    Iterator<T> it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(new C2380511I0o((C2380421I0f) it4.next(), TraceType.CARD_ATTACH));
                    }
                }
                List<C2380421I0f> list5 = c2380551I0s.LIZLLL;
                if (list5 != null) {
                    Iterator<T> it5 = list5.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(new C2380511I0o((C2380421I0f) it5.next(), TraceType.CARD_MEASURE_LAYOUT));
                    }
                }
                List<C2380421I0f> list6 = c2380551I0s.LJ;
                if (list6 != null) {
                    Iterator<T> it6 = list6.iterator();
                    while (it6.hasNext()) {
                        arrayList6.add(new C2380511I0o((C2380421I0f) it6.next(), TraceType.CARD_MEASURE_LAYOUT));
                    }
                }
            }
            if (c0z8q instanceof C1213480hZf) {
                C1213480hZf c1213480hZf = (C1213480hZf) c0z8q;
                Iterator<T> it7 = c1213480hZf.LJIIJ.iterator();
                while (it7.hasNext()) {
                    arrayList3.add(new C2380511I0o((C2380421I0f) it7.next(), TraceType.CARD_CREATE));
                }
                Iterator<T> it8 = c1213480hZf.LJIIIZ.iterator();
                while (it8.hasNext()) {
                    arrayList4.add(new C2380511I0o((C2380421I0f) it8.next(), TraceType.CARD_BIND));
                }
            }
            if (c0z8q instanceof C1213500hZh) {
                Iterator<T> it9 = ((C1213500hZh) c0z8q).LIZLLL.iterator();
                while (it9.hasNext()) {
                    arrayList2.add(new C2380561I0t((C2380421I0f) it9.next()));
                }
            }
            if ((c0z8q instanceof C1213490hZg) && Build.VERSION.SDK_INT >= 26) {
                list = ((C1213490hZg) c0z8q).LJIILJJIL;
            }
            if (c0z8q instanceof C2380411I0e) {
                listEmptyList = ((C2380411I0e) c0z8q).LIZ;
            }
        }
        if (Build.VERSION.SDK_INT >= 26 && list != null) {
            for (JankFrameData jankFrameData : list) {
                Iterator it10 = arrayList.iterator();
                while (it10.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it10.next());
                }
                Iterator<T> it11 = listEmptyList.iterator();
                while (it11.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it11.next());
                }
                Iterator it12 = arrayList3.iterator();
                while (it12.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it12.next());
                }
                Iterator it13 = arrayList4.iterator();
                while (it13.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it13.next());
                }
                Iterator it14 = arrayList5.iterator();
                while (it14.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it14.next());
                }
                Iterator it15 = arrayList6.iterator();
                while (it15.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it15.next());
                }
                Iterator it16 = arrayList7.iterator();
                while (it16.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it16.next());
                }
                Iterator it17 = arrayList2.iterator();
                while (it17.hasNext()) {
                    jankFrameData.LIZLLL((C2380511I0o) it17.next());
                }
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj : listEmptyList) {
            if (((C2380511I0o) obj).LIZIZ == TraceType.CARD_PREFETCH) {
                arrayList8.add(obj);
            }
        }
        Iterator<T> it18 = listEmptyList.iterator();
        while (true) {
            if (it18.hasNext()) {
                next = it18.next();
                if (((C2380511I0o) next).LIZIZ == TraceType.LOAD_MORE) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2380511I0o c2380511I0o = (C2380511I0o) next;
        if (c2380511I0o != null) {
            Iterator it19 = arrayList.iterator();
            while (true) {
                if (!it19.hasNext()) {
                    break;
                }
                C2380521I0p c2380521I0p = (C2380521I0p) it19.next();
                if (c2380521I0p.LIZ(c2380511I0o)) {
                    c2380521I0p.LJII = c2380511I0o.LIZ;
                    break;
                }
            }
            Iterator it20 = arrayList8.iterator();
            while (true) {
                if (!it20.hasNext()) {
                    break;
                }
                C2380511I0o c2380511I0o2 = (C2380511I0o) it20.next();
                if (c2380511I0o2.LIZ(c2380511I0o)) {
                    Intrinsics.checkNotNull(c2380511I0o2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.CardPrefetchTrace");
                    ((C2380531I0q) c2380511I0o2).LJFF = c2380511I0o.LIZ;
                    break;
                }
            }
        }
        Iterator<T> it21 = listEmptyList.iterator();
        while (true) {
            if (it21.hasNext()) {
                next2 = it21.next();
                if (((C2380511I0o) next2).LIZIZ == TraceType.CARD_CACHE_POP) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C2380511I0o c2380511I0o3 = (C2380511I0o) next2;
        if (c2380511I0o3 != null) {
            Iterator it22 = arrayList.iterator();
            while (true) {
                if (!it22.hasNext()) {
                    break;
                }
                C2380521I0p c2380521I0p2 = (C2380521I0p) it22.next();
                if (c2380521I0p2.LIZ(c2380511I0o3)) {
                    ((ArrayList) c2380521I0p2.LJIIIIZZ).add(c2380511I0o3);
                    break;
                }
            }
            Iterator it23 = arrayList8.iterator();
            while (true) {
                if (!it23.hasNext()) {
                    break;
                }
                C2380511I0o c2380511I0o4 = (C2380511I0o) it23.next();
                if (c2380511I0o4.LIZ(c2380511I0o3)) {
                    Intrinsics.checkNotNull(c2380511I0o4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.CardPrefetchTrace");
                    ((ArrayList) ((C2380531I0q) c2380511I0o4).LJI).add(c2380511I0o3);
                    break;
                }
            }
        }
        for (C2380511I0o c2380511I0o5 : listEmptyList) {
            int i = C1G9Y.LIZ[c2380511I0o5.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        arrayList6.add(c2380511I0o5);
                    }
                } else {
                    arrayList3.add(c2380511I0o5);
                }
            } else {
                arrayList4.add(c2380511I0o5);
            }
        }
        Iterator it24 = arrayList3.iterator();
        while (it24.hasNext()) {
            C2380511I0o c2380511I0o6 = (C2380511I0o) it24.next();
            Iterator it25 = arrayList8.iterator();
            while (true) {
                if (!it25.hasNext()) {
                    break;
                }
                C2380511I0o c2380511I0o7 = (C2380511I0o) it25.next();
                if (c2380511I0o7.LIZ(c2380511I0o6)) {
                    Intrinsics.checkNotNull(c2380511I0o7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.CardPrefetchTrace");
                    List<C1G9V> list7 = ((C2380531I0q) c2380511I0o7).LIZLLL;
                    C2380421I0f c2380421I0f3 = c2380511I0o6.LIZ;
                    Intrinsics.checkNotNull(c2380421I0f3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.base.CardTrace");
                    ((ArrayList) list7).add(c2380421I0f3);
                    break;
                }
            }
            Iterator it26 = arrayList.iterator();
            while (true) {
                if (!it26.hasNext()) {
                    break;
                }
                C2380521I0p c2380521I0p3 = (C2380521I0p) it26.next();
                C2380421I0f c2380421I0f4 = c2380511I0o6.LIZ;
                long j2 = c2380421I0f4.LIZIZ;
                C2380421I0f c2380421I0f5 = c2380521I0p3.LIZ;
                if (j2 >= c2380421I0f5.LIZIZ && c2380421I0f4.LIZJ <= c2380421I0f5.LIZJ) {
                    List<C1G9V> list8 = c2380521I0p3.LIZJ;
                    Intrinsics.checkNotNull(c2380421I0f4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.base.CardTrace");
                    ((ArrayList) list8).add(c2380421I0f4);
                    break;
                }
            }
            Iterator it27 = arrayList2.iterator();
            while (true) {
                if (it27.hasNext()) {
                    C2380561I0t c2380561I0t = (C2380561I0t) it27.next();
                    if (!c2380561I0t.LIZJ) {
                        C2380421I0f c2380421I0f6 = c2380511I0o6.LIZ;
                        long j3 = c2380421I0f6.LIZIZ;
                        C2380421I0f c2380421I0f7 = c2380561I0t.LIZ;
                        if (j3 >= c2380421I0f7.LIZIZ && c2380421I0f6.LIZJ <= c2380421I0f7.LIZJ) {
                            c2380561I0t.LIZJ = true;
                            break;
                        }
                    }
                }
            }
        }
        Iterator it28 = arrayList4.iterator();
        while (it28.hasNext()) {
            C2380511I0o c2380511I0o8 = (C2380511I0o) it28.next();
            Iterator it29 = arrayList8.iterator();
            while (true) {
                if (!it29.hasNext()) {
                    break;
                }
                C2380511I0o c2380511I0o9 = (C2380511I0o) it29.next();
                if (c2380511I0o9.LIZ(c2380511I0o8)) {
                    Intrinsics.checkNotNull(c2380511I0o9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.CardPrefetchTrace");
                    List<C1G9V> list9 = ((C2380531I0q) c2380511I0o9).LJ;
                    C2380421I0f c2380421I0f8 = c2380511I0o8.LIZ;
                    Intrinsics.checkNotNull(c2380421I0f8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.base.CardTrace");
                    ((ArrayList) list9).add(c2380421I0f8);
                    break;
                }
            }
            Iterator it30 = arrayList.iterator();
            while (true) {
                if (!it30.hasNext()) {
                    break;
                }
                C2380521I0p c2380521I0p4 = (C2380521I0p) it30.next();
                C2380421I0f c2380421I0f9 = c2380511I0o8.LIZ;
                long j4 = c2380421I0f9.LIZIZ;
                C2380421I0f c2380421I0f10 = c2380521I0p4.LIZ;
                if (j4 >= c2380421I0f10.LIZIZ && c2380421I0f9.LIZJ <= c2380421I0f10.LIZJ) {
                    List<C1G9V> list10 = c2380521I0p4.LIZLLL;
                    Intrinsics.checkNotNull(c2380421I0f9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.base.CardTrace");
                    ((ArrayList) list10).add(c2380421I0f9);
                    break;
                }
            }
            Iterator it31 = arrayList2.iterator();
            while (true) {
                if (it31.hasNext()) {
                    C2380561I0t c2380561I0t2 = (C2380561I0t) it31.next();
                    if (!c2380561I0t2.LIZJ) {
                        C2380421I0f c2380421I0f11 = c2380511I0o8.LIZ;
                        long j5 = c2380421I0f11.LIZIZ;
                        C2380421I0f c2380421I0f12 = c2380561I0t2.LIZ;
                        if (j5 >= c2380421I0f12.LIZIZ && c2380421I0f11.LIZJ <= c2380421I0f12.LIZJ) {
                            c2380561I0t2.LIZJ = true;
                            break;
                        }
                    }
                }
            }
        }
        Iterator it32 = arrayList5.iterator();
        while (it32.hasNext()) {
            C2380511I0o c2380511I0o10 = (C2380511I0o) it32.next();
            Iterator it33 = arrayList.iterator();
            while (true) {
                if (!it33.hasNext()) {
                    break;
                }
                C2380521I0p c2380521I0p5 = (C2380521I0p) it33.next();
                if (c2380521I0p5.LIZ(c2380511I0o10)) {
                    ((ArrayList) c2380521I0p5.LJ).add(c2380511I0o10.LIZ);
                    break;
                }
            }
            Iterator it34 = arrayList2.iterator();
            while (true) {
                if (it34.hasNext()) {
                    C2380561I0t c2380561I0t3 = (C2380561I0t) it34.next();
                    if (!c2380561I0t3.LIZJ && c2380561I0t3.LIZ(c2380511I0o10)) {
                        c2380561I0t3.LIZJ = true;
                        break;
                    }
                }
            }
        }
        Iterator it35 = arrayList6.iterator();
        while (it35.hasNext()) {
            C2380511I0o c2380511I0o11 = (C2380511I0o) it35.next();
            Iterator it36 = arrayList.iterator();
            while (true) {
                if (!it36.hasNext()) {
                    break;
                }
                C2380521I0p c2380521I0p6 = (C2380521I0p) it36.next();
                if (c2380521I0p6.LIZ(c2380511I0o11)) {
                    ((ArrayList) c2380521I0p6.LJFF).add(c2380511I0o11.LIZ);
                    break;
                }
            }
            Iterator it37 = arrayList2.iterator();
            while (true) {
                if (it37.hasNext()) {
                    C2380561I0t c2380561I0t4 = (C2380561I0t) it37.next();
                    if (!c2380561I0t4.LIZJ && c2380561I0t4.LIZ(c2380511I0o11)) {
                        c2380561I0t4.LIZJ = true;
                        break;
                    }
                }
            }
        }
        if (list != null && !list.isEmpty() && Build.VERSION.SDK_INT >= 26) {
            if (list != null) {
                C1214560hbP c1214560hbP = null;
                JankFrameData jankFrameData2 = null;
                for (JankFrameData jankFrameData3 : list) {
                    C1214560hbP jankInfo = jankFrameData3.LIZJ();
                    Intrinsics.checkNotNullParameter(jankInfo, "jankInfo");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Scene.SCENE_SERVICE, jankFrameData3.LIZJ);
                    jSONObject.put("scroll_id", j);
                    jSONObject.put("stutter_frame_duration", jankInfo.LIZIZ);
                    jSONObject.put("stutter_reason", jankInfo.LIZ.getKey());
                    jSONObject.put("stutter_reason_duration", jankInfo.LJIIIIZZ);
                    jSONObject.put("stutter_blame_segment", jankInfo.LIZJ);
                    jSONObject.put("card_names", jankInfo.LIZLLL);
                    jSONObject.put("expressive_card_names", jankInfo.LJ);
                    jSONObject.put("card_create_names", jankInfo.LJFF);
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(jankInfo.LJI)) {
                        jSONObject.put("card_module_names", jankInfo.LJI);
                    }
                    jSONObject.put("card_count", jankInfo.LJII);
                    Map<String, ? extends Object> map = jankInfo.LJIIIZ;
                    if (map != null) {
                        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_stutter_frame_detail", jSONObject, "com.ss.android.ugc.aweme.search.monitor.JankFrameReporter", "com.ss.android.ugc.aweme.search.monitor.JankFrameReporter", "postEvent", "(Lcom/ss/android/ugc/aweme/search/monitor/JankFrameData;Lcom/ss/android/ugc/aweme/search/monitor/JankInfo;J)V", "0");
                    if (jankInfo.LIZ != JankReason.BLOCK_FROM_LAST_FRAME && (jankFrameData2 == null || jankFrameData3.LIZ.LIZ > jankFrameData2.LIZ.LIZ)) {
                        jankFrameData2 = jankFrameData3;
                        c1214560hbP = jankInfo;
                    }
                }
                if (c1214560hbP != null) {
                    return c1214560hbP;
                }
            }
            return new C1214560hbP(JankReason.UNKNOWN, (Long) null);
        }
        Iterator it38 = arrayList.iterator();
        while (it38.hasNext()) {
            C2380521I0p c2380521I0p7 = (C2380521I0p) it38.next();
            Iterator it39 = ((ArrayList) c2380521I0p7.LIZJ).iterator();
            long j6 = 0;
            long j7 = 0;
            while (it39.hasNext()) {
                j7 += ((C2380421I0f) it39.next()).LIZ;
            }
            if (j7 >= 50) {
                JankReason jankReason = JankReason.CARD_CREATE;
                Iterator it40 = ((ArrayList) c2380521I0p7.LIZJ).iterator();
                if (!it40.hasNext()) {
                    next5 = null;
                } else {
                    next5 = it40.next();
                    if (it40.hasNext()) {
                        long j8 = ((C2380421I0f) next5).LIZ;
                        do {
                            Object next7 = it40.next();
                            long j9 = ((C2380421I0f) next7).LIZ;
                            if (j8 < j9) {
                                next5 = next7;
                                j8 = j9;
                            }
                        } while (it40.hasNext());
                    }
                }
                C1G9V c1g9v3 = (C1G9V) next5;
                if (c1g9v3 != null) {
                    str3 = c1g9v3.LIZLLL;
                } else {
                    str3 = null;
                }
                return new C1214560hbP(jankReason, str3);
            }
            Iterator it41 = ((ArrayList) c2380521I0p7.LIZLLL).iterator();
            while (it41.hasNext()) {
                j6 += ((C2380421I0f) it41.next()).LIZ;
            }
            if (j6 >= 50) {
                JankReason jankReason2 = JankReason.CARD_BIND;
                Iterator it42 = ((ArrayList) c2380521I0p7.LIZLLL).iterator();
                if (!it42.hasNext()) {
                    next6 = null;
                } else {
                    next6 = it42.next();
                    if (it42.hasNext()) {
                        long j10 = ((C2380421I0f) next6).LIZ;
                        do {
                            Object next8 = it42.next();
                            long j11 = ((C2380421I0f) next8).LIZ;
                            if (j10 < j11) {
                                next6 = next8;
                                j10 = j11;
                            }
                        } while (it42.hasNext());
                    }
                }
                C1G9V c1g9v4 = (C1G9V) next6;
                if (c1g9v4 != null) {
                    str4 = c1g9v4.LIZLLL;
                } else {
                    str4 = null;
                }
                return new C1214560hbP(jankReason2, str4);
            }
        }
        Iterator it43 = arrayList3.iterator();
        while (true) {
            if (!it43.hasNext()) {
                break;
            }
            Object next9 = it43.next();
            if (((C2380511I0o) next9).LIZ.LIZ >= 50) {
                if (next9 != null) {
                    JankReason jankReason3 = JankReason.CARD_CREATE;
                    Iterator it44 = arrayList3.iterator();
                    if (!it44.hasNext()) {
                        next4 = null;
                    } else {
                        next4 = it44.next();
                        if (it44.hasNext()) {
                            long j12 = ((C2380511I0o) next4).LIZ.LIZ;
                            do {
                                Object next10 = it44.next();
                                long j13 = ((C2380511I0o) next10).LIZ.LIZ;
                                if (j12 < j13) {
                                    next4 = next10;
                                    j12 = j13;
                                }
                            } while (it44.hasNext());
                        }
                    }
                    C2380511I0o c2380511I0o12 = (C2380511I0o) next4;
                    if (c2380511I0o12 != null) {
                        c2380421I0f2 = c2380511I0o12.LIZ;
                    } else {
                        c2380421I0f2 = null;
                    }
                    if ((c2380421I0f2 instanceof C1G9V) && (c1g9v2 = (C1G9V) c2380421I0f2) != null) {
                        str2 = c1g9v2.LIZLLL;
                    } else {
                        str2 = null;
                    }
                    return new C1214560hbP(jankReason3, str2);
                }
            }
        }
        Iterator it45 = arrayList4.iterator();
        while (true) {
            if (!it45.hasNext()) {
                break;
            }
            Object next11 = it45.next();
            if (((C2380511I0o) next11).LIZ.LIZ >= 50) {
                if (next11 != null) {
                    JankReason jankReason4 = JankReason.CARD_BIND;
                    Iterator it46 = arrayList4.iterator();
                    if (!it46.hasNext()) {
                        next3 = null;
                    } else {
                        next3 = it46.next();
                        if (it46.hasNext()) {
                            long j14 = ((C2380511I0o) next3).LIZ.LIZ;
                            do {
                                Object next12 = it46.next();
                                long j15 = ((C2380511I0o) next12).LIZ.LIZ;
                                if (j14 < j15) {
                                    next3 = next12;
                                    j14 = j15;
                                }
                            } while (it46.hasNext());
                        }
                    }
                    C2380511I0o c2380511I0o13 = (C2380511I0o) next3;
                    if (c2380511I0o13 != null) {
                        c2380421I0f = c2380511I0o13.LIZ;
                    } else {
                        c2380421I0f = null;
                    }
                    if ((c2380421I0f instanceof C1G9V) && (c1g9v = (C1G9V) c2380421I0f) != null) {
                        str = c1g9v.LIZLLL;
                    } else {
                        str = null;
                    }
                    return new C1214560hbP(jankReason4, str);
                }
            }
        }
        Iterator it47 = arrayList.iterator();
        while (true) {
            if (!it47.hasNext()) {
                break;
            }
            Object next13 = it47.next();
            if (((C2380511I0o) next13).LIZ.LIZ >= 50) {
                if (next13 != null) {
                    return new C1214560hbP(JankReason.CARD_RECYCLE, (Long) null);
                }
            }
        }
        Iterator it48 = arrayList2.iterator();
        while (true) {
            if (!it48.hasNext()) {
                break;
            }
            Object next14 = it48.next();
            if (!((C2380561I0t) next14).LIZJ) {
                if (next14 != null) {
                    return new C1214560hbP(JankReason.TIME_COST_MESSAGE, (Long) null);
                }
            }
        }
        return new C1214560hbP(JankReason.UNKNOWN, (Long) null);
    }
}
