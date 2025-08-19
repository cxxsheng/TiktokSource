package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039Q, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039Q implements C039O {
    public final List<String> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveNinePatchResource[");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 3, null, null, 55, null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C039Q(List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.LIZ = urls;
    }
}
