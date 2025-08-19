package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195180h69 {

    @SerializedName("label_name")
    public final String LIZ;

    @SerializedName("tab_name")
    public final String LIZIZ;

    @SerializedName("tab_type")
    public final String LIZJ;

    @SerializedName("selector_type")
    public final int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchTab(labelName=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", tabType=");
        sb.append(this.LIZJ);
        sb.append(", selectorType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1195180h69() {
        this("", "", "", 1);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i = iHashCode + iHashCode2;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i + iHashCode3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1195180h69)) {
            return false;
        }
        C1195180h69 c1195180h69 = (C1195180h69) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1195180h69.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c1195180h69.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c1195180h69.LIZJ)) {
            return false;
        }
        return true;
    }

    public C1195180h69(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
