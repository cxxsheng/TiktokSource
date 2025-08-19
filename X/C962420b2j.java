package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962420b2j {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("lotteryId")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962420b2j) {
            return CheckNpe.checkEqual(((C962420b2j) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryActionMethod$Params:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C962420b2j(String type, String lotteryId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(lotteryId, "lotteryId");
        this.LIZ = type;
        this.LIZIZ = lotteryId;
    }
}
