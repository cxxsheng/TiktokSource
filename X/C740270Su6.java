package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Su6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740270Su6 {
    public final CKGenericTemplateModel LIZ;
    public final List<Asset> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C740270Su6) {
            return CheckNpe.checkEqual(((C740270Su6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C740270Su6(CKGenericTemplateModel templateModel, List<? extends Asset> assetList) {
        Intrinsics.checkNotNullParameter(templateModel, "templateModel");
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        this.LIZ = templateModel;
        this.LIZIZ = assetList;
    }
}
