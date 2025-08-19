package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343601Ex {

    @SerializedName("size_config")
    public final HashMap<String, Long> LIZ;

    public final HashMap<String, Long> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExCacheSizeConfig:%s", this.LIZ);
    }

    public C343601Ex(HashMap<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C343601Ex)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C343601Ex) obj).LIZ}, new Object[]{this.LIZ});
    }
}
