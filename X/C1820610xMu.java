package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820610xMu {

    @SerializedName("android_whitelist")
    public final List<String> LIZ;

    @SerializedName("page_count")
    public final int LIZIZ;

    @SerializedName("effective_talk_time")
    public final long LIZJ;

    @SerializedName("lynx_url")
    public final String LIZLLL;

    @SerializedName("im_av_delete_no_wifi_toast")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1820610xMu) {
            return CheckNpe.checkEqual(((C1820610xMu) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMAVShowFeedbackPageConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final List<String> LJFF() {
        return this.LIZ;
    }

    public C1820610xMu(List<String> whiteList, int i, long j, String lynxUrl, boolean z) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        this.LIZ = whiteList;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = lynxUrl;
        this.LJ = z;
    }
}
