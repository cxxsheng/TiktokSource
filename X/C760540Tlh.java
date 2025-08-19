package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760540Tlh {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("image_url")
    public final String LIZIZ;

    @SerializedName("offset_x_scale")
    public final float LIZJ;

    @SerializedName("offset_y_scale")
    public final float LIZLLL;

    @SerializedName("size_scale")
    public final float LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C760540Tlh) {
            return CheckNpe.checkEqual(((C760540Tlh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AILivePhotoWatermarkConfig$Config:%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final float LJFF() {
        return this.LJ;
    }

    public C760540Tlh() {
        this(true, "https://lf3-static.bytednsdoc.com/obj/eden-cn/teeh7plwupsnuhd/ai_creation/live_photo/watermark/watermark.png", 0.0339f, 0.0339f, 0.247f);
    }

    public C760540Tlh(boolean z, String imageUrl, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.LIZ = z;
        this.LIZIZ = imageUrl;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
    }
}
