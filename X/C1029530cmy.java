package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0cmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029530cmy {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("aweme")
    public final Aweme LIZJ;

    @SerializedName("products")
    public final List<C1029800cnP> LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C1029540cmz LJ;

    public final Aweme LIZ() {
        return this.LIZJ;
    }

    public final C1029540cmz LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<C1029800cnP> LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }
}
