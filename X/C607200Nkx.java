package X;

import com.bytedance.android.ec.window.base.SyncType;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Nkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607200Nkx {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("product_count")
    public final Integer LIZIZ;

    @SerializedName("type")
    public final SyncType LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final SyncType LIZJ() {
        return this.LIZJ;
    }

    public C607200Nkx() {
        this(null, null, null);
    }

    public C607200Nkx(String str, Integer num, SyncType syncType) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = syncType;
    }
}
