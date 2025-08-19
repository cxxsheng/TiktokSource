package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.142W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142W {
    public final Throwable LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C142X LIZIZ;

    @SerializedName("data")
    public List<C939740aS9> LIZJ;

    public final C142X LIZ() {
        return this.LIZIZ;
    }

    public final List<C939740aS9> LIZIZ() {
        return this.LIZJ;
    }

    public C142W() {
        this(null);
    }

    public C142W(Throwable th) {
        this.LIZ = th;
    }
}
