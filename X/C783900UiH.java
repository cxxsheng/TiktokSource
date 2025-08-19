package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0UiH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783900UiH {

    @SerializedName("interval")
    public long LIZ = 60;

    @SerializedName("tag_ids")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{602, 604, 605});

    @SerializedName("threshold")
    public int LIZJ = 5;

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }
}
