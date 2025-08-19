package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5620020x {

    @SerializedName("item_to_playinfo")
    public final Map<String, Object> LIZ;

    @SerializedName("action_type")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5620020x) {
            return CheckNpe.checkEqual(((C5620020x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WatchLaterUpsertBody:%s,%s", LIZ());
    }

    public C5620020x(Map<String, ? extends Object> playInfo, int i) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        this.LIZ = playInfo;
        this.LIZIZ = i;
    }
}
