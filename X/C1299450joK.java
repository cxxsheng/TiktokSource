package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299450joK {

    @SerializedName("live_urge_gift_lynx_scheme")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C1299450joK() {
        this("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_douyin%2Fpages%2Fgift%2Furgegift%2Frusher%2Ftemplate.js&gravity=bottom&type=popup&load_taro=0&rate_height=220&lynx_thread=2&window_floating=0&abandon_coordinate=1&enable_lynx_bg=1&animation_type=present");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveUrgeGiftConfigContent:%s", this.LIZ);
    }

    public C1299450joK(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.LIZ = scheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299450joK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1299450joK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
