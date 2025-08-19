package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321600CcN {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName("platform")
    public final String LIZJ;

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public C321600CcN(String url, String version, String platform) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZ = url;
        this.LIZIZ = version;
        this.LIZJ = platform;
    }
}
