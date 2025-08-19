package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.utility.ServiceManager;
import java.lang.ref.WeakReference;

/* renamed from: X.0BUV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BUV extends C0BUW {
    public C1454360nqB b;

    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0BUW
    public final void Ig() {
        C1454360nqB c1454360nqB = this.b;
        if (c1454360nqB != null) {
            c1454360nqB.LIZIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C1453030no2 c1453030no2;
        C04YA c04ya;
        View view;
        C04YA c04ya2;
        super.onCreate();
        View view2 = this.contentView;
        C308730Bwi c308730Bwi = C308730Bwi.a;
        c308730Bwi.getClass();
        if (view2 != null) {
            C308730Bwi.b = new WeakReference<>(view2);
        }
        C2359291HGy.LIZLLL().addSendLogFilter(C308730Bwi.class, c308730Bwi);
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).onEnterRoom(this.context);
        C1453030no2 c1453030no22 = this.a;
        FragmentActivity activity = null;
        if (c1453030no22 != null && (c04ya2 = c1453030no22.a) != null) {
            activity = c04ya2.getActivity();
        }
        if (activity == null) {
            return;
        }
        new C280640AsV(activity);
        C1454360nqB c1454360nqBLIZ = C275130Ajc.LIZ();
        if (c1454360nqBLIZ != null) {
            this.b = c1454360nqBLIZ;
            c1454360nqBLIZ.LIZ(activity);
        }
        if (C273420Agr.LIZ.getValue().booleanValue() && (c1453030no2 = this.a) != null && (c04ya = c1453030no2.a) != null && (view = c04ya.getView()) != null) {
            C1614630s0g.LIZ(view.getRootView());
        }
    }
}
