package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780502uW {
    public final String LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780502uW)) {
            return false;
        }
        C780502uW c780502uW = (C780502uW) obj;
        return Intrinsics.areEqual(this.LIZ, c780502uW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780502uW.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectModel(scene=");
        sb.append(this.LIZ);
        sb.append(", nodePath=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780502uW(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
