package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418360mu7 {

    @SerializedName("result")
    public String LIZ;

    public C1418360mu7(int i, Throwable th) {
        String strValueOf;
        if (th instanceof ApiServerException) {
            strValueOf = String.valueOf(((ApiException) th).getErrorCode());
        } else {
            strValueOf = String.valueOf(i);
        }
        this.LIZ = strValueOf;
    }
}
