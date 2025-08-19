package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921050zyu {

    @SerializedName("photo_tab_name")
    public final String LIZ;

    @SerializedName("video_tab_name")
    public final String LIZIZ;

    @SerializedName("text_tab_name")
    public final String LIZJ;

    @SerializedName("live_tab_name")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1921050zyu) {
            return CheckNpe.checkEqual(((C1921050zyu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialRecordTabNameConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1921050zyu() {
        this("照片", "视频", "文字", "直播");
    }

    public C1921050zyu(String photoTabName, String videoTabName, String textTabName, String liveTabName) {
        Intrinsics.checkNotNullParameter(photoTabName, "photoTabName");
        Intrinsics.checkNotNullParameter(videoTabName, "videoTabName");
        Intrinsics.checkNotNullParameter(textTabName, "textTabName");
        Intrinsics.checkNotNullParameter(liveTabName, "liveTabName");
        this.LIZ = photoTabName;
        this.LIZIZ = videoTabName;
        this.LIZJ = textTabName;
        this.LIZLLL = liveTabName;
    }
}
