package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0uug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726230uug {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final Integer LIZ;

    @SerializedName("awe_type")
    public final int[] LIZIZ;

    public final int[] LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C1726230uug() {
        this(null, null);
    }

    public C1726230uug(Integer num, int[] iArr) {
        this.LIZ = num;
        this.LIZIZ = iArr;
    }
}
