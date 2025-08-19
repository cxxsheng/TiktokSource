package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0omV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490520omV {
    public final String LIZ;

    @SerializedName("router_req_simple_info")
    public Boolean LIZIZ;

    @SerializedName("router_req_timeout_mills")
    public Long LIZJ;

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public C1490520omV() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LifeServiceBizCode:%s", this.LIZ);
    }

    public final void LIZJ(Boolean bool) {
        this.LIZIZ = bool;
    }

    public C1490520omV(String bizCode) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        this.LIZ = bizCode;
        this.LIZIZ = Boolean.FALSE;
        this.LIZJ = 500L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1490520omV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1490520omV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
