package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8175031e {

    @SerializedName("log_sample_rate")
    public final float LIZ;

    @SerializedName("event_sample_rate_map")
    public final Map<String, Float> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8175031e) {
            return CheckNpe.checkEqual(((C8175031e) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorSampleConfig:%s,%s", LIZJ());
    }

    public final Map<String, Float> LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C8175031e() {
        this(1.0f, MapsKt__MapsKt.emptyMap());
    }

    public C8175031e(float f, Map<String, Float> eventSampleRateMap) {
        Intrinsics.checkNotNullParameter(eventSampleRateMap, "eventSampleRateMap");
        this.LIZ = f;
        this.LIZIZ = eventSampleRateMap;
    }
}
