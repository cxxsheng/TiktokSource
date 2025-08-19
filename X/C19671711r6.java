package X;

import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import com.bytedance.android.gamecp.business.monitor.GameDetailFmpConfig;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.host_api.service.FmpCalculator;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11r6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19671711r6 extends WidgetEffect {
    public final String d;
    public final Window e;

    @Override // X.InterfaceC19675411rh
    public final void LIZ(final InterfaceC19618211iT action) {
        C19672111rA c19672111rA;
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        if ((action instanceof C19672111rA) && (str = (c19672111rA = (C19672111rA) action).LIZ) != null && str.length() != 0 && c19672111rA.LIZIZ != null && this.e != null) {
            List<String> list = GameDetailFmpConfig.LIZ;
            String str2 = c19672111rA.LIZ;
            if (GameDetailFmpConfig.LIZ() && str2 != null && str2.length() != 0 && !GameDetailFmpConfig.LIZJ.contains(str2)) {
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                FMPMonitorTracker.LJIILJJIL(this.d, c19672111rA.LIZ);
                C19611311hM.LIZ(new FmpCalculator(this.d, "game_detail", c19672111rA.LIZIZ, this.e, new FmpCalculator.FmpCallback() { // from class: X.11r7
                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final boolean canStartCalculate() {
                        return FmpCalculator.FmpCallback.DefaultImpls.canStartCalculate(this);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final boolean isViewValid(View view) {
                        return FmpCalculator.FmpCallback.DefaultImpls.isViewValid(this, view);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final void onFmpResult(FmpCalculator.FmpCallback.Type type, long j, long j2, FmpCalculator.FmpCallback.Metrics metrics) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        C19671711r6 c19671711r6 = this.LIZ;
                        C19672111rA c19672111rA2 = (C19672111rA) action;
                        String str3 = c19672111rA2.LIZ;
                        C19670711qw c19670711qw = c19672111rA2.LIZJ;
                        c19671711r6.getClass();
                        FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
                        FMPMonitorTracker.LIZIZ(c19671711r6.d, str3, "module_create_props_duration", String.valueOf(c19670711qw.LIZ), false, 48);
                        FMPMonitorTracker.LIZIZ(c19671711r6.d, str3, "module_create_widget_duration", String.valueOf(c19670711qw.LIZIZ), false, 48);
                        FMPMonitorTracker.LIZIZ(c19671711r6.d, str3, "module_inflate_duration", String.valueOf(c19670711qw.LIZJ), false, 48);
                        FMPMonitorTracker.LIZIZ(c19671711r6.d, str3, "module_mount_duration", String.valueOf(c19670711qw.LIZLLL), false, 48);
                        FMPMonitorTracker.LIZIZ(c19671711r6.d, str3, "module_update_duration", String.valueOf(c19670711qw.LJ), false, 48);
                        FMPMonitorTracker.LJIILIIL(j, this.LIZ.d, ((C19672111rA) action).LIZ, String.valueOf(type.name()));
                    }

                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                        FmpCalculator.FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                    }
                }, 0L, 0, 0.0f, 0L, false, 0, false, 2016, null));
            }
            String str3 = c19672111rA.LIZ;
            if (GameDetailFmpConfig.LIZ() && str3 != null && str3.length() != 0 && GameDetailFmpConfig.LIZLLL.contains(str3)) {
                FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
                final String trackId = this.d;
                final String str4 = c19672111rA.LIZ;
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                Intrinsics.checkNotNullParameter(trackId, "trackId");
                if (FMPMonitorTracker.LIZLLL()) {
                    FMPMonitorTracker.LJ().post(new Runnable() { // from class: X.11zH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FMPMonitorTracker fMPMonitorTracker3 = FMPMonitorTracker.LIZ;
                            C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId, str4);
                            if (c19721611z9LJFF == null) {
                                return;
                            }
                            c19721611z9LJFF.LJIIJJI = true;
                            c19721611z9LJFF.LJII.put("fmp_v2_render_begin", String.valueOf(jElapsedRealtime - c19721611z9LJFF.LIZLLL));
                        }
                    });
                }
                C19611311hM.LIZ(new FmpCalculator(this.d, "game_detail", c19672111rA.LIZIZ, this.e, new FmpCalculator.FmpCallback() { // from class: X.11r8
                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final boolean canStartCalculate() {
                        return FmpCalculator.FmpCallback.DefaultImpls.canStartCalculate(this);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final boolean isViewValid(View view) {
                        return FmpCalculator.FmpCallback.DefaultImpls.isViewValid(this, view);
                    }

                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final void onFmpResult(FmpCalculator.FmpCallback.Type type, final long j, long j2, FmpCalculator.FmpCallback.Metrics metrics) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        FMPMonitorTracker fMPMonitorTracker3 = FMPMonitorTracker.LIZ;
                        final String trackId2 = this.LIZ.d;
                        final String str5 = ((C19672111rA) action).LIZ;
                        final String strValueOf = String.valueOf(type.name());
                        Intrinsics.checkNotNullParameter(trackId2, "trackId");
                        if (FMPMonitorTracker.LIZLLL()) {
                            FMPMonitorTracker.LJ().post(new Runnable() { // from class: X.11zB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws NumberFormatException {
                                    long j3;
                                    FMPMonitorTracker fMPMonitorTracker4 = FMPMonitorTracker.LIZ;
                                    C19721611z9 c19721611z9LJFF = FMPMonitorTracker.LJFF(trackId2, str5);
                                    if (c19721611z9LJFF == null) {
                                        return;
                                    }
                                    c19721611z9LJFF.LJIIL = true;
                                    c19721611z9LJFF.LJII.put("fmp_v2_render_duration", String.valueOf(j));
                                    String str6 = c19721611z9LJFF.LJII.get("fmp_v2_render_begin");
                                    if (str6 != null) {
                                        j3 = Long.parseLong(str6);
                                    } else {
                                        j3 = 0;
                                    }
                                    long j4 = j + j3;
                                    c19721611z9LJFF.LJII.put("fmp_v2_time", String.valueOf(j4));
                                    c19721611z9LJFF.LJII.put("fmp_v2_result_type", String.valueOf(strValueOf));
                                    FMPMonitorTracker.LJIIZILJ(trackId2, str5, c19721611z9LJFF, j4);
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.android.gamecp.host_api.service.FmpCalculator.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                        FmpCalculator.FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                    }
                }, 0L, 0, 0.0f, 0L, false, 0, true, 2016, null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19671711r6(Store store, String fmpTrackId, Window window) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(fmpTrackId, "fmpTrackId");
        this.d = fmpTrackId;
        this.e = window;
    }
}
