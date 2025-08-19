package X;

import com.coremedia.iso.boxes.FreeBox;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0u6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695320u6p {
    public final C1695330u6q LIZ;

    public final List<Pair<String, Boolean>> LIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        Pair[] pairArr = new Pair[5];
        boolean z4 = false;
        pairArr[0] = TuplesKt.to(FreeBox.TYPE, Boolean.TRUE);
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null) {
            z = c1695330u6q.LJIJJ;
        } else {
            z = false;
        }
        pairArr[1] = TuplesKt.to("play_ahead", Boolean.valueOf(z));
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            z2 = c1695330u6q2.LJIJI;
        } else {
            z2 = false;
        }
        pairArr[2] = TuplesKt.to("vmember", Boolean.valueOf(z2));
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null) {
            z3 = c1695330u6q3.LJIIZILJ;
        } else {
            z3 = false;
        }
        pairArr[3] = TuplesKt.to("iaa", Boolean.valueOf(z3));
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 != null) {
            z4 = c1695330u6q4.LJIJ;
        }
        pairArr[4] = TuplesKt.to("iap", Boolean.valueOf(z4));
        return CollectionsKt__CollectionsKt.listOf((Object[]) pairArr);
    }

    public final List<Pair<String, Boolean>> LIZIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        Pair[] pairArr = new Pair[5];
        boolean z4 = false;
        pairArr[0] = TuplesKt.to(FreeBox.TYPE, Boolean.TRUE);
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null) {
            z = c1695330u6q.LJIJJ;
        } else {
            z = false;
        }
        pairArr[1] = TuplesKt.to("play_ahead", Boolean.valueOf(z));
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            z2 = c1695330u6q2.LJIILLIIL;
        } else {
            z2 = false;
        }
        pairArr[2] = TuplesKt.to("vmember", Boolean.valueOf(z2));
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null) {
            z3 = c1695330u6q3.LJIILJJIL;
        } else {
            z3 = false;
        }
        pairArr[3] = TuplesKt.to("iaa", Boolean.valueOf(z3));
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 != null) {
            z4 = c1695330u6q4.LJIILL;
        }
        pairArr[4] = TuplesKt.to("iap", Boolean.valueOf(z4));
        return CollectionsKt__CollectionsKt.listOf((Object[]) pairArr);
    }

    public C1695320u6p(C1695330u6q c1695330u6q) {
        this.LIZ = c1695330u6q;
    }
}
