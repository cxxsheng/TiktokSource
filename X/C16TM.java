package X;

import android.os.SystemClock;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16TM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16TM {
    public final IPoiLynxKitDelegate LIZ;
    public final BaseDitoView<?> LIZIZ;
    public final LynxDitoModel LIZJ;
    public final DitoViewModel LIZLLL;
    public final long LJ;

    public C16TM(IPoiLynxKitDelegate iPoiLynxKitDelegate, BaseDitoView viewGroup, LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel) {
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
