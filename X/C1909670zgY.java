package X;

import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909670zgY {
    public final boolean LIZ;
    public final DitoPageInfo LIZIZ;
    public final int LIZJ;
    public final List<DitoUpdateData> LIZLLL;
    public final C1908480zed LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1909670zgY() {
        this(null, 0, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1909670zgY)) {
            return false;
        }
        C1909670zgY c1909670zgY = (C1909670zgY) obj;
        return this.LIZ == c1909670zgY.LIZ && Intrinsics.areEqual(this.LIZIZ, c1909670zgY.LIZIZ) && this.LIZJ == c1909670zgY.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1909670zgY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1909670zgY.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        DitoPageInfo ditoPageInfo = this.LIZIZ;
        return ((((((i + (ditoPageInfo == null ? 0 : ditoPageInfo.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoRequestBean(isRefresh=");
        sb.append(this.LIZ);
        sb.append(", pageInfo=");
        sb.append(this.LIZIZ);
        sb.append(", pageColumns=");
        sb.append(this.LIZJ);
        sb.append(", updateDataList=");
        sb.append(this.LIZLLL);
        sb.append(", requestParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1909670zgY(DitoPageInfo ditoPageInfo, int i, List list, int i2) {
        boolean z;
        C1908480zed c1908480zed;
        List arrayList = list;
        int i3 = i;
        DitoPageInfo ditoPageInfo2 = ditoPageInfo;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        ditoPageInfo2 = (i2 & 2) != 0 ? null : ditoPageInfo2;
        i3 = (i2 & 4) != 0 ? 1 : i3;
        arrayList = (i2 & 8) != 0 ? new ArrayList() : arrayList;
        if ((i2 & 16) != 0) {
            c1908480zed = new C1908480zed(null);
        } else {
            c1908480zed = null;
        }
        this(z, ditoPageInfo2, i3, arrayList, c1908480zed);
    }

    public C1909670zgY(boolean z, DitoPageInfo ditoPageInfo, int i, List<DitoUpdateData> updateDataList, C1908480zed requestParams) {
        Intrinsics.checkNotNullParameter(updateDataList, "updateDataList");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = z;
        this.LIZIZ = ditoPageInfo;
        this.LIZJ = i;
        this.LIZLLL = updateDataList;
        this.LJ = requestParams;
    }
}
