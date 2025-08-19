package X;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437410nOq {
    public final int LIZ;
    public final Sticker LIZIZ;
    public final C1484910odS LIZJ;
    public final String LIZLLL;
    public final List<C1437470nOw> LJ;
    public float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1437410nOq)) {
            return false;
        }
        C1437410nOq c1437410nOq = (C1437410nOq) obj;
        return this.LIZ == c1437410nOq.LIZ && Intrinsics.areEqual(this.LIZIZ, c1437410nOq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1437410nOq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1437410nOq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1437410nOq.LJ) && Float.compare(this.LJFF, c1437410nOq.LJFF) == 0;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Sticker sticker = this.LIZIZ;
        int iHashCode = (i + (sticker == null ? 0 : sticker.hashCode())) * 31;
        C1484910odS c1484910odS = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1484910odS == null ? 0 : c1484910odS.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<C1437470nOw> list = this.LJ;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LensData(type=");
        sb.append(this.LIZ);
        sb.append(", sticker=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(", LensTabDatas=");
        sb.append(this.LJ);
        sb.append(", defaultValue=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1437410nOq(int i, Sticker sticker, C1484910odS c1484910odS, String str, List<C1437470nOw> list, float f) {
        this.LIZ = i;
        this.LIZIZ = sticker;
        this.LIZJ = c1484910odS;
        this.LIZLLL = str;
        this.LJ = list;
        this.LJFF = f;
    }
}
