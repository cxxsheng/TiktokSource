package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Zx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920460Zx3 {

    @SerializedName("use_freq")
    public boolean LIZ;

    @SerializedName("use_slide_out")
    public boolean LIZIZ;

    @SerializedName("negative_feedback_freq")
    public long LIZJ;

    @SerializedName("continuous_negative_feedback_freq")
    public long LIZLLL;

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final long LIZ() {
        long j = 60;
        return this.LIZLLL * j * j;
    }

    public final long LIZIZ() {
        long j = 60;
        return this.LIZJ * j * j;
    }
}
