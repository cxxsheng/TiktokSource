package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.15fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20620715fm {

    @SerializedName("impr_id")
    public final String LIZ;

    @SerializedName("group_id")
    public final String LIZIZ;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C20620715fm() {
        this(null, null, null);
    }

    public C20620715fm(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
