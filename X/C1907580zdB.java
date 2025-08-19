package X;

import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.locallife.biz.experiment.FmpWindowCallbackExperiment;
import com.bytedance.locallife.biz.fmp.FmpCallbackServiceForFps;
import com.bytedance.locallife.biz.fmp.IFmpCallbackService;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907580zdB {
    public static final int LIZIZ;
    public final FmpCalculator LIZ;

    static {
        Lazy lazy = FmpCalculator.LJJJJZ;
        LIZIZ = R.id.jar;
    }

    public final void LIZ() {
        this.LIZ.LJIJ();
    }

    public final void LIZJ() {
        this.LIZ.startMonitorFmp();
    }

    public final void LIZLLL() {
        this.LIZ.stopMonitorFmp();
    }

    public final void LIZIZ(FmpCallback fmpCallback) {
        Intrinsics.checkNotNullParameter(fmpCallback, "fmpCallback");
        this.LIZ.setFmpCallback(fmpCallback);
    }

    public C1907580zdB(String page, View mLayout, Window window, long j, float f, boolean z, DiffCalMode diffCalMode, boolean z2, int i) {
        int i2;
        long j2;
        int i3;
        boolean z3 = z2;
        DiffCalMode calDiffMode = diffCalMode;
        float f2 = f;
        boolean z4 = z;
        long jElapsedRealtime = (i & 8) != 0 ? SystemClock.elapsedRealtime() : j;
        if ((i & 16) != 0) {
            i2 = 50;
        } else {
            i2 = 0;
        }
        f2 = (i & 32) != 0 ? 1.0f : f2;
        if ((i & 64) != 0) {
            j2 = 8000;
        } else {
            j2 = 0;
        }
        z4 = (i & 128) != 0 ? false : z4;
        if ((i & 256) != 0) {
            i3 = 800;
        } else {
            i3 = 0;
        }
        calDiffMode = (i & 512) != 0 ? DiffCalMode.CLOSE : calDiffMode;
        z3 = (i & 1024) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(mLayout, "mLayout");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(calDiffMode, "calDiffMode");
        FmpCalculator fmpCalculator = new FmpCalculator(page, mLayout, window, jElapsedRealtime, i2, f2, j2, z4, i3, z3, calDiffMode, ((Boolean) FmpWindowCallbackExperiment.LIZ.getValue()).booleanValue());
        final List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new FmpCallbackServiceForFps());
        fmpCalculator.LJJIII = new InterfaceC1907670zdK() { // from class: X.0zdF
            @Override // X.InterfaceC1907670zdK
            public final void onFmpFinish(Window window2, String page2) {
                Intrinsics.checkNotNullParameter(window2, "window");
                Intrinsics.checkNotNullParameter(page2, "page");
                Iterator<T> it = listListOf.iterator();
                while (it.hasNext()) {
                    ((IFmpCallbackService) it.next()).onFmpFinish(window2, page2);
                }
            }

            @Override // X.InterfaceC1907670zdK
            public final void onFmpStart(Window window2, String page2) {
                Intrinsics.checkNotNullParameter(window2, "window");
                Intrinsics.checkNotNullParameter(page2, "page");
                Iterator<T> it = listListOf.iterator();
                while (it.hasNext()) {
                    ((IFmpCallbackService) it.next()).onFmpStart(window2, page2);
                }
            }
        };
        this.LIZ = fmpCalculator;
    }
}
