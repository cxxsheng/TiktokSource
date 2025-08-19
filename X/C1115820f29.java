package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0f29, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115820f29 {

    @SerializedName("publish_guide_widget_enable")
    public final int LIZ;

    @SerializedName("publish_guide_widget_request_update_time")
    public final long LIZIZ;

    @SerializedName("publish_guide_widget_show_count")
    public final int LIZJ;

    @SerializedName("publish_guide_widget_show_interval_days")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1115820f29) {
            return CheckNpe.checkEqual(((C1115820f29) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishGuideWidgetConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1115820f29() {
        this(0, 48L, 3, 14);
    }

    public C1115820f29(int i, long j, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
