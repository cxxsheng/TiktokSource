package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GOV extends C0GOX {
    public final String LIZ;
    public final List<Map<String, Object>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GOV)) {
            return false;
        }
        C0GOV c0gov = (C0GOV) obj;
        return Intrinsics.areEqual(this.LIZ, c0gov.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gov.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<Map<String, Object>> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetectCustomResultModel(path=");
        sb.append(this.LIZ);
        sb.append(", output=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GOV(String path, List<? extends Map<String, ? extends Object>> list) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = list;
    }
}
