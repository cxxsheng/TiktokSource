package X;

import com.bytedance.android.livesdk.gift.grouplive.component.model.ContainerPosition;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21209117sU {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final ContainerPosition LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final long LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21209117sU) {
            return CheckNpe.checkEqual(((C21209117sU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupContainerItem:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21209117sU(int i, long j, String containerPayload, ContainerPosition position, String url, String foldUrl, String horizontalUrl, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(containerPayload, "containerPayload");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(foldUrl, "foldUrl");
        Intrinsics.checkNotNullParameter(horizontalUrl, "horizontalUrl");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = containerPayload;
        this.LIZLLL = position;
        this.LJ = url;
        this.LJFF = foldUrl;
        this.LJI = horizontalUrl;
        this.LJII = z;
        this.LJIIIIZZ = j2;
    }
}
