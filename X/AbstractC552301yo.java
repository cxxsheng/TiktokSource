package X;

import com.bytedance.android.bst.api.IBstReporter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC552301yo implements IBstReporter {
    public final Map<String, Object> LIZ;

    public abstract void LIZ(String str, Map<String, ? extends Object> map);

    public AbstractC552301yo(Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = extra;
    }

    @Override // com.bytedance.android.bst.api.IBstReporter
    public final void report(String eventName, Map<Object, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Object> map = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                linkedHashMap.put(key, value);
            }
        }
        LIZ(eventName, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(map, linkedHashMap), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("use_bst_v2", Boolean.TRUE))));
    }
}
