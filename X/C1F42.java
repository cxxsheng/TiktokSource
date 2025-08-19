package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F42, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F42<Output> {
    public final List<InterfaceC2304871F3q<Output>> LIZ;
    public final List<C1F42<Output>> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, ", ", null, null, 0, null, null, 62, null));
        sb.append('(');
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, ";", null, null, 0, null, null, 62, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1F42(List<? extends InterfaceC2304871F3q<? super Output>> operations, List<? extends C1F42<? super Output>> followedBy) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        Intrinsics.checkNotNullParameter(followedBy, "followedBy");
        this.LIZ = operations;
        this.LIZIZ = followedBy;
    }
}
