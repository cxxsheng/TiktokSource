package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438450H1c {

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LIZ;

    @SerializedName("app_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438450H1c)) {
            return false;
        }
        C438450H1c c438450H1c = (C438450H1c) obj;
        return Intrinsics.areEqual(this.LIZ, c438450H1c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c438450H1c.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfo(pkgName=");
        sb.append(this.LIZ);
        sb.append(", appName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C438450H1c() {
        this("", "");
    }

    public C438450H1c(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
