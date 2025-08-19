package X;

import com.bytedance.android.live.recharge.order.aio.OrderResultCode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21181317o0 {

    @SerializedName("result_code")
    public int LIZ;

    @SerializedName("error_code")
    public int LIZIZ;

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public String LIZJ = "";

    @SerializedName("error_prompt")
    public String LIZLLL = "";

    public final int LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(int i) {
        this.LIZIZ = i;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJ(OrderResultCode resultCode) {
        Intrinsics.checkNotNullParameter(resultCode, "resultCode");
        this.LIZ = resultCode.getValue();
    }
}
