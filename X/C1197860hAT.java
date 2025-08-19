package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197860hAT {

    @SerializedName("biz_params")
    public String LIZ = "";

    @SerializedName("biz_params_v2")
    public String LIZIZ = "";

    @SerializedName("url")
    public String LIZJ = "";

    @SerializedName("need_hide_pendant")
    public Boolean LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null && this.LIZJ != null) {
            int iHashCode = 0;
            int iHashCode2 = str.hashCode();
            String str2 = this.LIZJ;
            if (str2 != null) {
                iHashCode = str2.hashCode();
            }
            return iHashCode2 + iHashCode;
        }
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1197860hAT)) {
            return false;
        }
        C1197860hAT c1197860hAT = (C1197860hAT) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1197860hAT.LIZ) || !Intrinsics.areEqual(this.LIZJ, c1197860hAT.LIZJ) || !Intrinsics.areEqual(this.LIZIZ, c1197860hAT.LIZIZ)) {
            return false;
        }
        return true;
    }
}
