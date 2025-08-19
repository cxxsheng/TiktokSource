package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15A7, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15A7 {

    @SerializedName("service_account")
    public final C15A3 LIZ;

    @SerializedName("sub_category")
    public C15A3 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15A7) {
            return CheckNpe.checkEqual(((C15A7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OfficialNoticeDisableStruct:%s,%s", LIZ());
    }

    public final C15A3 LIZIZ() {
        return this.LIZ;
    }

    public final C15A3 LIZJ() {
        return this.LIZIZ;
    }

    public C15A7(C15A3 serviceAccount, C15A3 subCategory) {
        Intrinsics.checkNotNullParameter(serviceAccount, "serviceAccount");
        Intrinsics.checkNotNullParameter(subCategory, "subCategory");
        this.LIZ = serviceAccount;
        this.LIZIZ = subCategory;
    }
}
