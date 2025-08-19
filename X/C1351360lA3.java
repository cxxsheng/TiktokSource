package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lA3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351360lA3 extends C0LOB implements InterfaceC551290Lcy, InterfaceC551280Lcx {
    public final C1351390lA6 b = new C1289640jYV() { // from class: X.0lA6
        public int LIZ;

        @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
        public final void onStart(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZ = this.LIZIZ.LJIILL().Iw().LJIJJLI();
            C1289590jYQ.LIZ(type, -1, this.LIZ, this.LIZIZ.LJIILL().Iw().LJIJJ());
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("detail_page");
            if (fpsMonitorLIZ != null) {
                fpsMonitorLIZ.putExtra("video_scene", C549580LaD.LIZ(this.LIZIZ.LJIILL()));
            }
        }

        @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
        public final void onStop(String type) {
            int i;
            Intrinsics.checkNotNullParameter(type, "type");
            int iLJIJJLI = this.LIZIZ.LJIILL().Iw().LJIJJLI();
            C1289590jYQ.LIZ(type, 0, iLJIJJLI, this.LIZIZ.LJIILL().R90().getAdapter().getItem(iLJIJJLI));
            if (iLJIJJLI > this.LIZ) {
                i = iLJIJJLI + 1;
            } else {
                i = iLJIJJLI - 1;
            }
            C1289590jYQ.LIZ(type, 1, i, this.LIZIZ.LJIILL().R90().getAdapter().getItem(i));
        }
    };

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            C20123413hl.LJIIIZ(System.currentTimeMillis(), C549580LaD.LIZ(LJIILL()), "detail_activity_start_end");
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            C20123413hl.LJIIIZ(System.currentTimeMillis(), C549580LaD.LIZ(LJIILL()), "detail_activity_resume_end");
            int iHashCode = LJIILL().getActivity().hashCode();
            String strLIZ = C549580LaD.LIZ(LJIILL());
            if (iHashCode == C1289590jYQ.LJIILLIIL && C1289590jYQ.LJIIZILJ) {
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("activity_switch");
                if (fpsMonitorLIZ != null) {
                    fpsMonitorLIZ.LIZ(strLIZ, "to_event_type");
                }
            }
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            C20123413hl.LJIIIZ(System.currentTimeMillis(), C549580LaD.LIZ(LJIILL()), "detail_activity_create_end");
            Intent intent = LJIILL().getActivity().getIntent();
            boolean z = false;
            if (intent != null && intent.getBooleanExtra("is_detail_rebuild", false)) {
                z = true;
            }
            C550440Lbb.LIZ(z, LJIILL().LJJIL(), "", "", "");
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FpsMonitorFactory.Companion.create("detail_page").setMonitorListener(this.b).LJIIIZ(new C1351300l9x(LJIILL().R90())).LIZIZ(LJIILL().kV().LJIL());
        int i = C1289590jYQ.LIZIZ;
        FpsMonitorFactory.LIZ("transition_detail").LJII(2000L);
    }
}
