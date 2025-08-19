package X;

import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfigData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03PZ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PZ {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf(FreeSpaceBox.TYPE);
    public static final Map<String, String> LIZIZ;
    public static final List<C879503Pa> LIZJ;

    static {
        Map<String, String> logUAMap = ((StatisticConfigData) StatisticConfig.LIZIZ.getValue()).getLogUAMap();
        LIZIZ = logUAMap;
        LIZJ = new ArrayList();
        for (Map.Entry<String, String> entry : logUAMap.entrySet()) {
            List<C879503Pa> list = LIZJ;
            final String key = entry.getKey();
            ((ArrayList) list).add(new AbstractC880303Pi(key) { // from class: X.03Pa
                public final String c;

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.c;
                }

                {
                    Intrinsics.checkNotNullParameter(key, "eventName");
                    this.c = key;
                }

                @Override // X.AbstractC8318036r
                public final void LJIIJ(long j, JSONObject jSONObject) {
                    String strOptString;
                    if (jSONObject != null && (strOptString = jSONObject.optString("enter_from")) != null) {
                        String strOptString2 = jSONObject.optString("group_id");
                        if (!StringsKt__StringsKt.isBlank(strOptString)) {
                            Intrinsics.checkNotNull(strOptString2);
                            if (!StringsKt__StringsKt.isBlank(strOptString2)) {
                                C03PX c03px = C03PX.LIZ;
                                C03PX.LJFF(this.c, strOptString, strOptString2);
                                JSONObject jSONObject2 = C879603Pb.LIZ;
                                C879603Pb.LIZ(this.c, strOptString, strOptString2);
                            }
                        }
                    }
                }
            });
        }
    }
}
