package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCachePickOptType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCachePickWorkerType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOW {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("worker_type")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UOW) {
            return CheckNpe.checkEqual(((C0UOW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdCachePickConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C0UOW() {
        this(SplashAdCachePickOptType.NONE.ordinal(), SplashAdCachePickWorkerType.BACKGROUND.ordinal());
    }

    public C0UOW(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
