package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854360XWt {

    @SerializedName("animation_duration")
    public final int LIZ;

    @SerializedName("show_duration")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C854360XWt) {
            return CheckNpe.checkEqual(((C854360XWt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeBottomTabLongPressExp$ABConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C854360XWt() {
        this(CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT);
    }

    public C854360XWt(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
