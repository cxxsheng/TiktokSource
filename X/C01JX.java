package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.01JX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JX {

    @SerializedName("scene_view_map")
    public final HashMap<String, C633202Sh> LIZ;

    public final HashMap<String, C633202Sh> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$GetTaskViewModel:%s", this.LIZ);
    }

    public C01JX(HashMap<String, C633202Sh> map) {
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01JX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01JX) obj).LIZ}, new Object[]{this.LIZ});
    }
}
