package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670580tSv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1670580tSv) {
            return CheckNpe.checkEqual(((C1670580tSv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterceptLogData:%s,%s,%s", LIZ());
    }

    public C1670580tSv(String authorId, String videoId, String enterType) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        this.LIZ = authorId;
        this.LIZIZ = videoId;
        this.LIZJ = enterType;
    }
}
