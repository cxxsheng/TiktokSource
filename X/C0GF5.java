package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GF5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GF5 {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("json_data")
    public String LIZJ;

    @SerializedName("data")
    public List<Object> LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0GF4 LJ;

    @SerializedName("tip_msg")
    public String LJFF;

    public final C0GF4 LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String toString() {
        String strLIZJ = C2325508x8.LIZJ(this);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
        return strLIZJ;
    }
}
