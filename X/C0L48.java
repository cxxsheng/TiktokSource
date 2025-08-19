package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L48, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L48 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final List<String> LJIIJ;
    public final List<String> LJIIJJI;
    public final List<String> LJIIL;
    public final String LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, Integer.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0L48) {
            return CheckNpe.checkEqual(((C0L48) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PostCanvasInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0L48(String contentTitle, String content, long j, String price, String sales, String productTitle, String productId, int i, String activityExtraJson, String shaidanSourcePage, List<String> srcImageList, List<String> srcVideoList, List<String> allMediaList, String topic) {
        Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(sales, "sales");
        Intrinsics.checkNotNullParameter(productTitle, "productTitle");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(activityExtraJson, "activityExtraJson");
        Intrinsics.checkNotNullParameter(shaidanSourcePage, "shaidanSourcePage");
        Intrinsics.checkNotNullParameter(srcImageList, "srcImageList");
        Intrinsics.checkNotNullParameter(srcVideoList, "srcVideoList");
        Intrinsics.checkNotNullParameter(allMediaList, "allMediaList");
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.LIZ = contentTitle;
        this.LIZIZ = content;
        this.LIZJ = j;
        this.LIZLLL = price;
        this.LJ = sales;
        this.LJFF = productTitle;
        this.LJI = productId;
        this.LJII = i;
        this.LJIIIIZZ = activityExtraJson;
        this.LJIIIZ = shaidanSourcePage;
        this.LJIIJ = srcImageList;
        this.LJIIJJI = srcVideoList;
        this.LJIIL = allMediaList;
        this.LJIILIIL = topic;
    }
}
