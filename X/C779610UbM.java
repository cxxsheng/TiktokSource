package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779610UbM {
    public final boolean LIZ;
    public final AlbumItem LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779610UbM) {
            return CheckNpe.checkEqual(((C779610UbM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VSHeadCardInfo:%s,%s", LIZ());
    }

    public C779610UbM(AlbumItem headCardAlbum) {
        Intrinsics.checkNotNullParameter(headCardAlbum, "headCardAlbum");
        this.LIZ = true;
        this.LIZIZ = headCardAlbum;
    }
}
