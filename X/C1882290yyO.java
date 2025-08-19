package X;

import android.os.Bundle;
import android.util.LruCache;
import com.bytedance.ies.powerpreload.task.TaskTraceMetric;

/* renamed from: X.0yyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882290yyO {
    public static final TaskTraceMetric LIZ(Bundle bundle) {
        LruCache<String, TaskTraceMetric> lruCache = C1882310yyQ.LIZ;
        String string = bundle.getString("PRELOAD_TRACE_INFO_LIFECYCLE_KEY");
        if (string != null) {
            return C1882310yyQ.LIZ.get(string);
        }
        return null;
    }
}
