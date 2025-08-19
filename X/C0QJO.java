package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QJO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QJO implements C0QJJ {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public String LIZLLL;
    public LiveMode LJ;
    public Pair<Integer, Integer> LJFF;
    public long LJI;
    public Boolean LJII;

    public C0QJO() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QJO)) {
            return false;
        }
        C0QJO c0qjo = (C0QJO) obj;
        return Intrinsics.areEqual(this.LIZ, c0qjo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qjo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0qjo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0qjo.LIZLLL) && this.LJ == c0qjo.LJ && Intrinsics.areEqual(this.LJFF, c0qjo.LJFF) && this.LJI == c0qjo.LJI && Intrinsics.areEqual(this.LJII, c0qjo.LJII);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        Pair<Integer, Integer> pair = this.LJFF;
        int iHashCode5 = pair == null ? 0 : pair.hashCode();
        long j = this.LJI;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool4 = this.LJII;
        return i + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BroadcastStreamInitData(isAllInOne=");
        sb.append(this.LIZ);
        sb.append(", isAllInOnePreview=");
        sb.append(this.LIZIZ);
        sb.append(", directEnterActivity=");
        sb.append(this.LIZJ);
        sb.append(", sdkParams=");
        sb.append(this.LIZLLL);
        sb.append(", liveMode=");
        sb.append(this.LJ);
        sb.append(", landscapeRatio=");
        sb.append(this.LJFF);
        sb.append(", sessionCode=");
        sb.append(this.LJI);
        sb.append(", needRestartLiveStream=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QJO(Object obj) {
        Boolean bool = Boolean.FALSE;
        LiveMode liveMode = LiveMode.VIDEO;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        this.LIZ = bool;
        this.LIZIZ = bool;
        this.LIZJ = bool;
        this.LIZLLL = "";
        this.LJ = liveMode;
        this.LJFF = null;
        this.LJI = 0L;
        this.LJII = bool;
    }
}
