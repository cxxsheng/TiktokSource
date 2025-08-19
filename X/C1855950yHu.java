package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855950yHu {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("share_text")
    public final String LIZIZ;

    @SerializedName("play_x_s")
    public final long LIZJ;

    @SerializedName("feed_allow_from")
    public final List<String> LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1855950yHu) {
            return CheckNpe.checkEqual(((C1855950yHu) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareIncentiveTaskConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1855950yHu() {
        this(true, "分享", 16L, CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"));
    }

    public C1855950yHu(boolean z, String shareText, long j, List<String> feedAllowFrom) {
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        Intrinsics.checkNotNullParameter(feedAllowFrom, "feedAllowFrom");
        this.LIZ = z;
        this.LIZIZ = shareText;
        this.LIZJ = j;
        this.LIZLLL = feedAllowFrom;
    }
}
