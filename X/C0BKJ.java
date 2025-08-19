package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKJ {

    @SerializedName("keyword")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BKJ) {
            return CheckNpe.checkEqual(((C0BKJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenSearchHistory:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0BKJ() {
        this("", 0);
    }

    public C0BKJ(String keyword, int i) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = i;
    }
}
