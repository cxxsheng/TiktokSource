package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794290Uz2 {
    public final Scene LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final HashMap<String, String> LJFF;
    public final HashMap<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794290Uz2)) {
            return false;
        }
        C794290Uz2 c794290Uz2 = (C794290Uz2) obj;
        return this.LIZ == c794290Uz2.LIZ && Intrinsics.areEqual(this.LIZIZ, c794290Uz2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c794290Uz2.LIZJ) && this.LIZLLL == c794290Uz2.LIZLLL && this.LJ == c794290Uz2.LJ && Intrinsics.areEqual(this.LJFF, c794290Uz2.LJFF) && Intrinsics.areEqual(this.LJI, c794290Uz2.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        HashMap<String, String> map = this.LJFF;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        HashMap<String, String> map2 = this.LJI;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(scene=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", platform=");
        sb.append(this.LIZJ);
        sb.append(", platformAppId=");
        sb.append(this.LIZLLL);
        sb.append(", accountType=");
        sb.append(this.LJ);
        sb.append(", commonMobParam=");
        sb.append(this.LJFF);
        sb.append(", failMobParam=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C794290Uz2(Scene scene, String code, int i, int i2, HashMap map, HashMap map2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZ = scene;
        this.LIZIZ = code;
        this.LIZJ = "aweme_v2";
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = map;
        this.LJI = map2;
    }
}
