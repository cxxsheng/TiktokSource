package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616420Nzp extends AbstractC616440Nzr {
    public final List<String> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PathDirectDescriptor(uniqueIdChain=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, ".", null, null, 0, null, null, 62, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C616420Nzp(List<String> uniqueIdChain) {
        Intrinsics.checkNotNullParameter(uniqueIdChain, "uniqueIdChain");
        this.LIZIZ = uniqueIdChain;
    }
}
