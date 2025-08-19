package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.Props;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887820YlV {

    @SerializedName("effect_aweme")
    public List<? extends Aweme> LIZ;

    @SerializedName("has_more_detail")
    public boolean LIZIZ;

    @SerializedName("has_more_aweme")
    public boolean LIZJ;

    @SerializedName("effect_detail")
    public List<? extends Props> LIZLLL;

    public final int hashCode() {
        int iHashCode;
        List<? extends Aweme> list = this.LIZ;
        int iHashCode2 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((((iHashCode * 31) + (this.LIZIZ ? 1 : 0)) * 31) + (this.LIZJ ? 1 : 0)) * 31;
        List<? extends Props> list2 = this.LIZLLL;
        if (list2 != null) {
            iHashCode2 = list2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C887820YlV.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchPropsInfo");
        C887820YlV c887820YlV = (C887820YlV) obj;
        if (Intrinsics.areEqual(this.LIZ, c887820YlV.LIZ) && this.LIZIZ == c887820YlV.LIZIZ && this.LIZJ == c887820YlV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c887820YlV.LIZLLL)) {
            return true;
        }
        return false;
    }
}
