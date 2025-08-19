package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.PublishThumbImagesGuidePopupWindow;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770480U4d {
    public final PublishThumbImagesGuidePopupWindow.TrianglePosition LIZ;
    public final PublishThumbImagesGuidePopupWindow.WindowPosition LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C770480U4d)) {
            return false;
        }
        C770480U4d c770480U4d = (C770480U4d) obj;
        return this.LIZ == c770480U4d.LIZ && this.LIZIZ == c770480U4d.LIZIZ && Intrinsics.areEqual(this.LIZJ, c770480U4d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c770480U4d.LIZLLL) && this.LJ == c770480U4d.LJ && this.LJFF == c770480U4d.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupWindowConfig(triAnglePosition=");
        sb.append(this.LIZ);
        sb.append(", windowPosition=");
        sb.append(this.LIZIZ);
        sb.append(", guideIcon=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", autoDismissTime=");
        sb.append(this.LJ);
        sb.append(", delayShowTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C770480U4d(PublishThumbImagesGuidePopupWindow.TrianglePosition triAnglePosition, PublishThumbImagesGuidePopupWindow.WindowPosition windowPosition, String description, int i) {
        long j;
        description = (i & 8) != 0 ? "" : description;
        if ((i & 16) != 0) {
            j = PageSessionHandleDelay.DEFAULT;
        } else {
            j = 0;
        }
        long j2 = (i & 32) != 0 ? 1000L : 0L;
        Intrinsics.checkNotNullParameter(triAnglePosition, "triAnglePosition");
        Intrinsics.checkNotNullParameter(windowPosition, "windowPosition");
        Intrinsics.checkNotNullParameter(description, "description");
        this.LIZ = triAnglePosition;
        this.LIZIZ = windowPosition;
        this.LIZJ = null;
        this.LIZLLL = description;
        this.LJ = j;
        this.LJFF = j2;
    }
}
