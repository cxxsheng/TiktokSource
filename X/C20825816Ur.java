package X;

import com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20825816Ur {
    public final C16UV LIZ;
    public final LynxLoadDispatcher.LoadType LIZIZ;
    public final String LIZJ;
    public final C20826216Uv LIZLLL;
    public final C16UG LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20825816Ur)) {
            return false;
        }
        C20825816Ur c20825816Ur = (C20825816Ur) obj;
        return Intrinsics.areEqual(this.LIZ, c20825816Ur.LIZ) && this.LIZIZ == c20825816Ur.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20825816Ur.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20825816Ur.LIZLLL) && Intrinsics.areEqual(this.LJ, c20825816Ur.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C20826216Uv c20826216Uv = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c20826216Uv == null ? 0 : c20826216Uv.hashCode())) * 31;
        C16UG c16ug = this.LJ;
        return iHashCode2 + (c16ug != null ? c16ug.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxLoadTask(loadRequestParams=");
        sb.append(this.LIZ);
        sb.append(", loadType=");
        sb.append(this.LIZIZ);
        sb.append(", loadUniqueTag=");
        sb.append(this.LIZJ);
        sb.append(", loaderConfig=");
        sb.append(this.LIZLLL);
        sb.append(", dispatchResultCallback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20825816Ur(C16UV loadRequestParams, LynxLoadDispatcher.LoadType loadType, String loadUniqueTag, C20826216Uv c20826216Uv, C16UG c16ug) {
        Intrinsics.checkNotNullParameter(loadRequestParams, "loadRequestParams");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(loadUniqueTag, "loadUniqueTag");
        this.LIZ = loadRequestParams;
        this.LIZIZ = loadType;
        this.LIZJ = loadUniqueTag;
        this.LIZLLL = c20826216Uv;
        this.LJ = c16ug;
    }
}
