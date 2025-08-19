package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.biz.common.monitor.PoiMetricNames;
import com.bytedance.locallife.biz.common.monitor.PoiMonitorScenes;
import com.bytedance.locallife.host.tempo2.POITempo2Config;
import com.bytedance.locallife.host.tempo2.preload.TempoPreloadHelper;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902970zVk extends C1908710zf0 {
    public static final C1902970zVk LIZ = new C1902970zVk();

    public final void LJIIJ() {
        Map<String, Map<String, C1522600pcF<C1902950zVi>>> mapLIZIZ;
        Collection<Map<String, C1522600pcF<C1902950zVi>>> collectionValues;
        Collection collectionValues2;
        boolean z = TempoPreloadHelper.LIZ;
        Lazy lazy = POITempo2Config.LIZ;
        ArrayList arrayList = new ArrayList();
        C1902910zVe c1902910zVeLIZIZ = POITempo2Config.LIZIZ();
        if (c1902910zVeLIZIZ != null && (mapLIZIZ = c1902910zVeLIZIZ.LIZIZ()) != null && (collectionValues = mapLIZIZ.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (map != null && (collectionValues2 = map.values()) != null) {
                    Iterator it2 = collectionValues2.iterator();
                    while (it2.hasNext()) {
                        List listLIZ = ((C1522600pcF) it2.next()).LIZ();
                        if (listLIZ != null) {
                            arrayList.addAll(listLIZ);
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(POITempo2Config.LIZ());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            C1902950zVi c1902950zVi = (C1902950zVi) next;
            if (c1902950zVi != null && c1902950zVi.LJ() == 1) {
                arrayList2.add(next);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            final C1902950zVi c1902950zVi2 = (C1902950zVi) it4.next();
            if (c1902950zVi2 != null) {
                ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0zVg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TempoPreloadHelper.LIZ) {
                            return;
                        }
                        if (TempoPreloadHelper.LIZIZ(c1902950zVi2.LJIIIIZZ())) {
                            C952350amU.LIZLLL(new RunnableC1896520zLL(c1902950zVi2, "proto_tree"));
                        }
                        if (TempoPreloadHelper.LIZIZ(c1902950zVi2.LJIIIZ())) {
                            C952350amU.LIZLLL(new RunnableC1896520zLL(c1902950zVi2, "view_tree"));
                        }
                    }
                }, c1902950zVi2.LIZLLL(), TimeUnit.MILLISECONDS);
            }
        }
        TempoPreloadHelper.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(com.ss.android.ugc.aweme.poi.model.PoiBundle r3) {
        /*
            if (r3 == 0) goto L16
            java.lang.String r2 = X.C1903000zVn.LIZ(r3)
            java.util.Map<java.lang.String, java.lang.String> r1 = X.C1902980zVl.LIZIZ
            r0 = r1
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.remove(r2)
            if (r0 != 0) goto L1a
        L16:
            java.lang.String r0 = X.C167H.LIZJ()
        L1a:
            if (r3 == 0) goto L1e
            r3.sessionId = r0
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1902970zVk.LJIIL(com.ss.android.ugc.aweme.poi.model.PoiBundle):void");
    }

    @Override // X.C1908710zf0
    public final PoiDetailBizContainerFragment LIZIZ(FragmentActivity activity, PoiBundle poiBundle, C1913900znN pageParams, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        LJIIL(poiBundle);
        return super.LIZIZ(activity, poiBundle, pageParams, str);
    }

    public final void LJIIJJI(Context context, String str, Intent intent, Function1<? super String, Unit> function1) {
        if (context == null) {
            return;
        }
        String strLIZ = C1902990zVm.LIZ(PoiMonitorScenes.POI_DETAIL_PAGE_MONITOR);
        if (intent != null) {
            intent.putExtra("monitor_id", strLIZ);
        }
        C1902990zVm.LIZIZ(strLIZ, PoiMetricNames.POI_DETAIL_API_DURATION);
        if (function1 != null) {
            function1.invoke(strLIZ);
        }
    }

    @Override // X.C1908710zf0
    public final boolean LJFF(FragmentActivity activity, PoiBundle poiBundle, C1913900znN pageParams, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        C0B0O.LIZ();
        LJIIL(poiBundle);
        if (super.LJFF(activity, poiBundle, pageParams, str)) {
            WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper = WholeProcessOptimizationWrapper.LIZ;
            if (poiBundle != null) {
                str2 = poiBundle.bizCode;
            } else {
                str2 = null;
            }
            wholeProcessOptimizationWrapper.LJFF(str2);
            return true;
        }
        return false;
    }

    @Override // X.C1908710zf0
    public final boolean LJ(FragmentActivity activity, PoiBundle poiBundle, String str, Intent intent, String uuid, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LJIIL(poiBundle);
        if (super.LJ(activity, poiBundle, str, intent, uuid, j)) {
            WholeProcessOptimizationWrapper.LIZ.LJFF(poiBundle.bizCode);
            return true;
        }
        return false;
    }
}
