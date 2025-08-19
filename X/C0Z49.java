package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Z49, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z49 {
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C896350YzG LIZLLL;
    public JSONObject LJ;

    public C0Z49() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z49)) {
            return false;
        }
        C0Z49 c0z49 = (C0Z49) obj;
        return Intrinsics.areEqual(this.LIZ, c0z49.LIZ) && this.LIZIZ == c0z49.LIZIZ && this.LIZJ == c0z49.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0z49.LIZLLL) && Intrinsics.areEqual(this.LJ, c0z49.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C896350YzG c896350YzG = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c896350YzG == null ? 0 : c896350YzG.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussSearchSession(query=");
        sb.append(this.LIZ);
        sb.append(", hasUserScroll=");
        sb.append(this.LIZIZ);
        sb.append(", hasTabChanged=");
        sb.append(this.LIZJ);
        sb.append(", commentConfig=");
        sb.append(this.LIZLLL);
        sb.append(", clientEngineExtra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z49(int i) {
        this.LIZ = null;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
