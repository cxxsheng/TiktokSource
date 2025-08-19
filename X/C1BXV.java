package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXV {

    @SerializedName("top_tab_text_config")
    public final C1BXU LIZ;

    @SerializedName("bottom_tab_text_config")
    public final C1BXU LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BXV)) {
            return false;
        }
        C1BXV c1bxv = (C1BXV) obj;
        return Intrinsics.areEqual(this.LIZ, c1bxv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bxv.LIZIZ);
    }

    public final int hashCode() {
        C1BXU c1bxu = this.LIZ;
        int iHashCode = (c1bxu == null ? 0 : c1bxu.hashCode()) * 31;
        C1BXU c1bxu2 = this.LIZIZ;
        return iHashCode + (c1bxu2 != null ? c1bxu2.hashCode() : 0);
    }

    public final C1BXU LIZ() {
        return this.LIZIZ;
    }

    public final C1BXU LIZIZ() {
        return this.LIZ;
    }

    public C1BXV() {
        this(null, null);
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ top_tab_text_config: ");
        C1BXU c1bxu = this.LIZ;
        String string2 = null;
        if (c1bxu != null) {
            string = c1bxu.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", bottom_tab_text_config: ");
        C1BXU c1bxu2 = this.LIZIZ;
        if (c1bxu2 != null) {
            string2 = c1bxu2.toString();
        }
        sb.append(string2);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public C1BXV(C1BXU c1bxu, C1BXU c1bxu2) {
        this.LIZ = c1bxu;
        this.LIZIZ = c1bxu2;
    }
}
