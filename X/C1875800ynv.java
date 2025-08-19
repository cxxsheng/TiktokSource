package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875800ynv {
    public final List<CKGenericTemplateModel> LIZ;
    public final List<Asset> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1875800ynv) {
            return CheckNpe.checkEqual(((C1875800ynv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateListResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1875800ynv(List<CKGenericTemplateModel> recommendList, List<? extends Asset> assetList) {
        Intrinsics.checkNotNullParameter(recommendList, "recommendList");
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        this.LIZ = recommendList;
        this.LIZIZ = assetList;
    }
}
