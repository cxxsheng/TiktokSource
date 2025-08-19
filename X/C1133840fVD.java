package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133840fVD {

    @SerializedName("callback_url")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    public C1133840fVD() {
        this("", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallbackInfo(calbackUrl='");
        sb.append(this.LIZ);
        sb.append("', enterFrom='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1133840fVD(String calbackUrl, String enterFrom) {
        Intrinsics.checkNotNullParameter(calbackUrl, "calbackUrl");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = calbackUrl;
        this.LIZIZ = enterFrom;
    }
}
