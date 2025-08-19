package X;

import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188890gw0 {
    public final String LIZ;
    public final String LIZIZ;
    public final HashMap<String, Object> LIZJ;
    public final int LIZLLL;
    public final CompletionBlock<Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1188890gw0)) {
            return false;
        }
        C1188890gw0 c1188890gw0 = (C1188890gw0) obj;
        return Intrinsics.areEqual(this.LIZ, c1188890gw0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1188890gw0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1188890gw0.LIZJ) && this.LIZLLL == c1188890gw0.LIZLLL && Intrinsics.areEqual(this.LJ, c1188890gw0.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        HashMap<String, Object> map = this.LIZJ;
        return ((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpandLoadmoreParams(tabType=");
        sb.append(this.LIZ);
        sb.append(", structIdentifier=");
        sb.append(this.LIZIZ);
        sb.append(", nextPageMap=");
        sb.append(this.LIZJ);
        sb.append(", hasMore=");
        sb.append(this.LIZLLL);
        sb.append(", callback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1188890gw0(String tabType, String structIdentifier, HashMap<String, Object> map, int i, CompletionBlock<Object> callback) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(structIdentifier, "structIdentifier");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = tabType;
        this.LIZIZ = structIdentifier;
        this.LIZJ = map;
        this.LIZLLL = i;
        this.LJ = callback;
    }
}
