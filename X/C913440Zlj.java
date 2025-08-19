package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913440Zlj {

    @SerializedName("data")
    public final C779910Ubq LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C01OY LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    public final C779910Ubq LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        if (this.LIZJ == 0) {
            return true;
        }
        return false;
    }

    public C913440Zlj(C779910Ubq data, C01OY extra, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = data;
        this.LIZIZ = extra;
        this.LIZJ = i;
    }
}
