package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7C, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7C {

    @SerializedName("first_query_cnt")
    public final int LIZ;
    public QueryMediaType LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M7C) {
            return CheckNpe.checkEqual(((C0M7C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImAlbumQueryConfig:%s,%s,%s,%s", LIZ());
    }

    public C0M7C() {
        this(LivePhotoEditExperiments.DEFAULT, QueryMediaType.All, false, true);
    }

    public C0M7C(int i, QueryMediaType queryType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        this.LIZ = i;
        this.LIZIZ = queryType;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
