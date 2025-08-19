package X;

import Y.AObjectS286S0100000_16;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706090Rg4 {
    public final FragmentActivity LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final InterfaceC692890Qzs LIZJ;
    public final C706280RgN LIZLLL;
    public long LJ;
    public final AtomicBoolean LJFF;
    public long LJI;
    public final AObjectS286S0100000_16 LJII;

    public final void LIZ() {
        if (this.LJFF.compareAndSet(true, false)) {
            this.LIZJ.Xq().LIZ(this.LJII);
            this.LIZJ.a81(new C0R50("RecordController"));
        }
    }

    public C706090Rg4(DynamicVideoRecordActivity activity, InterfaceC687550QrG cameraApi, InterfaceC692890Qzs recordControlApi, C706280RgN bulletViewProvider, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(bulletViewProvider, "bulletViewProvider");
        this.LIZ = activity;
        this.LIZIZ = cameraApi;
        this.LIZJ = recordControlApi;
        this.LIZLLL = bulletViewProvider;
        this.LJFF = new AtomicBoolean(false);
        this.LJII = new AObjectS286S0100000_16(this, 585);
        if (z) {
            recordControlApi.AC0().observe(activity, new AObjectS286S0100000_16(this, 584));
        }
    }
}
