package X;

import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC588920MwZ implements InterfaceC588970Mwe, IBstReporter {
    public ECMallFeed LIZ;

    public AbstractC588920MwZ(ECMallFeed eCMallFeed) {
        this.LIZ = eCMallFeed;
    }

    @Override // com.bytedance.android.bst.api.IBstReporter
    public final void report(String eventName, Map<Object, ? extends Object> params) {
        ECMallFeed.ReportAbility reportAbility;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        ECMallFeed eCMallFeed = this.LIZ;
        if (eCMallFeed != null && (reportAbility = eCMallFeed.LJJLIIIJILLIZJL) != null) {
            C588930Mwa c588930Mwa = (C588930Mwa) this;
            ArrayList arrayList = new ArrayList();
            for (ECExposureDataVO eCExposureDataVO : c588930Mwa.LIZIZ) {
                ECExposureDataVO eCExposureDataVO2 = new ECExposureDataVO();
                eCExposureDataVO2.a = eventName;
                Map<String, Object> mapLIZIZ = eCExposureDataVO.LIZIZ();
                if (mapLIZIZ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(mapLIZIZ);
                    ArrayList arrayList2 = new ArrayList(params.size());
                    for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                        arrayList2.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                    }
                    MapsKt__MapsKt.putAll(linkedHashMap, arrayList2);
                    eCExposureDataVO2.b = linkedHashMap;
                }
                eCExposureDataVO2.d = eCExposureDataVO.getExtra();
                eCExposureDataVO2.c = eCExposureDataVO.getParamsFromClient();
                arrayList.add(eCExposureDataVO2);
            }
            reportAbility.LIZJ(c588930Mwa.LIZJ, arrayList, null);
        }
    }
}
