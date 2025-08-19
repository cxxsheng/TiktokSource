package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0cbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022270cbG {

    @SerializedName(alternate = {"t"}, value = "template_id")
    public String LIZ = "";

    @SerializedName(alternate = {"c"}, value = "unread_cnt")
    public Integer LIZIZ = 0;

    @SerializedName(alternate = {"ts"}, value = "latest_time")
    public Long LIZJ = 0L;

    @SerializedName(alternate = {"d"}, value = "degraded")
    public Boolean LIZLLL = Boolean.FALSE;

    @SerializedName(alternate = {"e"}, value = MiPushMessage.KEY_EXTRA)
    public String LJ = "";

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final void LJFF(Boolean bool) {
        this.LIZLLL = bool;
    }

    public final void LJI(String str) {
        this.LJ = str;
    }

    public final void LJII(Long l) {
        this.LIZJ = l;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZ = str;
    }

    public final void LJIIIZ(Integer num) {
        this.LIZIZ = num;
    }
}
