package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0301, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0301 {

    @SerializedName("invalid_room")
    public final HashMap<String, Long> LIZ;

    public final HashMap<String, Long> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShopLocalRoomCache:%s", this.LIZ);
    }

    public AnonymousClass0301() {
        this(new HashMap());
    }

    public AnonymousClass0301(HashMap<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0301)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AnonymousClass0301) obj).LIZ}, new Object[]{this.LIZ});
    }
}
