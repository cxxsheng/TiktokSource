package X;

import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SC {
    public static CommentPerformanceMonitor LIZ(String key) {
        CommentPerformanceMonitor commentPerformanceMonitor;
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
        if (lazy.getValue().containsKey(key) && (commentPerformanceMonitor = lazy.getValue().get(key)) != null) {
            return commentPerformanceMonitor;
        }
        CommentPerformanceMonitor commentPerformanceMonitor2 = new CommentPerformanceMonitor();
        lazy.getValue().put(key, commentPerformanceMonitor2);
        return commentPerformanceMonitor2;
    }
}
