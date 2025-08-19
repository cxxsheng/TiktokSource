package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Neg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603310Neg {

    @SerializedName("container_type")
    public Integer LIZ;

    @SerializedName("bundle_url")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZJ;

    @SerializedName("jump_url")
    public String LIZLLL;

    @SerializedName("api_config")
    public C598240NRr LJ;

    @SerializedName("hybrid_container_type")
    public Integer LJFF;

    public final C598240NRr LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public final void LJI(Integer num) {
        this.LIZ = num;
    }

    public final void LJII(Integer num) {
        this.LJFF = num;
    }
}
