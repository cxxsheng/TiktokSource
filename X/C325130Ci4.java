package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ci4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325130Ci4 {
    public static final /* synthetic */ int LIZIZ = 0;

    @SerializedName("spec_id")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C325130Ci4) && Intrinsics.areEqual(this.LIZ, ((C325130Ci4) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPSkuPreviewClickParams(specId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C325130Ci4() {
        this(null);
    }

    public C325130Ci4(String str) {
        this.LIZ = str;
    }
}
