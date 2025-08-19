package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142U, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142U {

    @SerializedName("enter_from")
    public String LIZ;

    @SerializedName("configs")
    public List<C142V> LIZIZ;

    public final List<C142V> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void LIZJ(List<C142V> list) {
        this.LIZIZ = list;
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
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
        if (!Intrinsics.areEqual(C142U.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.experiment.FeedStatisticsSetting.FeedCreateStatisticsConfig");
        if (Intrinsics.areEqual(this.LIZ, ((C142U) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
