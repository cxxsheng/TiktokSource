package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121860fBt {

    @SerializedName("dwell_time")
    public final int LIZ;

    @SerializedName("video_count")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1121860fBt) {
            return CheckNpe.checkEqual(((C1121860fBt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotspotWidgetChannelGuideFrequencyConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1121860fBt() {
        this(5, 18);
    }

    public C1121860fBt(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
