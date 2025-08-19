package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0iUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248880iUl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sample_rate_config")
    public final C0PCS LIZIZ;

    @SerializedName("drop_frame_levels")
    public final List<C1234850i88> LIZJ;

    @SerializedName("block_threshold_frames")
    public final int LIZLLL;

    public C1248880iUl() {
        this(false, null, null, 0, 15, null);
    }

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248880iUl) {
            return CheckNpe.checkEqual(((C1248880iUl) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdFpsDropFrameConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final List<C1234850i88> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LJ() {
        JsonElement jsonElement;
        double dLIZ = this.LIZIZ.LIZ();
        try {
            JsonObject jsonObjectLIZIZ = this.LIZIZ.LIZIZ();
            if (jsonObjectLIZIZ != null && jsonObjectLIZIZ.has("bdar_video") && (jsonElement = this.LIZIZ.LIZIZ().get("bdar_video")) != null) {
                dLIZ = jsonElement.getAsDouble();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.pe.AdFpsDropFrameConfig", "isSampleHit", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (Random.Default.nextDouble(0.0d, 1.0d) <= dLIZ) {
            return true;
        }
        return false;
    }

    public C1248880iUl(boolean z, C0PCS sampleRateConfig, List<C1234850i88> dropFrameLevels, int i) {
        Intrinsics.checkNotNullParameter(sampleRateConfig, "sampleRateConfig");
        Intrinsics.checkNotNullParameter(dropFrameLevels, "dropFrameLevels");
        this.LIZ = z;
        this.LIZIZ = sampleRateConfig;
        this.LIZJ = dropFrameLevels;
        this.LIZLLL = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1248880iUl(boolean z, C0PCS c0pcs, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i2 & 1) != 0 ? true : z;
        c0pcs = (i2 & 2) != 0 ? new C0PCS(0.01d, null) : c0pcs;
        if ((i2 & 4) != 0) {
            List<C1234850i88> list2 = C1234850i88.LIZJ;
            list = C1234850i88.LIZJ;
        }
        this(z, c0pcs, list, (i2 & 8) != 0 ? 3 : i);
    }
}
