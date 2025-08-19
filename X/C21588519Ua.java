package X;

import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588519Ua {
    public final C21588719Uc LIZ;

    public final void LIZ(Interpolator toDownInterpolator) {
        Intrinsics.checkNotNullParameter(toDownInterpolator, "toDownInterpolator");
        C21588719Uc c21588719Uc = this.LIZ;
        c21588719Uc.getClass();
        c21588719Uc.LJIILIIL = toDownInterpolator;
    }

    public final void LIZIZ(Interpolator toUpInterpolator) {
        Intrinsics.checkNotNullParameter(toUpInterpolator, "toUpInterpolator");
        C21588719Uc c21588719Uc = this.LIZ;
        c21588719Uc.getClass();
        c21588719Uc.LJIIL = toUpInterpolator;
    }

    public final void LIZJ(VideoScaleType videoScalePosition) {
        Intrinsics.checkNotNullParameter(videoScalePosition, "videoScalePosition");
        C21588719Uc c21588719Uc = this.LIZ;
        c21588719Uc.getClass();
        c21588719Uc.LJIILLIIL = videoScalePosition;
    }

    public C21588519Ua(float f, float f2, PanelType byPanelType) {
        Intrinsics.checkNotNullParameter(byPanelType, "byPanelType");
        this.LIZ = new C21588719Uc(f, f2, byPanelType);
    }
}
