package X;

import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0E5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363040E5b {
    public static final DownLinkData LIZ(YataProtocol yataProtocol) {
        return new DownLinkData(yataProtocol.LJIIJ(), yataProtocol.LJFF(), yataProtocol.getData(), yataProtocol.LJIIJJI(), yataProtocol.getGlobal(), yataProtocol.LJIIIZ(), yataProtocol.LJIILL(), yataProtocol.LJ(), null);
    }

    public static final YataProtocol LIZIZ(DownLinkData downLinkData) {
        Map mutableMap;
        List mutableList;
        Map mutableMap2;
        Map mutableMap3;
        Facade facadeLJII = downLinkData.LJII();
        Map<String, NodeData> data = downLinkData.getData();
        if (data != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(data);
        } else {
            mutableMap = null;
        }
        List<C363290E6a> listLIZJ = downLinkData.LIZJ();
        if (listLIZJ != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
        } else {
            mutableList = null;
        }
        Map<String, Object> mapLJIIIIZZ = downLinkData.LJIIIIZZ();
        if (mapLJIIIIZZ != null) {
            mutableMap2 = MapsKt__MapsKt.toMutableMap(mapLJIIIIZZ);
            for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("request", null), TuplesKt.to("input", null), TuplesKt.to("common", null)})) {
                if (!mutableMap2.containsKey(pair.getFirst())) {
                    mutableMap2.put(pair.getFirst(), pair.getSecond());
                }
            }
        } else {
            mutableMap2 = null;
        }
        Map<String, Object> global = downLinkData.getGlobal();
        Boolean boolLJIIJ = downLinkData.LJIIJ();
        Boolean boolLIZIZ = downLinkData.LIZIZ();
        Map<String, Object> mapLJI = downLinkData.LJI();
        if (mapLJI != null) {
            mutableMap3 = MapsKt__MapsKt.toMutableMap(mapLJI);
            for (Pair pair2 : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("protocol_version", null), TuplesKt.to("protocol_id", null), TuplesKt.to("timeout", 0), TuplesKt.to("biz_info", null)})) {
                if (!mutableMap3.containsKey(pair2.getFirst())) {
                    mutableMap3.put(pair2.getFirst(), pair2.getSecond());
                }
            }
        } else {
            mutableMap3 = null;
        }
        return new YataProtocol(facadeLJII, mutableList, mutableMap, mutableMap2, global, mutableMap3, boolLJIIJ, boolLIZIZ);
    }
}
