package X;

import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214421Bev {
    public static Map LIZ(DynamicRegion dynamicRegion) {
        Intrinsics.checkNotNullParameter(dynamicRegion, "<this>");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", dynamicRegion.getTemplateUrl()), TuplesKt.to("region_name", dynamicRegion.getRegionName()), TuplesKt.to("region_type", String.valueOf(dynamicRegion.getRegionType())), TuplesKt.to("dynamic_type", String.valueOf(dynamicRegion.getDynamicType())));
    }
}
