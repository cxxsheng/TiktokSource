package X;

import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import com.bytedance.ies.ugc.aweme.fmp.PoiFmpWindowCallbackOptExp;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fmp.IFmpCallbackService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907590zdC {
    public static final int LIZIZ;
    public final FmpCalculator LIZ;

    static {
        Lazy lazy = FmpCalculator.LJJJJZ;
        LIZIZ = R.id.jar;
    }

    public final void LIZIZ() {
        this.LIZ.startMonitorFmp();
    }

    public final void LIZJ() {
        this.LIZ.stopMonitorFmp();
    }

    public final void LIZ(FmpCallback fmpCallback) {
        Intrinsics.checkNotNullParameter(fmpCallback, "fmpCallback");
        this.LIZ.setFmpCallback(fmpCallback);
    }

    public C1907590zdC(String page, View mLayout, Window window, long j, int i, float f, boolean z, DiffCalMode diffCalMode, boolean z2, int i2) {
        long j2;
        int i3;
        boolean z3 = z2;
        DiffCalMode calDiffMode = diffCalMode;
        float f2 = f;
        int i4 = i;
        boolean z4 = z;
        long jElapsedRealtime = (i2 & 8) != 0 ? SystemClock.elapsedRealtime() : j;
        i4 = (i2 & 16) != 0 ? 50 : i4;
        f2 = (i2 & 32) != 0 ? 1.0f : f2;
        if ((i2 & 64) != 0) {
            j2 = 8000;
        } else {
            j2 = 0;
        }
        z4 = (i2 & 128) != 0 ? false : z4;
        if ((i2 & 256) != 0) {
            i3 = 800;
        } else {
            i3 = 0;
        }
        calDiffMode = (i2 & 512) != 0 ? DiffCalMode.CLOSE : calDiffMode;
        z3 = (i2 & 1024) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(mLayout, "mLayout");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(calDiffMode, "calDiffMode");
        FmpCalculator fmpCalculator = new FmpCalculator(page, mLayout, window, jElapsedRealtime, i4, f2, j2, z4, i3, z3, calDiffMode, ((Boolean) PoiFmpWindowCallbackOptExp.LIZ.getValue()).booleanValue());
        final Set services = ServiceManager.get().getServices(IFmpCallbackService.class);
        fmpCalculator.LJJIII = new InterfaceC1907670zdK() { // from class: X.0zdE
            @Override // X.InterfaceC1907670zdK
            public final void onFmpFinish(Window window2, String page2) {
                Intrinsics.checkNotNullParameter(window2, "window");
                Intrinsics.checkNotNullParameter(page2, "page");
                Set<IFmpCallbackService> set = services;
                Intrinsics.checkNotNull(set);
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((IFmpCallbackService) it.next()).onFmpFinish(window2, page2);
                }
            }

            @Override // X.InterfaceC1907670zdK
            public final void onFmpStart(Window window2, String page2) {
                Intrinsics.checkNotNullParameter(window2, "window");
                Intrinsics.checkNotNullParameter(page2, "page");
                Set<IFmpCallbackService> set = services;
                Intrinsics.checkNotNull(set);
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((IFmpCallbackService) it.next()).onFmpStart(window2, page2);
                }
            }
        };
        this.LIZ = fmpCalculator;
    }
}
