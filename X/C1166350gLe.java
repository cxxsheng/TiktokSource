package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0gLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166350gLe {

    @SerializedName("coin_task_style")
    public final int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("text")
    public final String LIZLLL;

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1166350gLe() {
        this(0, null, null, null);
    }

    public C1166350gLe(int i, String str, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
