package X;

import com.bytedance.android.ec.yata.chain.event.EventContext;
import java.util.Map;
import kotlin.TypeCastException;

/* renamed from: X.1GLT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GLT {
    public static final C363390E6k LIZ(EventContext eventContext) {
        Object obj;
        Map<Object, Object> map = eventContext.LJIIIZ.LIZLLL.LIZ.LIZLLL;
        if (map != null && (obj = map.get("event_input_params")) != null) {
            return (C363390E6k) obj;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.event.common.EventInputParams");
    }
}
