package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488380Iyn {
    public final C488650IzE LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C488380Iyn)) {
            return false;
        }
        C488380Iyn c488380Iyn = (C488380Iyn) obj;
        return Intrinsics.areEqual(this.LIZ, c488380Iyn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c488380Iyn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c488380Iyn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c488380Iyn.LIZLLL) && Intrinsics.areEqual(this.LJ, c488380Iyn.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMountInfo(appInfo=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(", snapshotPath=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C488380Iyn(C488650IzE appInfo, String str, String path, String str2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = appInfo;
        this.LIZIZ = str;
        this.LIZJ = path;
        this.LIZLLL = str2;
        this.LJ = jSONObject;
    }

    public static C488380Iyn LIZ(C488380Iyn c488380Iyn, String str, String str2, String str3, JSONObject jSONObject, int i) {
        C488650IzE appInfo;
        JSONObject jSONObject2 = jSONObject;
        String str4 = str3;
        String path = str2;
        String str5 = str;
        if ((i & 1) != 0) {
            appInfo = c488380Iyn.LIZ;
        } else {
            appInfo = null;
        }
        if ((i & 2) != 0) {
            str5 = c488380Iyn.LIZIZ;
        }
        if ((i & 4) != 0) {
            path = c488380Iyn.LIZJ;
        }
        if ((i & 8) != 0) {
            str4 = c488380Iyn.LIZLLL;
        }
        if ((i & 16) != 0) {
            jSONObject2 = c488380Iyn.LJ;
        }
        c488380Iyn.getClass();
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(path, "path");
        return new C488380Iyn(appInfo, str5, path, str4, jSONObject2);
    }
}
