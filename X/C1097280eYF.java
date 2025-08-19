package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0eYF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097280eYF {

    @SerializedName("points")
    public final List<C1097290eYG> LIZ;

    @SerializedName("repeat_duration")
    public final long LIZIZ;

    public final List<C1097290eYG> LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C1097280eYF() {
        this(new ArrayList(), 0L);
    }

    public C1097280eYF(List<C1097290eYG> list, long j) {
        this.LIZ = list;
        this.LIZIZ = j;
    }
}
