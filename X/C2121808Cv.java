package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.LogPbBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2121808Cv {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("result")
    public ArrayList<C2121908Cw> LIZJ;

    @SerializedName("log_pb")
    public LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2121808Cv)) {
            return false;
        }
        C2121808Cv c2121808Cv = (C2121808Cv) obj;
        return this.LIZ == c2121808Cv.LIZ && Intrinsics.areEqual(this.LIZIZ, c2121808Cv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2121808Cv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2121808Cv.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<C2121908Cw> arrayList = this.LIZJ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMVideoSafetyCheckResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", result=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPbBean LIZ() {
        return this.LIZLLL;
    }

    public final ArrayList<C2121908Cw> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C2121808Cv() {
        this(0, null, null, null);
    }

    public C2121808Cv(int i, String str, ArrayList<C2121908Cw> arrayList, LogPbBean logPbBean) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = logPbBean;
    }
}
