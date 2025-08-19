package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1499305nA {
    public final boolean LIZ;
    public final List<Aweme> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1499305nA) {
            return CheckNpe.checkEqual(((C1499305nA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AddRecDataEvent:%s,%s", LIZ());
    }

    public C1499305nA() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1499305nA(boolean z, List<? extends Aweme> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = z;
        this.LIZIZ = dataList;
    }
}
