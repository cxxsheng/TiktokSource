package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1039003v7 {

    @SerializedName("text_config")
    public final C1038903v6 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1039003v7) && Intrinsics.areEqual(this.LIZ, ((C1039003v7) obj).LIZ);
    }

    public final int hashCode() {
        C1038903v6 c1038903v6 = this.LIZ;
        if (c1038903v6 == null) {
            return 0;
        }
        return c1038903v6.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupAiPetElfConfig(textConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1038903v6 LIZ() {
        return this.LIZ;
    }

    public C1039003v7() {
        this(null);
    }

    public C1039003v7(C1038903v6 c1038903v6) {
        this.LIZ = c1038903v6;
    }
}
