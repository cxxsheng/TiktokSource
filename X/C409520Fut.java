package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.utils.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Fut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409520Fut<T> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public T LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra LIZJ;

    public final T LIZ() {
        return this.LIZIZ;
    }
}
