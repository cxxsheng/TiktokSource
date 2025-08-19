package X;

import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.utils.GsonUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0qyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574820qyT {
    public static final List<LokiComponentData> LIZ(List<String> list, IHostResourceLoadDepend iHostResourceLoadDepend) {
        List listFilterNotNull;
        String strLIZ;
        LokiLayoutParams layout;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : listFilterNotNull) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Lazy lazy = GsonUtils.LIZ;
                LokiComponentData lokiComponentData = (LokiComponentData) GsonUtils.LIZ((String) obj, LokiComponentData.class);
                String slotName = null;
                if (lokiComponentData != null) {
                    lokiComponentData.setComponentIndex(i);
                    LokiLayoutParams layout2 = lokiComponentData.getLayout();
                    if (layout2 != null) {
                        layout2.setComponentIndex(i);
                    }
                    if (iHostResourceLoadDepend != null) {
                        strLIZ = iHostResourceLoadDepend.LIZ(lokiComponentData.getScene());
                    } else {
                        strLIZ = null;
                    }
                    lokiComponentData.setComponentAccessKey(strLIZ);
                    LokiLayoutParams layout3 = lokiComponentData.getLayout();
                    if (layout3 != null) {
                        slotName = layout3.getSlotName();
                    }
                    if ((slotName == null || slotName.length() == 0) && (layout = lokiComponentData.getLayout()) != null) {
                        layout.setSlotName("default");
                    }
                    C1519230pWo.LIZ(20, "main_process", "数据解析", null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("index", Integer.valueOf(i)), TuplesKt.to("data", lokiComponentData.toString())));
                    arrayList.add(lokiComponentData);
                }
                i = i2;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
