package X;

import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.window.shop.home.WindowMonitor;
import com.bytedance.android.window.shop.home.presenter.ECWindowLinkageHeaderLivePresenter;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Nok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609550Nok implements InterfaceC610060NpZ {
    public boolean LIZ;
    public final /* synthetic */ ECWindowLinkageHeaderLivePresenter LIZIZ;

    @Override // X.InterfaceC610060NpZ
    public final void LIZ() {
        SimpleDraweeView simpleDraweeView = this.LIZIZ.j;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
    }

    @Override // X.InterfaceC610060NpZ
    public final void onPlayComplete() {
        SimpleDraweeView simpleDraweeView = this.LIZIZ.j;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
    }

    @Override // X.InterfaceC610060NpZ
    public final void onStopped() {
        SimpleDraweeView simpleDraweeView = this.LIZIZ.j;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
    }

    @Override // X.InterfaceC610060NpZ
    public final void LIZJ() {
        SimpleDraweeView simpleDraweeView = this.LIZIZ.j;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        MonitorScenes monitorScenes = MonitorScenes.EC_STORE_LIVE_FAIL_MONITOR;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("store_type", "window");
        commerceMonitorManager.createAndReportMonitor(monitorScenes, null, linkedHashMap, null);
    }

    @Override // X.InterfaceC610060NpZ
    public final void onFirstFrame() {
        SimpleDraweeView simpleDraweeView = this.LIZIZ.j;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(8);
        if (!this.LIZIZ.a0().i.isFirstFrameReported()) {
            this.LIZIZ.a0().i.setFirstFrameReported(true);
            WindowMonitor monitor = this.LIZIZ.a0().i.getMonitor();
            if (monitor != null) {
                monitor.stopFirstFrameTimeMonitor();
            }
            C609560Nol c609560NolLIZ = C609960NpP.LIZ(this.LIZIZ.a0().i.getLifecycleMonitorId());
            if (c609560NolLIZ != null) {
                c609560NolLIZ.LJIIZILJ(this.LIZIZ.a0().i);
            }
        }
    }

    public C609550Nok(ECWindowLinkageHeaderLivePresenter eCWindowLinkageHeaderLivePresenter) {
        this.LIZIZ = eCWindowLinkageHeaderLivePresenter;
    }

    @Override // X.InterfaceC610060NpZ
    public final void LIZIZ(boolean z) {
        if (!this.LIZ) {
            if (!Intrinsics.areEqual(this.LIZIZ.a0().u.getValue(), Boolean.valueOf(z))) {
                this.LIZIZ.a0().u.setValue(Boolean.valueOf(z));
            }
            this.LIZ = true;
        }
    }

    @Override // X.InterfaceC610060NpZ
    public final void LIZLLL(boolean z) throws JSONException {
        if (z) {
            this.LIZIZ.q0();
            SimpleDraweeView simpleDraweeView = this.LIZIZ.j;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView = null;
            }
            simpleDraweeView.setVisibility(0);
        }
        if (Intrinsics.areEqual(this.LIZIZ.a0().u.getValue(), Boolean.valueOf(z))) {
            this.LIZIZ.a0().u.setValue(Boolean.valueOf(!z));
        }
    }
}
