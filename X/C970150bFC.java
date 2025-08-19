package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970150bFC<T> {
    public final T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C970150bFC) && Intrinsics.areEqual(this.LIZ, ((C970150bFC) obj).LIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Optional(value=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C970150bFC(FavoritesFolderInfo favoritesFolderInfo) {
        this.LIZ = favoritesFolderInfo;
    }
}
