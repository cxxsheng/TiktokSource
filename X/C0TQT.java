package X;

import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;

/* renamed from: X.0TQT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQT {

    @SerializedName("is_live_photo")
    public final Boolean LIZ;

    @SerializedName("live_photo_mode")
    public final Integer LIZIZ;

    @Deprecated(message = "不要用，直接崩溃")
    public C0TQT() {
        this(null, null);
    }

    public C0TQT(Boolean bool, Integer num) {
        this.LIZ = bool;
        this.LIZIZ = num;
    }
}
