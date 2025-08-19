package X;

import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394840FTj {
    public final C394860FTl LIZ;
    public final Subcategory LIZIZ;
    public final List<C390150FBi> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C394840FTj) {
            return CheckNpe.checkEqual(((C394840FTj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonSubscribeSubcategoryAdapter$SubcategoryChangeParams:%s,%s,%s", LIZ());
    }

    public C394840FTj(C394860FTl holder, Subcategory subcategory, List<C390150FBi> subscribeInfoList) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        Intrinsics.checkNotNullParameter(subscribeInfoList, "subscribeInfoList");
        this.LIZ = holder;
        this.LIZIZ = subcategory;
        this.LIZJ = subscribeInfoList;
    }
}
