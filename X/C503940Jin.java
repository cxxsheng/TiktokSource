package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503940Jin {

    @SerializedName("im_social_effect")
    public C503950Jio LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C503940Jin) && Intrinsics.areEqual(this.LIZ, ((C503940Jin) obj).LIZ);
    }

    public final int hashCode() {
        C503950Jio c503950Jio = this.LIZ;
        if (c503950Jio == null) {
            return 0;
        }
        return c503950Jio.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SdkExtra(effectExtraInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C503950Jio LIZ() {
        return this.LIZ;
    }

    public C503940Jin() {
        this(null);
    }

    public C503940Jin(C503950Jio c503950Jio) {
        this.LIZ = c503950Jio;
    }
}
