package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nuy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457330nuy {

    @SerializedName("code")
    public Integer LIZ;

    @SerializedName("status")
    public Integer LIZIZ;

    @SerializedName("status_msg")
    public String LIZJ;

    @SerializedName("data")
    public C1457340nuz LIZLLL;

    public C1457330nuy() {
    }

    public C1457330nuy(int i, int i2, String statusMsg, C1457340nuz data) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = Integer.valueOf(i);
        this.LIZIZ = Integer.valueOf(i2);
        this.LIZJ = statusMsg;
        this.LIZLLL = data;
    }
}
