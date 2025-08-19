package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.exp.model.StringList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293800jfD {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("delay_check_ms")
    public final int LIZIZ;

    @SerializedName("query_retry_count")
    public final int LIZJ;

    @SerializedName("allow_isp_change_trigger")
    public final boolean LIZLLL;

    @SerializedName("connect_info")
    public final List<C20149013lt> LJ;

    @SerializedName("support_eupf_url_paths")
    public final StringList LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293800jfD)) {
            return false;
        }
        C1293800jfD c1293800jfD = (C1293800jfD) obj;
        return this.LIZ == c1293800jfD.LIZ && this.LIZIZ == c1293800jfD.LIZIZ && this.LIZJ == c1293800jfD.LIZJ && this.LIZLLL == c1293800jfD.LIZLLL && Intrinsics.areEqual(this.LJ, c1293800jfD.LJ) && Intrinsics.areEqual(this.LJFF, c1293800jfD.LJFF);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<C20149013lt> list = this.LJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        StringList stringList = this.LJFF;
        return iHashCode + (stringList != null ? stringList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EUPFConnectConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", delayTime=");
        sb.append(this.LIZIZ);
        sb.append(", retryCount=");
        sb.append(this.LIZJ);
        sb.append(", allowISPChangeTrigger=");
        sb.append(this.LIZLLL);
        sb.append(", connectInfos=");
        sb.append(this.LJ);
        sb.append(", urlPaths=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C20149013lt> LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final StringList LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public C1293800jfD() {
        this(0, 0, 1, true, CollectionsKt__CollectionsKt.emptyList(), new StringList());
    }

    public C1293800jfD(int i, int i2, int i3, boolean z, List<C20149013lt> list, StringList stringList) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = list;
        this.LJFF = stringList;
    }
}
