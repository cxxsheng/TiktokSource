package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607080Nkl {

    @SerializedName("get_Extension_card")
    public final boolean LIZ;

    @SerializedName("extension_card_param")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607080Nkl)) {
            return false;
        }
        C607080Nkl c607080Nkl = (C607080Nkl) obj;
        return this.LIZ == c607080Nkl.LIZ && Intrinsics.areEqual(this.LIZIZ, c607080Nkl.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowExtensionCardControlDTO(hasExtensionCard=");
        sb.append(this.LIZ);
        sb.append(", extensionCardParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C607080Nkl() {
        this(false, null);
    }

    public C607080Nkl(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
