package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687410Qr2 {
    public String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public final TabItemListener LJ;
    public Pair<Integer, Integer> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C687410Qr2)) {
            return false;
        }
        C687410Qr2 c687410Qr2 = (C687410Qr2) obj;
        return Intrinsics.areEqual(this.LIZ, c687410Qr2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c687410Qr2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c687410Qr2.LIZJ) && this.LIZLLL == c687410Qr2.LIZLLL && Intrinsics.areEqual(this.LJ, c687410Qr2.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        TabItemListener tabItemListener = this.LJ;
        return iHashCode + (tabItemListener == null ? 0 : tabItemListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabItem(text=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", shootMode=");
        sb.append(this.LIZJ);
        sb.append(", defaultSelected=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C687410Qr2(String text, String tag, String shootMode, boolean z, TabItemListener tabItemListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        this.LIZ = text;
        this.LIZIZ = tag;
        this.LIZJ = shootMode;
        this.LIZLLL = z;
        this.LJ = tabItemListener;
    }
}
