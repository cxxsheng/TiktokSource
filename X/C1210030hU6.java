package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210030hU6 {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("num")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1210030hU6) {
            return CheckNpe.checkEqual(((C1210030hU6) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiViewEvaluationTabInfo$Tab:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1210030hU6(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
    }
}
