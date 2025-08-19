package X;

import android.view.animation.Animation;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.SetVideoScalingMethodSettings;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588719Uc {
    public static final /* synthetic */ int LJIJJ = 0;
    public float LIZ;
    public float LIZIZ;
    public PanelType LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public float LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public Interpolator LJIIL;
    public Interpolator LJIILIIL;
    public Animation.AnimationListener LJIILJJIL;
    public Animation.AnimationListener LJIILL;
    public VideoScaleType LJIILLIIL;
    public Aweme LJIIZILJ;
    public C19VW LJIJ;
    public C21590519Uu LJIJI;

    public final void LIZ(PanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "<set-?>");
        this.LIZJ = panelType;
    }

    public C21588719Uc(float f, float f2, PanelType byPanelType) {
        Intrinsics.checkNotNullParameter(byPanelType, "byPanelType");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = byPanelType;
        this.LJ = true;
        this.LJII = ((Boolean) SetVideoScalingMethodSettings.LIZ.getValue()).booleanValue();
        this.LJIIJ = 300L;
        this.LJIIJJI = 300L;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIIL = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        this.LJIILIIL = interpolatorCreate2;
        this.LJIILLIIL = VideoScaleType.CENTER;
        int i = 0;
        this.LJIJ = new C19VW(i);
        this.LJIJI = new C21590519Uu(i);
    }
}
