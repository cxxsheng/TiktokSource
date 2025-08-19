package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.PhotoTemplate;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887810YlU {

    @SerializedName("effect_aweme")
    public List<? extends Aweme> LIZ;

    @SerializedName("has_more_detail")
    public boolean LIZIZ;

    @SerializedName("has_more_aweme")
    public boolean LIZJ;

    @SerializedName("effect_detail")
    public List<? extends PhotoTemplate> LIZLLL;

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
        List<? extends PhotoTemplate> list2 = this.LIZLLL;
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
        if (!Intrinsics.areEqual(C887810YlU.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchPhotoInfo");
        C887810YlU c887810YlU = (C887810YlU) obj;
        if (Intrinsics.areEqual(this.LIZ, c887810YlU.LIZ) && this.LIZIZ == c887810YlU.LIZIZ && this.LIZJ == c887810YlU.LIZJ && Intrinsics.areEqual(this.LIZLLL, c887810YlU.LIZLLL)) {
            return true;
        }
        return false;
    }
}
