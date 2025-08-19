package X;

import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1482305kQ {
    public final boolean LIZ;
    public final List<NoticeFoldStruct> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1482305kQ) {
            return CheckNpe.checkEqual(((C1482305kQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FoldStatusChangeEvent:%s,%s", LIZ());
    }

    public C1482305kQ(List foldList) {
        Intrinsics.checkNotNullParameter(foldList, "foldList");
        this.LIZ = true;
        this.LIZIZ = foldList;
    }
}
