package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779580UbJ {

    @SerializedName("player_update_schedule")
    public final List<Long> LIZ;

    @SerializedName("recall_days")
    public final long LIZIZ;

    public C779580UbJ() {
        this(CollectionsKt__CollectionsKt.emptyList(), 5L);
    }

    public C779580UbJ(List<Long> playerUpdateSchedule, long j) {
        Intrinsics.checkNotNullParameter(playerUpdateSchedule, "playerUpdateSchedule");
        this.LIZ = playerUpdateSchedule;
        this.LIZIZ = j;
    }
}
