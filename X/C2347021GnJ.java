package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.1GnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347021GnJ {

    @SerializedName("titles")
    public List<C2347031GnK> LIZ;

    @SerializedName("cycle")
    public long LIZIZ;

    @SerializedName("link_icon")
    public ECUrlModel LIZJ;

    @SerializedName("business_id")
    public long LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C1GMA LJ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final C1GMA LIZIZ() {
        return this.LJ;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZJ;
    }

    public final List<C2347031GnK> LIZLLL() {
        return this.LIZ;
    }
}
