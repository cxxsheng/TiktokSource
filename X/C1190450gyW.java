package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190450gyW {

    @SerializedName("guide_times")
    public final int LIZ;

    @SerializedName("guide_play_dur")
    public final float LIZIZ;

    @SerializedName("guide_circle_and_click_text")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1190450gyW) {
            return CheckNpe.checkEqual(((C1190450gyW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CircleSearchPageGuideConfig:%s,%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1190450gyW() {
        this(3, 4.0f, "画圈或点按任意位置进行搜索");
    }

    public C1190450gyW(int i, float f, String textForAll) {
        Intrinsics.checkNotNullParameter(textForAll, "textForAll");
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = textForAll;
    }
}
