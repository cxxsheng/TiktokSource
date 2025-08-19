package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.025d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5730025d {

    @SerializedName("permissions")
    public final Map<String, C618902Mu> LIZ;

    public final Map<String, C618902Mu> LIZ() {
        return this.LIZ;
    }

    public C5730025d() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReasonablePermissionManager$ReasonablePermissionEntry:%s", this.LIZ);
    }

    public C5730025d(Map<String, C618902Mu> map) {
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5730025d)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C5730025d) obj).LIZ}, new Object[]{this.LIZ});
    }
}
