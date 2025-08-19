package X;

import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15R8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15R8 {
    public final List<ICommentComponent> LIZ;
    public final List<ICommentComponent> LIZIZ;
    public final boolean LIZJ;
    public final FetchFrom LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C15R8() {
        List list = null;
        this(list, list, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15R8) {
            return CheckNpe.checkEqual(((C15R8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentModel:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C15R8(List list, List list2, int i) {
        FetchFrom fetchFrom;
        list = (i & 1) != 0 ? new ArrayList() : list;
        list2 = (i & 2) != 0 ? new ArrayList() : list2;
        if ((i & 8) != 0) {
            fetchFrom = FetchFrom.OTHER;
        } else {
            fetchFrom = null;
        }
        this(list, list2, false, fetchFrom);
    }

    public C15R8(List<ICommentComponent> listComponents, List<ICommentComponent> multiPicComponents, boolean z, FetchFrom fetchFrom) {
        Intrinsics.checkNotNullParameter(listComponents, "listComponents");
        Intrinsics.checkNotNullParameter(multiPicComponents, "multiPicComponents");
        Intrinsics.checkNotNullParameter(fetchFrom, "fetchFrom");
        this.LIZ = listComponents;
        this.LIZIZ = multiPicComponents;
        this.LIZJ = z;
        this.LIZLLL = fetchFrom;
    }
}
