package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1041, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1041 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("data")
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("log_pb")
    public LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1041)) {
            return false;
        }
        AnonymousClass1041 anonymousClass1041 = (AnonymousClass1041) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1041.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1041.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1041.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1041.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookModuleInfo(id=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", logPB=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final LogPbBean LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public AnonymousClass1041() {
        this(null, null, null, null);
    }

    public final void LJ(LogPbBean logPbBean) {
        this.LIZLLL = logPbBean;
    }

    public AnonymousClass1041(String str, String str2, String str3, LogPbBean logPbBean) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = logPbBean;
    }
}
