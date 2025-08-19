package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778710UZu {

    @SerializedName("speed_rate")
    public final Float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C778710UZu) && Intrinsics.areEqual((Object) this.LIZ, (Object) ((C778710UZu) obj).LIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        if (f == null) {
            return 0;
        }
        return f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdFeedVVConfig(speedRate=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZ;
    }

    public C778710UZu() {
        this(null);
    }

    public C778710UZu(Float f) {
        this.LIZ = f;
    }
}
