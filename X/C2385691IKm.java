package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.1IKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385691IKm {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("id")
    public Long LIZ;

    @SerializedName("status")
    public Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("sub_info")
    public C2385721IKp LIZLLL;

    @SerializedName("cover_url")
    public List<String> LJ;

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final C2385721IKp LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }
}
