package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771350U7m {
    public final CKGenericTemplateModel LIZ;
    public final CKGenericTemplateModel LIZIZ = null;
    public CKGenericTemplateModel LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771350U7m)) {
            return false;
        }
        C771350U7m c771350U7m = (C771350U7m) obj;
        return Intrinsics.areEqual(this.LIZ, c771350U7m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c771350U7m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c771350U7m.LIZJ);
    }

    public final int hashCode() {
        CKGenericTemplateModel cKGenericTemplateModel = this.LIZ;
        int iHashCode = (cKGenericTemplateModel == null ? 0 : cKGenericTemplateModel.hashCode()) * 31;
        CKGenericTemplateModel cKGenericTemplateModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (cKGenericTemplateModel2 == null ? 0 : cKGenericTemplateModel2.hashCode())) * 31;
        CKGenericTemplateModel cKGenericTemplateModel3 = this.LIZJ;
        return iHashCode2 + (cKGenericTemplateModel3 != null ? cKGenericTemplateModel3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotTemplateModel(needApplyModel=");
        sb.append(this.LIZ);
        sb.append(", currentUseGenericTemplate=");
        sb.append(this.LIZIZ);
        sb.append(", selectedGenericTemplate=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771350U7m(CKGenericTemplateModel cKGenericTemplateModel) {
        this.LIZ = cKGenericTemplateModel;
    }
}
