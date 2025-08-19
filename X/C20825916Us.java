package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20825916Us {
    public final C16UW LIZ;
    public final LynxLoadDispatcher.LoadType LIZIZ;
    public final String LIZJ;
    public final C20826316Uw LIZLLL;
    public final C16UH LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20825916Us)) {
            return false;
        }
        C20825916Us c20825916Us = (C20825916Us) obj;
        return Intrinsics.areEqual(this.LIZ, c20825916Us.LIZ) && this.LIZIZ == c20825916Us.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20825916Us.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20825916Us.LIZLLL) && Intrinsics.areEqual(this.LJ, c20825916Us.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C20826316Uw c20826316Uw = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c20826316Uw == null ? 0 : c20826316Uw.hashCode())) * 31;
        C16UH c16uh = this.LJ;
        return iHashCode2 + (c16uh != null ? c16uh.hashCode() : 0);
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

    public C20825916Us(C16UW loadRequestParams, LynxLoadDispatcher.LoadType loadType, String loadUniqueTag, C20826316Uw c20826316Uw, C16UH c16uh) {
        Intrinsics.checkNotNullParameter(loadRequestParams, "loadRequestParams");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(loadUniqueTag, "loadUniqueTag");
        this.LIZ = loadRequestParams;
        this.LIZIZ = loadType;
        this.LIZJ = loadUniqueTag;
        this.LIZLLL = c20826316Uw;
        this.LJ = c16uh;
    }
}
