package X;

import com.bytedance.android.live.ktv.common.model.api.GetTabListResponse;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATK {

    @SerializedName("first_level_tab_value")
    public final int LIZ;

    @SerializedName("tab_mode")
    public final int LIZIZ;

    @SerializedName("response")
    public final GetTabListResponse LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ATK) {
            return CheckNpe.checkEqual(((C0ATK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabListData:%s,%s,%s", LIZ());
    }

    public final GetTabListResponse LIZIZ() {
        return this.LIZJ;
    }

    public C0ATK(int i, int i2, GetTabListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = response;
    }
}
