package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439401gb {

    @SerializedName("mix_cards")
    public final List<C407410FrU> LIZ;

    @SerializedName("cursor")
    public final long LIZIZ;

    @SerializedName("has_more")
    public final int LIZJ;

    @SerializedName("status_code")
    public final int LIZLLL;

    @SerializedName("status_msg")
    public final String LJ;

    @SerializedName("log_pb")
    public final LogPbBean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439401gb)) {
            return false;
        }
        C439401gb c439401gb = (C439401gb) obj;
        return Intrinsics.areEqual(this.LIZ, c439401gb.LIZ) && this.LIZIZ == c439401gb.LIZIZ && this.LIZJ == c439401gb.LIZJ && this.LIZLLL == c439401gb.LIZLLL && Intrinsics.areEqual(this.LJ, c439401gb.LJ) && Intrinsics.areEqual(this.LJFF, c439401gb.LJFF);
    }

    public final int hashCode() {
        List<C407410FrU> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        int i = ((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        LogPbBean logPbBean = this.LJFF;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecCompilationResponseV2(cardList=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMsg=");
        sb.append(this.LJ);
        sb.append(", logPb=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C407410FrU> LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final LogPbBean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C439401gb() {
        this(new ArrayList(), 0L, 0, 0, "", null);
    }

    public C439401gb(List<C407410FrU> list, long j, int i, int i2, String str, LogPbBean logPbBean) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = logPbBean;
    }
}
