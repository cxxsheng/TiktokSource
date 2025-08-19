package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660250PoK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C660250PoK) {
            return CheckNpe.checkEqual(((C660250PoK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPublishUtil$PublishContentData:%s,%s,%s,%s", LIZ());
    }

    public C660250PoK(String authorName, String songId, String songName, String uid) {
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        Intrinsics.checkNotNullParameter(songId, "songId");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = authorName;
        this.LIZIZ = songId;
        this.LIZJ = songName;
        this.LIZLLL = uid;
    }
}
