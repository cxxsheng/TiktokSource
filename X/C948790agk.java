package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0agk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948790agk {

    @SerializedName("status")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("show_more_column")
    public final Boolean LIZJ;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C948790agk() {
        this(null, null, null);
    }

    public C948790agk(Integer num, String str, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
    }
}
