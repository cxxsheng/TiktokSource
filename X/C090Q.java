package X;

import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.090Q, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C090Q {
    public final String LIZ;
    public final MixStruct LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C090Q) {
            return CheckNpe.checkEqual(((C090Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MixAddedData:%s,%s", LIZ());
    }

    public C090Q(MixStruct mixInfo, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        this.LIZ = aid;
        this.LIZIZ = mixInfo;
    }
}
