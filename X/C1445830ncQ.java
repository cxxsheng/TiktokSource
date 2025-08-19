package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0ncQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445830ncQ {

    @SerializedName("category_id")
    public Long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName(Constants.PACKAGE_NAME)
    public String LIZJ;

    @SerializedName("warning_msg")
    public String LIZLLL;

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final void LJ(Long l) {
        this.LIZ = l;
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJII(String str) {
        this.LIZLLL = str;
    }
}
