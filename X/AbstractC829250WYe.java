package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0WYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC829250WYe {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("need_login")
    public final boolean LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("dot_tip_config")
    public final C829300WYj LIZLLL;

    public final C829300WYj LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public AbstractC829250WYe() {
        this(null, true, null, null);
    }

    public AbstractC829250WYe(String str, boolean z, String str2, C829300WYj c829300WYj) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = c829300WYj;
    }
}
