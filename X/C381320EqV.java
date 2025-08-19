package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381320EqV<V> {
    public static final /* synthetic */ int LJ = 0;
    public final List<C378080ElH<V>> LIZ;
    public final Exception LIZIZ;
    public List<C05B9> LIZJ;
    public final String LIZLLL;

    public final String toString() {
        String message;
        if (this.LIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success, count:");
            sb.append(this.LIZ.size());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fail: ");
        Exception exc = this.LIZIZ;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb2.append(message);
        return StringBuilderCache.release(sb2);
    }

    public C381320EqV(List<C378080ElH<V>> items, Exception exc) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
        this.LIZIZ = exc;
        this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
        this.LIZLLL = "";
    }
}
