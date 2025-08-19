package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20642415jH {

    @SerializedName("lut_channel")
    public final String LIZ;

    @SerializedName("lut_cdn_url")
    public final String LIZIZ;

    @SerializedName("eye_protect_channel")
    public final String LIZJ;

    @SerializedName("color_correct_channel")
    public final String LIZLLL;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20642415jH) {
            return CheckNpe.checkEqual(((C20642415jH) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CsrColorEffectResModel:%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C20642415jH() {
        this("csr_color_effect_lut_files", "https://lf26-dy-cdn-tos.bytegecko.com/obj/ies.fe.gecko/3b05cef2156db0b52695eb70584c6545", "csr_eye_protect_demo_video", "csr_color_correct_demo_imgs");
    }

    public C20642415jH(String lutChannel, String lutCdnUrl, String eyeProtectChannel, String colorCorrectChannel) {
        Intrinsics.checkNotNullParameter(lutChannel, "lutChannel");
        Intrinsics.checkNotNullParameter(lutCdnUrl, "lutCdnUrl");
        Intrinsics.checkNotNullParameter(eyeProtectChannel, "eyeProtectChannel");
        Intrinsics.checkNotNullParameter(colorCorrectChannel, "colorCorrectChannel");
        this.LIZ = lutChannel;
        this.LIZIZ = lutCdnUrl;
        this.LIZJ = eyeProtectChannel;
        this.LIZLLL = colorCorrectChannel;
    }
}
