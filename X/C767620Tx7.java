package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767620Tx7 {
    public static final Pair<Integer, Integer> LJFF = TuplesKt.to(-1, -1);
    public static final Pair<Integer, Integer> LJI = TuplesKt.to(-2, -2);
    public static final Pair<Integer, Integer> LJII = TuplesKt.to(-3, -2);
    public final int LIZ;
    public final String LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C767620Tx7) {
            return CheckNpe.checkEqual(((C767620Tx7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IUnifyCropRatioItem:%s,%s,%s,%s,%s", LIZ());
    }

    public C767620Tx7(int i, String itemText, Pair<Integer, Integer> itemRatio, String talkbackContent, String mobText) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        Intrinsics.checkNotNullParameter(itemRatio, "itemRatio");
        Intrinsics.checkNotNullParameter(talkbackContent, "talkbackContent");
        Intrinsics.checkNotNullParameter(mobText, "mobText");
        this.LIZ = i;
        this.LIZIZ = itemText;
        this.LIZJ = itemRatio;
        this.LIZLLL = talkbackContent;
        this.LJ = mobText;
    }
}
