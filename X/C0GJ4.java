package X;

import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJ4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJ4 {

    @SerializedName(UserBox.TYPE)
    public final String LIZ;

    @SerializedName("image_url")
    public final String LIZIZ;

    @SerializedName("video_url")
    public final String LIZJ;

    @SerializedName("video_format")
    public final String LIZLLL;

    @SerializedName("text")
    public final String LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GJ4) {
            return CheckNpe.checkEqual(((C0GJ4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateAigcResponseResult:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C0GJ4(String uuid, String imageUrl, String videoUrl, String videoFormat, String text) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = uuid;
        this.LIZIZ = imageUrl;
        this.LIZJ = videoUrl;
        this.LIZLLL = videoFormat;
        this.LJ = text;
    }
}
