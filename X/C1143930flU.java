package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0flU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143930flU {

    @SerializedName("task_id")
    public final Long LIZ;

    @SerializedName("task_key")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1143930flU() {
        this(0L, null, null);
    }

    public final String toString() {
        String strLIZLLL = JsonParseUtils.LIZLLL(this);
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "toJSONString(...)");
        return strLIZLLL;
    }

    public C1143930flU(Long l, String str, String str2) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
