package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410180Fvx {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName("author_user_id")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C410180Fvx) {
            return CheckNpe.checkEqual(((C410180Fvx) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelatedFeedVideoStruct:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C410180Fvx(String awemeId, String authorId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.LIZ = awemeId;
        this.LIZIZ = authorId;
    }
}
