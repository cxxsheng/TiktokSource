package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C351101Hu {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("data")
    public final C01HR LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C351101Hu) {
            return CheckNpe.checkEqual(((C351101Hu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExemptionReportParam:%s,%s", LIZ());
    }

    public C351101Hu() {
        this("faceu_sticker", new C01HR("", new ArrayList()));
    }

    public C351101Hu(String type, C01HR data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = type;
        this.LIZIZ = data;
    }
}
