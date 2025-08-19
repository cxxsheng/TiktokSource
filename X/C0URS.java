package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URS {

    @SerializedName("channels")
    public final List<String> LIZ;

    @SerializedName("bundles")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URS) {
            return CheckNpe.checkEqual(((C0URS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMStreakAchievePageMatcher$MatchConfig:%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C0URS() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"im_commerce_reactlynx", "im_flame_reactlynx"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"react_popup_fire_achievement/template.js", "popup_pet_space_achievement/template.js"}));
    }

    public C0URS(List<String> channels, List<String> bundles) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(bundles, "bundles");
        this.LIZ = channels;
        this.LIZIZ = bundles;
    }
}
