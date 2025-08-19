package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0hH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201910hH0 {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("placeholder")
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C1201910hH0() {
        this(null, null, null, null);
    }

    public C1201910hH0(Integer num, String str, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
