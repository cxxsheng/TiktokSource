package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0nd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446250nd6 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("interval")
    public long LIZIZ = 86400;

    @SerializedName("sample")
    public int LIZJ = 1;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public List<Integer> LIZLLL = new ArrayList();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }
}
