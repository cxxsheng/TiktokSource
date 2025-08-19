package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Ypy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890590Ypy {
    public int LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;
    public final JSONArray LJFF;
    public final String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C890590Ypy() {
        int i = 0;
        this(i, (String) null, i, (JSONObject) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C890590Ypy)) {
            return false;
        }
        C890590Ypy c890590Ypy = (C890590Ypy) obj;
        return this.LIZ == c890590Ypy.LIZ && Intrinsics.areEqual(this.LIZIZ, c890590Ypy.LIZIZ) && this.LIZJ == c890590Ypy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c890590Ypy.LIZLLL) && Intrinsics.areEqual(this.LJ, c890590Ypy.LJ) && Intrinsics.areEqual(this.LJFF, c890590Ypy.LJFF) && Intrinsics.areEqual(this.LJI, c890590Ypy.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRankModel(id=");
        sb.append(this.LIZ);
        sb.append(", inFeedAwemeId=");
        sb.append(this.LIZIZ);
        sb.append(", awemeStatus=");
        sb.append(this.LIZJ);
        sb.append(", awemeData=");
        sb.append(this.LIZLLL);
        sb.append(", awemeActionData=");
        sb.append(this.LJ);
        sb.append(", awemeCandidateData=");
        sb.append(this.LJFF);
        sb.append(", desc=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C890590Ypy(int i, String str, int i2, JSONObject jSONObject, JSONObject jSONObject2, String str2, int i3) {
        JSONArray jSONArray;
        JSONObject jSONObject3 = jSONObject2;
        int i4 = i2;
        JSONObject jSONObject4 = jSONObject;
        String str3 = str;
        int i5 = (i3 & 1) != 0 ? -1 : i;
        str3 = (i3 & 2) != 0 ? "0" : str3;
        i4 = (i3 & 4) != 0 ? -1 : i4;
        jSONObject4 = (i3 & 8) != 0 ? new JSONObject() : jSONObject4;
        jSONObject3 = (i3 & 16) != 0 ? new JSONObject() : jSONObject3;
        if ((i3 & 32) != 0) {
            jSONArray = new JSONArray();
        } else {
            jSONArray = null;
        }
        this(i5, str3, i4, jSONObject4, jSONObject3, jSONArray, (i3 & 64) == 0 ? str2 : null);
    }

    public C890590Ypy(int i, String inFeedAwemeId, int i2, JSONObject awemeData, JSONObject awemeActionData, JSONArray awemeCandidateData, String str) {
        Intrinsics.checkNotNullParameter(inFeedAwemeId, "inFeedAwemeId");
        Intrinsics.checkNotNullParameter(awemeData, "awemeData");
        Intrinsics.checkNotNullParameter(awemeActionData, "awemeActionData");
        Intrinsics.checkNotNullParameter(awemeCandidateData, "awemeCandidateData");
        this.LIZ = i;
        this.LIZIZ = inFeedAwemeId;
        this.LIZJ = i2;
        this.LIZLLL = awemeData;
        this.LJ = awemeActionData;
        this.LJFF = awemeCandidateData;
        this.LJI = str;
    }
}
