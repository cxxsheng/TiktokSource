package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yo8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875930yo8 {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final List<CKGenericTemplateModel> LIZLLL;
    public final List<Asset> LJ;
    public CKGenericTemplateModel LJFF;

    public C1875930yo8() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1875930yo8)) {
            return false;
        }
        C1875930yo8 c1875930yo8 = (C1875930yo8) obj;
        return this.LIZ == c1875930yo8.LIZ && Intrinsics.areEqual(this.LIZIZ, c1875930yo8.LIZIZ) && this.LIZJ == c1875930yo8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1875930yo8.LIZLLL) && Intrinsics.areEqual(this.LJ, c1875930yo8.LJ) && Intrinsics.areEqual(this.LJFF, c1875930yo8.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        CKGenericTemplateModel cKGenericTemplateModel = this.LJFF;
        return iHashCode + (cKGenericTemplateModel == null ? 0 : cKGenericTemplateModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartVideoRecommendList(status=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(", assets=");
        sb.append(this.LJ);
        sb.append(", dynamicTemplate=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1875930yo8(int i, String errorMsg, int i2, List data, List assets) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.LIZ = i;
        this.LIZIZ = errorMsg;
        this.LIZJ = i2;
        this.LIZLLL = data;
        this.LJ = assets;
        this.LJFF = null;
    }
}
