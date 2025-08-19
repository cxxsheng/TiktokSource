package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521140KPd {
    public final String LIZ;
    public final List<C521130KPc> LIZIZ;
    public final C731250SfY LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C521140KPd) {
            return CheckNpe.checkEqual(((C521140KPd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendFrameInfo:%s,%s,%s", LIZ());
    }

    public C521140KPd(String creationId, List<C521130KPc> fileInfoList, C731250SfY uploadData) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(fileInfoList, "fileInfoList");
        Intrinsics.checkNotNullParameter(uploadData, "uploadData");
        this.LIZ = creationId;
        this.LIZIZ = fileInfoList;
        this.LIZJ = uploadData;
    }
}
