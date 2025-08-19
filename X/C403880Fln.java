package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403880Fln {

    @SerializedName("is_use_install_cache")
    public final boolean LIZ;

    @SerializedName("install_cache_valid_mills")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403880Fln) {
            return CheckNpe.checkEqual(((C403880Fln) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OmniCooperationConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C403880Fln() {
        this(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C403880Fln(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
