package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5660022l {
    public static void LIZ(final String str, final HashMap map, final boolean z, final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String key;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
                String str2 = str;
                HashMap<String, Object> map2 = map;
                if (str2 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str2);
                }
                if (map2 != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        Object value = null;
                        if (entry != null) {
                            key = entry.getKey();
                            value = entry.getValue();
                        } else {
                            key = null;
                        }
                        eventMapBuilderNewBuilder.appendParam(key, value);
                    }
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_common_request_monitor", mapBuilder);
            }
        });
    }
}
