package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.Banner;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842390WuQ implements InterfaceC842400WuR {
    public final Banner LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClassroomOutlineBannerViewItem:%s", this.LIZ);
    }

    public C842390WuQ(Banner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.LIZ = banner;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C842390WuQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C842390WuQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
