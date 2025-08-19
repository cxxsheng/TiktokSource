package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1T, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V1T {

    @SerializedName("result_action")
    public final String LIZ;

    @SerializedName("verify_ticket")
    public final String LIZIZ;

    @SerializedName("error_code")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL;

    @SerializedName("alert_text")
    public final String LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V1T) {
            return CheckNpe.checkEqual(((C0V1T) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpSmsVerifyDataModel:%s,%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0V1T() {
        this("", "", 0, "", "");
    }

    public final boolean LJ() {
        if (this.LIZJ == 0 && !TextUtils.equals(this.LIZ, "success")) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LIZJ == 0 && TextUtils.equals(this.LIZ, "success")) {
            return true;
        }
        return false;
    }

    public C0V1T(String resultAction, String verifyTicket, int i, String description, String alertText) {
        Intrinsics.checkNotNullParameter(resultAction, "resultAction");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(alertText, "alertText");
        this.LIZ = resultAction;
        this.LIZIZ = verifyTicket;
        this.LIZJ = i;
        this.LIZLLL = description;
        this.LJ = alertText;
    }
}
