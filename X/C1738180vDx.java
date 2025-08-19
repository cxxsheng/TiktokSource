package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.im.fps.DropType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738180vDx {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final List<C1738190vDy> LIZJ;
    public final Map<String, Integer> LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;
    public final C1738170vDw LJIIJJI;
    public final List<C1738170vDw> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738180vDx)) {
            return false;
        }
        C1738180vDx c1738180vDx = (C1738180vDx) obj;
        return Intrinsics.areEqual(this.LIZ, c1738180vDx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1738180vDx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1738180vDx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1738180vDx.LIZLLL) && this.LJ == c1738180vDx.LJ && this.LJFF == c1738180vDx.LJFF && this.LJI == c1738180vDx.LJI && this.LJII == c1738180vDx.LJII && this.LJIIIIZZ == c1738180vDx.LJIIIIZZ && this.LJIIIZ == c1738180vDx.LJIIIZ && this.LJIIJ == c1738180vDx.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1738180vDx.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1738180vDx.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<C1738190vDy> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Integer> map2 = this.LIZLLL;
        int iHashCode4 = map2 == null ? 0 : map2.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJII;
        int i4 = (((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        long j5 = this.LJIIJ;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        C1738170vDw c1738170vDw = this.LJIIJJI;
        int iHashCode5 = (i5 + (c1738170vDw == null ? 0 : c1738170vDw.hashCode())) * 31;
        List<C1738170vDw> list2 = this.LJIIL;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "DropMetrics(scene=" + this.LIZ + ", env=" + this.LIZIZ + ", frame=" + this.LIZJ + ", eventList=" + this.LIZLLL + ", hitchTime=" + this.LJ + ", duration=" + this.LJFF + ", hitchFrameDuration=" + this.LJI + ", hitchDuration=" + this.LJII + ", hitchRadio=" + this.LJIIIIZZ + ", dropFrameRadio=" + this.LJIIIZ + ", dropFrameCnt=" + this.LJIIJ + ", topAction=" + this.LJIIJJI + ", actionList=" + this.LJIIL + ')';
    }

    public C1738180vDx() {
        this(null, null, null, null, 0L, 0L, 0L, 0L, 0, 0, 0L, null, null);
    }

    public final void LIZIZ() {
        List<C1738190vDy> list = this.LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C1738190vDy) it.next()).LIZLLL();
            }
        }
        List<Long> list2 = ImDropMonitor.LIZ;
        ImDropMonitor.LJII();
    }

    public static JsonObject LIZ(List list) {
        JsonObject jsonObject = new JsonObject();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1738170vDw c1738170vDw = (C1738170vDw) it.next();
                String strValueOf = String.valueOf(c1738170vDw.LIZ.getValue());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("yyyyyyyyyyyy action trace ");
                sb.append(strValueOf);
                sb.append(' ');
                sb.append(c1738170vDw.LIZJ);
                sb.append(' ');
                IMLog.LIZ(StringBuilderCache.release(sb));
                jsonObject.addProperty(strValueOf, Float.valueOf((c1738170vDw.LIZJ * 100) / c1738170vDw.LIZLLL));
                if (c1738170vDw.LIZIZ > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strValueOf);
                    sb2.append("_cnt");
                    jsonObject.addProperty(StringBuilderCache.release(sb2), Integer.valueOf(c1738170vDw.LIZIZ));
                }
                for (Map.Entry<String, Set<String>> entry : c1738170vDw.LJ.entrySet()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strValueOf);
                    sb3.append('_');
                    sb3.append(entry.getKey());
                    jsonObject.addProperty(StringBuilderCache.release(sb3), CollectionsKt___CollectionsKt.joinToString$default(entry.getValue(), null, null, null, 0, null, null, 63, null));
                }
            }
        }
        return jsonObject;
    }

    public static void LIZJ(C1738180vDx c1738180vDx, double d) {
        String strJoinToString$default;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonObject jsonObjectLIZ = LIZ(c1738180vDx.LJIIL);
        ArrayList arrayList = new ArrayList();
        List<C1738170vDw> list = c1738180vDx.LJIIL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((C1738170vDw) it.next()).LIZ.getValue()));
            }
        }
        linkedHashMap.put("scroll_fps", String.valueOf(d));
        linkedHashMap.put("env", FormatExtensionKtKt.toJSONString(c1738180vDx.LIZIZ));
        linkedHashMap.put("scroll_duration", String.valueOf(c1738180vDx.LJFF));
        linkedHashMap.put("action_trace", jsonObjectLIZ.toString());
        linkedHashMap.put("hitch_frame_duration", String.valueOf(c1738180vDx.LJI));
        linkedHashMap.put("hitch_time", String.valueOf(c1738180vDx.LJ));
        linkedHashMap.put("hitch_duration", String.valueOf(c1738180vDx.LJII));
        linkedHashMap.put("hitch_ratio", String.valueOf(c1738180vDx.LJIIIIZZ));
        linkedHashMap.put("drop_frame_ratio", String.valueOf(c1738180vDx.LJIIIZ));
        linkedHashMap.put("drop_frame_cnt", String.valueOf(c1738180vDx.LJIIJ));
        linkedHashMap.put("hit_events", FormatExtensionKtKt.toJSONString(c1738180vDx.LIZLLL));
        String str = c1738180vDx.LIZ;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("scenes", str);
        if (!(!arrayList.isEmpty())) {
            strJoinToString$default = "";
        } else {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "'", "'", "'", 0, null, null, 56, null);
        }
        linkedHashMap.put("hit_actions", strJoinToString$default);
        C1738170vDw c1738170vDw = c1738180vDx.LJIIJJI;
        if (c1738170vDw != null) {
            linkedHashMap.put("top_action", String.valueOf(c1738170vDw.LIZ.getValue()));
            linkedHashMap.put("top_action_ratio", String.valueOf((c1738170vDw.LIZJ * 100) / c1738170vDw.LIZLLL));
        }
        List<C1738190vDy> list2 = c1738180vDx.LIZJ;
        Object next = null;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (((C1738190vDy) obj).LIZIZ() != DropType.NORMAL) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long jLIZJ = ((C1738190vDy) next).LIZJ();
                    do {
                        Object next2 = it2.next();
                        long jLIZJ2 = ((C1738190vDy) next2).LIZJ();
                        if (jLIZJ < jLIZJ2) {
                            next = next2;
                            jLIZJ = jLIZJ2;
                        }
                    } while (it2.hasNext());
                }
            }
            C1738190vDy c1738190vDy = (C1738190vDy) next;
            if (c1738190vDy != null) {
                linkedHashMap.put("max_frame_trace", LIZ(c1738190vDy.LIZ()).toString());
            }
        }
        if (Intrinsics.areEqual(c1738180vDx.LIZ, "chat_list")) {
            IMLog2.LJIIJ(IMModuleTag.IM_SCROLL_FPS_TRACE, "", MapsKt__MapsKt.mapOf(TuplesKt.to("fps", String.valueOf(d)), TuplesKt.to("top_act", linkedHashMap.get("top_action")), TuplesKt.to("top_act_ratio", linkedHashMap.get("top_action_ratio")), TuplesKt.to("hit_event", linkedHashMap.get("hit_events")), TuplesKt.to("hit_actions", linkedHashMap.get("hit_actions"))));
        }
        C1866710yZG.LJFF("im_scroll_fps_trace", linkedHashMap);
    }

    public C1738180vDx(String str, Map<String, String> map, List<C1738190vDy> list, Map<String, Integer> map2, long j, long j2, long j3, long j4, int i, int i2, long j5, C1738170vDw c1738170vDw, List<C1738170vDw> list2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = list;
        this.LIZLLL = map2;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = j4;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = j5;
        this.LJIIJJI = c1738170vDw;
        this.LJIIL = list2;
    }
}
