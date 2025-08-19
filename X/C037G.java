package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037G, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037G {

    @SerializedName("local_life_auto_open_lynx_popup")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C037G) && Intrinsics.areEqual(this.LIZ, ((C037G) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFixAutoOpenLynxPopupSettingEntity(autoOpenLynxPopup=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C037G(Boolean bool) {
        this.LIZ = bool;
    }
}
