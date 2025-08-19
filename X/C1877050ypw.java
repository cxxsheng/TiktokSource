package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ypw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877050ypw {

    @SerializedName("panel_id")
    public final long LIZ;

    @SerializedName("panel_name")
    public final String LIZIZ;

    @SerializedName("count")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1877050ypw) {
            return CheckNpe.checkEqual(((C1877050ypw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralPostFetchCategoryConfig$CategoryConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1877050ypw() {
        this(44632L, "mix", 60);
    }

    public C1877050ypw(long j, String panelName, int i) {
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        this.LIZ = j;
        this.LIZIZ = panelName;
        this.LIZJ = i;
    }
}
