package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V00, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V00 {
    public final String LIZ;
    public final Scene LIZIZ;
    public final Step LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final Map<String, String> LJFF;

    public C0V00() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V00)) {
            return false;
        }
        C0V00 c0v00 = (C0V00) obj;
        return Intrinsics.areEqual(this.LIZ, c0v00.LIZ) && this.LIZIZ == c0v00.LIZIZ && this.LIZJ == c0v00.LIZJ && this.LIZLLL == c0v00.LIZLLL && this.LJ == c0v00.LJ && Intrinsics.areEqual(this.LJFF, c0v00.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(phoneNumber=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", step=");
        sb.append(this.LIZJ);
        sb.append(", isRetry=");
        sb.append(this.LIZLLL);
        sb.append(", ignoreDialog=");
        sb.append(this.LJ);
        sb.append(", extraParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0V00(String phoneNumber, Scene scene, Step step, boolean z, Map map, int i) {
        z = (i & 16) != 0 ? false : z;
        map = (i & 32) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = phoneNumber;
        this.LIZIZ = scene;
        this.LIZJ = step;
        this.LIZLLL = false;
        this.LJ = z;
        this.LJFF = map;
    }
}
