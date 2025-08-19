package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFS {
    public final Boolean LIZ;
    public final String LIZIZ;

    public C0DFS() {
        this((Boolean) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DFS)) {
            return false;
        }
        C0DFS c0dfs = (C0DFS) obj;
        return Intrinsics.areEqual(this.LIZ, c0dfs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dfs.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GestureModel(isShowGesture=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0DFS(Boolean bool, int i) {
        this((i & 1) != 0 ? null : bool, (String) null);
    }

    public C0DFS(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
