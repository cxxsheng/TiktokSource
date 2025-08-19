package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596150rWs implements C039O {
    public final List<String> LIZ;
    public final Integer LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveImageResource[");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 3, null, null, 55, null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1596150rWs(List<String> urls, Integer num) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.LIZ = urls;
        this.LIZIZ = num;
    }
}
