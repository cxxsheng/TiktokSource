package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXU {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXU)) {
            return false;
        }
        C0CXU c0cxu = (C0CXU) obj;
        return this.LIZ == c0cxu.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cxu.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPJumpToImageDetailParams(index=");
        sb.append(this.LIZ);
        sb.append(", imageList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CXU(int i, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
