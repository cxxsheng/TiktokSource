package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.route_monitor.impl.biz_event.BizEventDataRecorder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0icA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253470icA {
    public final ArrayList<C1253500icD> LIZ = new ArrayList<>();
    public final ArrayList<C1253500icD> LIZIZ = new ArrayList<>();
    public int LIZJ;
    public final String LIZLLL;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "makeReportData().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject LIZIZ() throws JSONException {
        ArrayList<C1253500icD> arrayList = this.LIZ;
        ArrayList<C1253500icD> arrayList2 = this.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route_out_session", this.LIZLLL);
        ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size());
        synchronized (arrayList) {
            arrayList3.addAll(arrayList);
        }
        synchronized (arrayList2) {
            arrayList3.addAll(arrayList2);
        }
        jSONObject.put("combine_route_biz_event", C599902Fm.LJII(arrayList3));
        jSONObject.put("report_reason", this.LIZJ);
        return jSONObject;
    }

    public final void LIZ(List<C1253500icD> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.LIZ) {
            this.LIZ.addAll(list);
        }
    }

    public C1253470icA(String str) {
        List<C1253500icD> list;
        this.LIZLLL = str;
        BizEventDataRecorder bizEventDataRecorder = BizEventDataRecorder.LJ;
        long jUptimeMillis = SystemClock.uptimeMillis();
        bizEventDataRecorder.getClass();
        LinkedList<C1253500icD> linkedList = BizEventDataRecorder.LIZLLL;
        synchronized (linkedList) {
            if (linkedList.isEmpty()) {
                list = CollectionsKt__CollectionsKt.emptyList();
            } else {
                Iterator it = CollectionsKt___CollectionsKt.withIndex(linkedList).iterator();
                while (true) {
                    if (it.hasNext()) {
                        IndexedValue indexedValue = (IndexedValue) it.next();
                        if (jUptimeMillis - ((C1253500icD) indexedValue.getValue()).LIZLLL > BizEventDataRecorder.LJ.LIZLLL().LIZJ) {
                            if (indexedValue.getIndex() > 0) {
                                list = BizEventDataRecorder.LIZLLL.subList(0, indexedValue.getIndex());
                                Intrinsics.checkExpressionValueIsNotNull(list, "bizEventQueue.subList(0, it.index)");
                            } else {
                                list = CollectionsKt__CollectionsKt.emptyList();
                            }
                        }
                    } else {
                        list = CollectionsKt___CollectionsKt.toList(BizEventDataRecorder.LIZLLL);
                        break;
                    }
                }
            }
        }
        LIZ(list);
    }
}
