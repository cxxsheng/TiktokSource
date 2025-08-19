package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188880gvz {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final CompletionBlock<InterfaceC1188900gw1> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1188880gvz)) {
            return false;
        }
        C1188880gvz c1188880gvz = (C1188880gvz) obj;
        return Intrinsics.areEqual(this.LIZ, c1188880gvz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1188880gvz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1188880gvz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1188880gvz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1188880gvz.LJ) && Intrinsics.areEqual(this.LJFF, c1188880gvz.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Map<String, String> map = this.LJ;
        return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsbParams(tabType=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", operation=");
        sb.append(this.LIZJ);
        sb.append(", structIdentifier=");
        sb.append(this.LIZLLL);
        sb.append(", paramMap=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1188880gvz(String tabType, String path, String operation, String structIdentifier, Map<String, String> map, CompletionBlock<InterfaceC1188900gw1> callback) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(structIdentifier, "structIdentifier");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = tabType;
        this.LIZIZ = path;
        this.LIZJ = operation;
        this.LIZLLL = structIdentifier;
        this.LJ = map;
        this.LJFF = callback;
    }
}
