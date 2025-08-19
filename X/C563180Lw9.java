package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563180Lw9 {
    public final List<C563160Lw7> LIZ;

    public C563180Lw9() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LabelConfigListDsl:%s", this.LIZ);
    }

    public /* synthetic */ C563180Lw9(int i) {
        this((List<C563160Lw7>) CollectionsKt__CollectionsKt.emptyList());
    }

    public C563180Lw9(List<C563160Lw7> labelDslList) {
        Intrinsics.checkNotNullParameter(labelDslList, "labelDslList");
        this.LIZ = labelDslList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C563180Lw9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C563180Lw9) obj).LIZ}, new Object[]{this.LIZ});
    }
}
