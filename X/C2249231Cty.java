package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249231Cty {

    @SerializedName("task_info")
    public final String LIZ;

    @SerializedName("button_text")
    public final String LIZIZ;

    @SerializedName("out_share_info")
    public final C787030UnK LIZJ;

    @SerializedName("track_ext")
    public final HashMap<String, String> LIZLLL;

    @SerializedName("exercise_conversation_short_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249231Cty)) {
            return false;
        }
        C2249231Cty c2249231Cty = (C2249231Cty) obj;
        return Intrinsics.areEqual(this.LIZ, c2249231Cty.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2249231Cty.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2249231Cty.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2249231Cty.LIZLLL) && Intrinsics.areEqual(this.LJ, c2249231Cty.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C787030UnK c787030UnK = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c787030UnK == null ? 0 : c787030UnK.hashCode())) * 31;
        HashMap<String, String> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FacialGuessShareConfig(taskInfo=");
        sb.append(this.LIZ);
        sb.append(", buttonText=");
        sb.append(this.LIZIZ);
        sb.append(", outShareInfo=");
        sb.append(this.LIZJ);
        sb.append(", trackExt=");
        sb.append(this.LIZLLL);
        sb.append(", exerciseConversationShortId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C787030UnK LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final HashMap<String, String> LJ() {
        return this.LIZLLL;
    }

    public C2249231Cty() {
        this(null, null, null, null, null);
    }

    public C2249231Cty(String str, String str2, C787030UnK c787030UnK, HashMap<String, String> map, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c787030UnK;
        this.LIZLLL = map;
        this.LJ = str3;
    }
}
