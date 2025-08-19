package X;

import android.animation.TimeInterpolator;
import android.view.View;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciTransitionController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SM2, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SM2 {
    public View LIZ;
    public View LIZIZ;
    public long LIZJ;
    public TimeInterpolator LIZLLL;

    public final DavinciTransitionController LIZ() {
        View view = this.LIZ;
        Intrinsics.checkNotNull(view);
        long j = this.LIZJ;
        View view2 = this.LIZIZ;
        Intrinsics.checkNotNull(view2);
        return new DavinciTransitionController(view, j, view2, this.LIZLLL);
    }
}
