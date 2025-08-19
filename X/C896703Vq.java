package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C896703Vq {

    @SerializedName("ai_enabled")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C896703Vq) && Intrinsics.areEqual(this.LIZ, ((C896703Vq) obj).LIZ);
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
        sb.append("AISettings(aiEnabled=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C896703Vq() {
        this(null);
    }

    public C896703Vq(Boolean bool) {
        this.LIZ = bool;
    }
}
