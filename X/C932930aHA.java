package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932930aHA implements InterfaceC932940aHB {
    public final List<C0FYT> LIZ;
    public final boolean LIZIZ;

    public C932930aHA() {
        this((List) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932930aHA)) {
            return false;
        }
        C932930aHA c932930aHA = (C932930aHA) obj;
        return Intrinsics.areEqual(this.LIZ, c932930aHA.LIZ) && this.LIZIZ == c932930aHA.LIZIZ;
    }

    public final int hashCode() {
        List<C0FYT> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalOperationData(operationData=");
        sb.append(this.LIZ);
        sb.append(", consumed=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C932930aHA(List list, int i) {
        this((List<C0FYT>) ((i & 1) != 0 ? null : list), false);
    }

    public C932930aHA(List<C0FYT> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
