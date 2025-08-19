package X;

import X.C404280FmR;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0bDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969330bDs<T extends C404280FmR> {

    @SerializedName("biz_tag")
    public final String LIZ;

    @SerializedName("biz_tags")
    public final List<String> LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<T> LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<T> LIZJ() {
        return this.LIZJ;
    }
}
