package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962910b3W {

    @SerializedName("confirm_dynmamic_url")
    public final C962890b3U LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C962910b3W) && Intrinsics.areEqual(this.LIZ, ((C962910b3W) obj).LIZ);
    }

    public final int hashCode() {
        C962890b3U c962890b3U = this.LIZ;
        if (c962890b3U == null) {
            return 0;
        }
        return c962890b3U.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiOrderSettingEntity(confirmDynamicUrl=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C962890b3U LIZ() {
        return this.LIZ;
    }

    public C962910b3W() {
        this(null);
    }

    public C962910b3W(C962890b3U c962890b3U) {
        this.LIZ = c962890b3U;
    }
}
