package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0WPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826990WPm {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("action_type")
    public final Integer LIZIZ;

    @SerializedName("announcement_type")
    public final Integer LIZJ;

    @SerializedName("jump_content")
    public final String LIZLLL;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C826990WPm() {
        this(null, null, null, null);
    }

    public C826990WPm(String str, Integer num, Integer num2, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str2;
    }
}
