package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVP extends ECApiData {

    @SerializedName("switch")
    public final Boolean a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UVP) && Intrinsics.areEqual(this.a, ((C0UVP) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionLiveStore(switch=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UVP() {
        this(null);
    }

    public C0UVP(Boolean bool) {
        this.a = bool;
    }
}
