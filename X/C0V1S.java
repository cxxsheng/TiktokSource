package X;

import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1S, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V1S {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0V1T LIZIZ;
    public BaseApiResponse LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V1S) {
            return CheckNpe.checkEqual(((C0V1S) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpSmsVerifyModel:%s,%s", LIZIZ());
    }

    public final C0V1T LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        if (TextUtils.equals(this.LIZ, "success") && this.LIZIZ.LJFF()) {
            return true;
        }
        return false;
    }

    public C0V1S(String message, C0V1T data) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = message;
        this.LIZIZ = data;
    }
}
