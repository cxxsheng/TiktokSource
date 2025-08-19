package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2053707uO {

    @SerializedName("im_online_status_group")
    public final int LIZ;

    @SerializedName("im_active_how_many_online_ago")
    public final List<Integer> LIZIZ;

    @SerializedName("im_active_current_online_today")
    public final boolean LIZJ;

    @SerializedName("im_active_current_online_yesterday")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2053707uO)) {
            return false;
        }
        C2053707uO c2053707uO = (C2053707uO) obj;
        return this.LIZ == c2053707uO.LIZ && Intrinsics.areEqual(this.LIZIZ, c2053707uO.LIZIZ) && this.LIZJ == c2053707uO.LIZJ && this.LIZLLL == c2053707uO.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Integer> list = this.LIZIZ;
        return ((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ABImOnlineStatusDisplay(imOnlineStatusGroup=");
        sb.append(this.LIZ);
        sb.append(", imActivehowManyOnlineAgo=");
        sb.append(this.LIZIZ);
        sb.append(", imActiveCurrentOnlineToday=");
        sb.append(this.LIZJ);
        sb.append(", imActiveCurrentOnlineYesterday=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZJ() {
        return this.LIZIZ;
    }

    public C2053707uO() {
        this(0, CollectionsKt__CollectionsKt.emptyList(), true, true);
    }

    public C2053707uO(int i, List<Integer> list, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
