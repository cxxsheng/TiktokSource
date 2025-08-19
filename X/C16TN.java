package X;

import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16TN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16TN {
    public final IPoiLynxKitDelegate LIZ;
    public final BaseDitoView<?> LIZIZ;
    public final LynxDitoModel LIZJ;
    public final DitoViewModel LIZLLL;
    public final long LJ;

    public C16TN(IPoiLynxKitDelegate iPoiLynxKitDelegate, BaseDitoView viewGroup, LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.LIZ = iPoiLynxKitDelegate;
        this.LIZIZ = viewGroup;
        this.LIZJ = lynxDitoModel;
        this.LIZLLL = ditoViewModel;
        this.LJ = jElapsedRealtime;
    }
}
