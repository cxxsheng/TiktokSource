package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQS {
    public final String LIZ;
    public final String LIZIZ;

    public C0GQS() {
        this((String) null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GQS) {
            return CheckNpe.checkEqual(((C0GQS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCUgcFusionToolsAlbumImageProcessor$AlbumImageUploadInfo:%s,%s", LIZ());
    }

    public /* synthetic */ C0GQS(String str, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? null : "");
    }

    public C0GQS(String resizeLocalPath1080P, String serverUri1080P) {
        Intrinsics.checkNotNullParameter(resizeLocalPath1080P, "resizeLocalPath1080P");
        Intrinsics.checkNotNullParameter(serverUri1080P, "serverUri1080P");
        this.LIZ = resizeLocalPath1080P;
        this.LIZIZ = serverUri1080P;
    }
}
