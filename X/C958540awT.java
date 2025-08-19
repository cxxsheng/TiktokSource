package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958540awT {

    @SerializedName("open_url")
    public final String LIZ;

    @SerializedName("open_title")
    public final String LIZIZ;

    @SerializedName("open_succ_option")
    public final String LIZJ;

    @SerializedName("open_fail_option")
    public final String LIZLLL;

    @SerializedName("open_icon_title")
    public final String LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958540awT) {
            return CheckNpe.checkEqual(((C958540awT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorStarOpenInfo:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C958540awT(String url, String title, String succText, String failText, String iconTips) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(succText, "succText");
        Intrinsics.checkNotNullParameter(failText, "failText");
        Intrinsics.checkNotNullParameter(iconTips, "iconTips");
        this.LIZ = url;
        this.LIZIZ = title;
        this.LIZJ = succText;
        this.LIZLLL = failText;
        this.LJ = iconTips;
    }
}
