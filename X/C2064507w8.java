package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.PatchTextValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2064507w8 {

    @SerializedName("model")
    public final PatchTextValue LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2064507w8) && Intrinsics.areEqual(this.LIZ, ((C2064507w8) obj).LIZ);
    }

    public final int hashCode() {
        PatchTextValue patchTextValue = this.LIZ;
        if (patchTextValue == null) {
            return 0;
        }
        return patchTextValue.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchModelValue(model=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PatchTextValue LIZ() {
        return this.LIZ;
    }

    public C2064507w8() {
        this(null);
    }

    public C2064507w8(PatchTextValue patchTextValue) {
        this.LIZ = patchTextValue;
    }
}
