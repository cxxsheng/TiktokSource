package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391870mDO {
    public final List<C1391680mD5> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391870mDO) {
            return CheckNpe.checkEqual(((C1391870mDO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniBeautyDataFetcher$ParseBeautyResponseData:%s,%s", LIZ());
    }

    public C1391870mDO(List<C1391680mD5> beautyCategoryList, String extraMsg) {
        Intrinsics.checkNotNullParameter(beautyCategoryList, "beautyCategoryList");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        this.LIZ = beautyCategoryList;
        this.LIZIZ = extraMsg;
    }
}
