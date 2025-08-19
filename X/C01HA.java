package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01HA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HA {

    @SerializedName("is_landing_life_video")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C01HA() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedMobData:%s", this.LIZ);
    }

    public C01HA(List<String> landingLifeVideo) {
        Intrinsics.checkNotNullParameter(landingLifeVideo, "landingLifeVideo");
        this.LIZ = landingLifeVideo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01HA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01HA) obj).LIZ}, new Object[]{this.LIZ});
    }
}
