package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubcategorySubscribeInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9L, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9L {
    public final Subcategory LIZ;
    public final List<SubcategorySubscribeInfo> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F9L) {
            return CheckNpe.checkEqual(((C0F9L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonSubscribeManageDetailViewModel$SubcategoryChangeParams:%s,%s", LIZ());
    }

    public C0F9L(Subcategory subcategory, List<SubcategorySubscribeInfo> subscribeInfoList) {
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        Intrinsics.checkNotNullParameter(subscribeInfoList, "subscribeInfoList");
        this.LIZ = subcategory;
        this.LIZIZ = subscribeInfoList;
    }
}
