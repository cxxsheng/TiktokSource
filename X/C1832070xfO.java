package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832070xfO {

    @SerializedName("conversation_short_id")
    public final long LIZ;

    @SerializedName("period")
    public final int LIZIZ;

    @SerializedName("visit_members")
    public final int LIZJ;

    @SerializedName("total_members")
    public final int LIZLLL;

    @SerializedName("visit_rate")
    public final String LJ;

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C1832070xfO(long j, int i, int i2, int i3, String visitRate) {
        Intrinsics.checkNotNullParameter(visitRate, "visitRate");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = visitRate;
    }
}
