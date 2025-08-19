package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321120Cbb {
    public static final /* synthetic */ int LIZIZ = 0;
    public final HashMap<String, String> LIZ = new HashMap<>();

    public final void LIZ(BaseMetricsEvent event, List<String> list) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (list != null) {
            HashMap map = new HashMap();
            Set<String> setKeySet = this.LIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (Object obj : setKeySet) {
                if (!list.contains(obj) && (str = this.LIZ.get(obj)) != null) {
                    map.put(obj, str);
                }
            }
            event.appendExtraParams(map);
            return;
        }
        event.appendExtraParams(this.LIZ);
    }
}
