package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745220vPJ {

    @SerializedName("message_status_fix")
    public final boolean LIZ;

    @SerializedName("resend_pre_check")
    public final boolean LIZIZ;

    @SerializedName("send_path_fix")
    public final boolean LIZJ;

    @SerializedName("auth_key_preload")
    public final boolean LIZLLL;

    @SerializedName("pic_retry_configs")
    public final List<C1746640vRb> LJ;

    @SerializedName("video_retry_configs")
    public final List<C1746640vRb> LJFF;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1745220vPJ) {
            return CheckNpe.checkEqual(((C1745220vPJ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ABMediaMessageFailureOpt$Config:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<C1746640vRb> LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final List<C1746640vRb> LJI() {
        return this.LJFF;
    }

    public C1745220vPJ() {
        this(false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1745220vPJ(boolean z, boolean z2, boolean z3, boolean z4, List<C1746640vRb> picRetryConfigs, List<C1746640vRb> videoRetryConfigs) {
        Intrinsics.checkNotNullParameter(picRetryConfigs, "picRetryConfigs");
        Intrinsics.checkNotNullParameter(videoRetryConfigs, "videoRetryConfigs");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = picRetryConfigs;
        this.LJFF = videoRetryConfigs;
    }
}
