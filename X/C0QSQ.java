package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QSQ {
    public final List<C0QSP> LIZ;

    public C0QSQ() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateEditInfo:%s", this.LIZ);
    }

    public /* synthetic */ C0QSQ(int i) {
        this((List<? extends C0QSP>) CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0QSQ(List<? extends C0QSP> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = dataList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QSQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0QSQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
