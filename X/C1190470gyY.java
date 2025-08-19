package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190470gyY {

    @SerializedName("guide_times")
    public final int LIZ;

    @SerializedName("guide_play_dur")
    public final float LIZIZ;

    @SerializedName("guide_click_text")
    public final String LIZJ;

    @SerializedName("guide_circle_text")
    public final String LIZLLL;

    @SerializedName("guide_circle_and_click_text")
    public final String LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1190470gyY) {
            return CheckNpe.checkEqual(((C1190470gyY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VSearchBgGuideOption:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C1190470gyY() {
        this(3, 5.0f, "点按图片任意位置可进行搜索", "画圈或划线进行搜索", "画圈或点按任意位置进行搜索");
    }

    public C1190470gyY(int i, float f, String textForClick, String textForCircle, String textForAll) {
        Intrinsics.checkNotNullParameter(textForClick, "textForClick");
        Intrinsics.checkNotNullParameter(textForCircle, "textForCircle");
        Intrinsics.checkNotNullParameter(textForAll, "textForAll");
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = textForClick;
        this.LIZLLL = textForCircle;
        this.LJ = textForAll;
    }
}
