package X;

import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1Bew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214431Bew {
    public final String LIZ;

    public C2214431Bew(String str) {
        this.LIZ = str;
    }

    public static Map LIZ(DynamicRegion dynamicRegion, Pair... pairArr) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", dynamicRegion.getTemplateUrl()), TuplesKt.to("region_name", dynamicRegion.getRegionName()), TuplesKt.to("region_type", String.valueOf(dynamicRegion.getRegionType())), TuplesKt.to("dynamic_type", String.valueOf(dynamicRegion.getDynamicType())));
        for (Pair pair : pairArr) {
            mapMutableMapOf.put(pair.getFirst(), pair.getSecond());
        }
        return MapsKt__MapsKt.toMap(mapMutableMapOf);
    }
}
