package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.082t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20956082t {
    public final String LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20956082t)) {
            return false;
        }
        C20956082t c20956082t = (C20956082t) obj;
        return Intrinsics.areEqual(this.LIZ, c20956082t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20956082t.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrImageUrlModel(uri=");
        sb.append(this.LIZ);
        sb.append(", urls=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20956082t() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public final String LIZ() {
        if (!this.LIZIZ.isEmpty()) {
            return this.LIZIZ.get(0);
        }
        return "";
    }

    public C20956082t(String str, List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.LIZ = str;
        this.LIZIZ = urls;
    }
}
