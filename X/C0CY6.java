package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CY6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY6 extends C0CY7 {

    @SerializedName("from_component_id")
    public String LIZIZ;

    @SerializedName("to_component_id")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CY6)) {
            return false;
        }
        C0CY6 c0cy6 = (C0CY6) obj;
        return Intrinsics.areEqual(this.LIZIZ, c0cy6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cy6.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomSnackbarConfig(fromComponentId=");
        sb.append(this.LIZIZ);
        sb.append(", toComponentId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C0CY6() {
        this(null, null);
    }

    public C0CY6(String str, String str2) {
        super(0);
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
