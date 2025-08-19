package X;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129110fNa {
    public static final Map<String, PointF> LIZ = new LinkedHashMap();
    public static final List<C1129130fNc> LIZIZ = new ArrayList();

    public static PointF LIZ(C1129130fNc layerInfo) {
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        PointF pointFLIZ = layerInfo.LIZ();
        if (Intrinsics.areEqual(layerInfo.LIZIZ.LJ(), Boolean.TRUE)) {
            Map<String, PointF> map = LIZ;
            layerInfo.LIZIZ.getType();
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get("pendant") != null) {
                layerInfo.LIZIZ.getType();
                Object obj = linkedHashMap.get("pendant");
                Intrinsics.checkNotNull(obj);
                PointF pointF = (PointF) obj;
                layerInfo.LIZIZ(pointF);
                return pointF;
            }
            layerInfo.LIZIZ.getType();
            map.put("pendant", layerInfo.LIZ());
            return pointFLIZ;
        }
        return pointFLIZ;
    }

    public static void LIZIZ(String type, String name, PointF newPosition) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newPosition, "newPosition");
        List<C1129130fNc> list = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1129130fNc c1129130fNc = (C1129130fNc) next;
            if (!Intrinsics.areEqual(c1129130fNc.LIZIZ.getName(), name) && Intrinsics.areEqual(c1129130fNc.LIZIZ.LJ(), Boolean.TRUE)) {
                c1129130fNc.LIZIZ.getType();
                if (Intrinsics.areEqual("pendant", type) && !Intrinsics.areEqual(c1129130fNc.LIZ(), newPosition)) {
                    arrayList.add(next);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1129130fNc c1129130fNc2 = (C1129130fNc) it2.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyLocationChange：");
            sb.append(c1129130fNc2.LIZIZ.getName());
            sb.append(' ');
            sb.append(c1129130fNc2.LIZ());
            sb.append(" newPosition ");
            sb.append(newPosition);
            C1102220egD.LIZJ("positionChange", StringBuilderCache.release(sb));
            c1129130fNc2.LIZIZ(newPosition);
        }
        LIZ.put(type, newPosition);
    }
}
