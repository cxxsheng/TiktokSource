package X;

import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.performance.ALSFirstFrameMonitorSwitch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882890yzM {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public static void LIZ(C756970Tfw params) {
        HashMap<String, C1882880yzL> map;
        ?? arrayList;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        Intrinsics.checkNotNullParameter(params, "params");
        ALSComponentFirstFrameMonitor$MonitorScene scene = params.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ALSFirstFrameMonitorSwitch.LIZ() || (map = C1882900yzN.LIZ.get(scene)) == null) {
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            arrayList = new ArrayList();
            for (Map.Entry<String, C1882880yzL> entry : map.entrySet()) {
                String key = entry.getKey();
                Long l = entry.getValue().LIZ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l2 = entry.getValue().LIZIZ;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                Long l3 = entry.getValue().LIZJ;
                if (l3 != null) {
                    jLongValue3 = l3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                Long l4 = entry.getValue().LIZLLL;
                if (l4 != null) {
                    jLongValue4 = l4.longValue();
                } else {
                    jLongValue4 = 0;
                }
                Long l5 = entry.getValue().LJ;
                if (l5 != null) {
                    jLongValue5 = l5.longValue();
                } else {
                    jLongValue5 = 0;
                }
                Long l6 = entry.getValue().LJFF;
                if (l6 != null) {
                    jLongValue6 = l6.longValue();
                } else {
                    jLongValue6 = 0;
                }
                Long l7 = entry.getValue().LJI;
                if (l7 != null) {
                    jLongValue7 = l7.longValue();
                } else {
                    jLongValue7 = 0;
                }
                arrayList.add(new C1882910yzO(key, jLongValue, jLongValue2, jLongValue3, jLongValue4, jLongValue5, jLongValue6, jLongValue7));
            }
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS562S0200000_37((List) arrayList, (List<C1882910yzO>) params, (C756970Tfw) 128));
    }
}
