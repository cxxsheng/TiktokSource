package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417950GKg {
    public final int LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final List<AigcMedia> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417950GKg)) {
            return false;
        }
        C417950GKg c417950GKg = (C417950GKg) obj;
        return this.LIZ == c417950GKg.LIZ && Intrinsics.areEqual(this.LIZIZ, c417950GKg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c417950GKg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c417950GKg.LIZLLL) && this.LJ == c417950GKg.LJ && this.LJFF == c417950GKg.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return ((((((iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreProcessedResult(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", effectParams=");
        sb.append(this.LIZJ);
        sb.append(", medias=");
        sb.append(this.LIZLLL);
        sb.append(", needOutput=");
        sb.append(this.LJ);
        sb.append(", needMediaExtra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417950GKg(int i, String str, JSONObject jSONObject, List<AigcMedia> medias, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
        this.LIZLLL = medias;
        this.LJ = z;
        this.LJFF = z2;
    }
}
