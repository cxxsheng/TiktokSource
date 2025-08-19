package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976140bOr {

    @SerializedName("request_append_click")
    public final boolean LIZ;

    @SerializedName("request_append_show")
    public final boolean LIZIZ;

    @SerializedName("show_configuration")
    public final C975830bOM LIZJ;

    @SerializedName("click_configuration")
    public final C975830bOM LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976140bOr)) {
            return false;
        }
        C976140bOr c976140bOr = (C976140bOr) obj;
        return this.LIZ == c976140bOr.LIZ && this.LIZIZ == c976140bOr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c976140bOr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c976140bOr.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C975830bOM c975830bOM = this.LIZJ;
        int iHashCode = (i + (c975830bOM == null ? 0 : c975830bOM.hashCode())) * 31;
        C975830bOM c975830bOM2 = this.LIZLLL;
        return iHashCode + (c975830bOM2 != null ? c975830bOM2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BehaviorRequestConfig(request_append_click=");
        sb.append(this.LIZ);
        sb.append(", request_append_show=");
        sb.append(this.LIZIZ);
        sb.append(", show_configuration=");
        sb.append(this.LIZJ);
        sb.append(", click_configuration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C975830bOM LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final C975830bOM LIZLLL() {
        return this.LIZJ;
    }

    public C976140bOr() {
        this(false, false, null, null);
    }

    public C976140bOr(boolean z, boolean z2, C975830bOM c975830bOM, C975830bOM c975830bOM2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c975830bOM;
        this.LIZLLL = c975830bOM2;
    }
}
