package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0322, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0322 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0322) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0322) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPPreloadLynxActionParam(preloadComponents=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0322() {
        this(null);
    }

    public AnonymousClass0322(List<String> list) {
        this.LIZ = list;
    }
}
