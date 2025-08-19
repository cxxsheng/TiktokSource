package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAY {

    @SerializedName("rtc_ext_info")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C0PAY() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayApi$Pod:%s", this.LIZ);
    }

    public C0PAY(String rtcExtInfo) {
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        this.LIZ = rtcExtInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PAY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0PAY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
