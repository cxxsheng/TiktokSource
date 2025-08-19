package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0320, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0320 {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("uri")
    public final String LIZIZ;

    @SerializedName("uri_skey")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0320) {
            return CheckNpe.checkEqual(((AnonymousClass0320) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScreenShotUrl:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass0320() {
        this("", "", "");
    }

    public AnonymousClass0320(String key, String uri, String uriSkey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uriSkey, "uriSkey");
        this.LIZ = key;
        this.LIZIZ = uri;
        this.LIZJ = uriSkey;
    }
}
