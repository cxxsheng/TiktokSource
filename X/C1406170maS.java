package X;

import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406170maS {
    public final List<AwemeCacheBean> LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1406170maS) {
            return CheckNpe.checkEqual(((C1406170maS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeDbUpdateStruct:%s,%s", LIZ());
    }

    public C1406170maS(List<AwemeCacheBean> modifyList, List<String> deleteAids) {
        Intrinsics.checkNotNullParameter(modifyList, "modifyList");
        Intrinsics.checkNotNullParameter(deleteAids, "deleteAids");
        this.LIZ = modifyList;
        this.LIZIZ = deleteAids;
    }
}
