package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752300vaj {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1752300vaj) {
            return CheckNpe.checkEqual(((C1752300vaj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMVideoPlayData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1752300vaj(int i, int i2, int i3, String videoUrl, String imageUrl, String vid) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.LIZ = videoUrl;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = imageUrl;
        this.LJ = vid;
        this.LJFF = i3;
    }
}
