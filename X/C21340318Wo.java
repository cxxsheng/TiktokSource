package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21340318Wo {

    @SerializedName("dimension")
    public final C21329918So LIZ;

    @SerializedName("enable")
    public final int LIZIZ;

    @SerializedName("delay_time")
    public final long LIZJ;

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final C21329918So LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public C21340318Wo(C21329918So dimension, int i, long j) {
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        this.LIZ = dimension;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
