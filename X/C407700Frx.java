package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407700Frx {

    @SerializedName("aweme_info")
    public Aweme LIZ;

    @SerializedName("show_tab")
    public List<C435201fv> LIZIZ;

    @SerializedName("user_list")
    public List<C2080507yi> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407700Frx)) {
            return false;
        }
        C407700Frx c407700Frx = (C407700Frx) obj;
        return Intrinsics.areEqual(this.LIZ, c407700Frx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407700Frx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407700Frx.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        List<C435201fv> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C2080507yi> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchInterestFilterCardModel(awemeInfo=");
        sb.append(this.LIZ);
        sb.append(", showTabList=");
        sb.append(this.LIZIZ);
        sb.append(", userList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C435201fv> LIZ() {
        return this.LIZIZ;
    }

    public final List<C2080507yi> LIZIZ() {
        return this.LIZJ;
    }

    public C407700Frx() {
        this(null, null, null);
    }

    public C407700Frx(Aweme aweme, List<C435201fv> list, List<C2080507yi> list2) {
        this.LIZ = aweme;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
