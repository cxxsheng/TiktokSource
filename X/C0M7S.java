package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7S, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7S {

    @SerializedName("first_query_cnt")
    public final int LIZ;

    @SerializedName("second_query_cnt")
    public final int LIZIZ;
    public final QueryMediaType LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M7S) {
            return CheckNpe.checkEqual(((C0M7S) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FastAlbumQueryConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C0M7S() {
        this(50, 1000, QueryMediaType.All);
    }

    public C0M7S(int i, int i2, QueryMediaType queryType) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = queryType;
    }
}
