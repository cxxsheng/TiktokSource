package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423130Gbk {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("template_list")
    public final ArrayList<C423220Gbt> LIZJ;

    @SerializedName("cursor")
    public int LIZLLL;

    @SerializedName("long_cursor")
    public long LJ;

    @SerializedName("has_more")
    public int LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LJI;

    @SerializedName("log_pb")
    public final LogPb LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C423130Gbk)) {
            return false;
        }
        C423130Gbk c423130Gbk = (C423130Gbk) obj;
        return this.LIZ == c423130Gbk.LIZ && Intrinsics.areEqual(this.LIZIZ, c423130Gbk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c423130Gbk.LIZJ) && this.LIZLLL == c423130Gbk.LIZLLL && this.LJ == c423130Gbk.LJ && this.LJFF == c423130Gbk.LJFF && Intrinsics.areEqual(this.LJI, c423130Gbk.LJI) && Intrinsics.areEqual(this.LJII, c423130Gbk.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<C423220Gbt> arrayList = this.LIZJ;
        int iHashCode2 = (((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i2 = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF) * 31;
        Extra extra = this.LJI;
        int iHashCode3 = (i2 + (extra == null ? 0 : extra.hashCode())) * 31;
        LogPb logPb = this.LJII;
        return iHashCode3 + (logPb != null ? logPb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergedCollectionListResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", templateList=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", longCursor=");
        sb.append(this.LJ);
        sb.append(", hasMore=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(", logPb=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final LogPb LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final ArrayList<C423220Gbt> LJI() {
        return this.LIZJ;
    }

    public C423130Gbk() {
        this(-1, null, new ArrayList(), 0, 0L, -1, null, null);
    }

    public final void LJII(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LJFF = i;
    }

    public final void LJIIIZ(long j) {
        this.LJ = j;
    }

    public C423130Gbk(int i, String str, ArrayList<C423220Gbt> arrayList, int i2, long j, int i3, Extra extra, LogPb logPb) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = i2;
        this.LJ = j;
        this.LJFF = i3;
        this.LJI = extra;
        this.LJII = logPb;
    }
}
