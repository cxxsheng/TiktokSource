package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18oL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21438218oL {

    @SerializedName("imageHostName")
    public final String LIZ;

    @SerializedName("authorization2")
    public final C21438118oK LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21438218oL) {
            return CheckNpe.checkEqual(((C21438218oL) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImgConfig:%s,%s", LIZJ());
    }

    public final C21438118oK LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C21438218oL(String hostName, C21438118oK authorization2) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(authorization2, "authorization2");
        this.LIZ = hostName;
        this.LIZIZ = authorization2;
    }
}
