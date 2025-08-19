package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534140KqP {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, Long.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C534140KqP) {
            return CheckNpe.checkEqual(((C534140KqP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderShowPostInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C534140KqP(List<String> videoPaths, List<String> imagePaths, String anchorId, String anchorIcon, String anchorContent, String productTitle, String content, long j, String activityExtraInfo, String shaiDanSourcePage, String shootWay, String productId, String anchorContentV2) {
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorIcon, "anchorIcon");
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
        Intrinsics.checkNotNullParameter(productTitle, "productTitle");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(activityExtraInfo, "activityExtraInfo");
        Intrinsics.checkNotNullParameter(shaiDanSourcePage, "shaiDanSourcePage");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(anchorContentV2, "anchorContentV2");
        this.LIZ = videoPaths;
        this.LIZIZ = imagePaths;
        this.LIZJ = anchorId;
        this.LIZLLL = anchorIcon;
        this.LJ = anchorContent;
        this.LJFF = productTitle;
        this.LJI = content;
        this.LJII = j;
        this.LJIIIIZZ = activityExtraInfo;
        this.LJIIIZ = shaiDanSourcePage;
        this.LJIIJ = shootWay;
        this.LJIIJJI = productId;
        this.LJIIL = anchorContentV2;
    }
}
