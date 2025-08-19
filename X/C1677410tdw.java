package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677410tdw {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_msg")
    public final String LIZIZ;

    @SerializedName("VideoData")
    public final List<Aweme> LIZJ;

    @SerializedName("FeedGameData")
    public final Aweme LIZLLL;

    @SerializedName("open_schema")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1677410tdw)) {
            return false;
        }
        C1677410tdw c1677410tdw = (C1677410tdw) obj;
        return this.LIZ == c1677410tdw.LIZ && Intrinsics.areEqual(this.LIZIZ, c1677410tdw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1677410tdw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1677410tdw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1677410tdw.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<Aweme> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDirectPlayInnerResp(errNo=");
        sb.append(this.LIZ);
        sb.append(", errMsg=");
        sb.append(this.LIZIZ);
        sb.append(", videoData=");
        sb.append(this.LIZJ);
        sb.append(", feedGameData=");
        sb.append(this.LIZLLL);
        sb.append(", openSchema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final Aweme LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final List<Aweme> LJ() {
        return this.LIZJ;
    }

    public C1677410tdw() {
        this(0, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1677410tdw(int i, String str, List<? extends Aweme> list, Aweme aweme, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = aweme;
        this.LJ = str2;
    }
}
