package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337800D5z extends BaseMetricsEvent {
    public Map<?, ?> a;
    public Map<String, ? extends Object> b;
    public Map<String, ? extends Object> c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        LIZ(this.a);
        LIZ(this.b);
        LIZ(this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337800D5z(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LIZ(Map<?, ?> map) {
        String string;
        if (map == null) {
            return;
        }
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if ((key instanceof String) && ((CharSequence) key).length() > 0) {
                Object value = entry.getValue();
                String str = (String) key;
                if (value instanceof Double) {
                    string = String.valueOf((int) ((Number) value).doubleValue());
                } else {
                    Object value2 = entry.getValue();
                    if (value2 == null || (string = value2.toString()) == null) {
                        string = "";
                    }
                }
                appendParam(str, string);
            }
        }
    }
}
