package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0riJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1603240riJ extends LiveRecyclableWidget {
    public BarrageSetting a;
    public final InterfaceC1603220riH b;

    public void Kg(boolean z) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        RxBus.LIZJ().LIZ(new C1603280riN(this.a));
    }

    public void Jg(BarrageSetting barrageSetting) {
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        this.a = barrageSetting;
    }

    public AbstractC1603240riJ(BarrageSetting mBarrageSetting, InterfaceC1603220riH callback) {
        Intrinsics.checkNotNullParameter(mBarrageSetting, "mBarrageSetting");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = mBarrageSetting;
        this.b = callback;
    }
}
