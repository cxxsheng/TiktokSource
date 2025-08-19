package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aE0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930970aE0 {
    public final List<? extends AlbumItem> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C930970aE0) {
            return CheckNpe.checkEqual(((C930970aE0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VSProgramData:%s,%s,%s", LIZ());
    }

    public C930970aE0(List<? extends AlbumItem> albumItem, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(albumItem, "albumItem");
        this.LIZ = albumItem;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
