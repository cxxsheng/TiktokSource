package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.180Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C180Y extends GiftStateMachineConfig.Event {
    public final AbsPanel<?> LIZIZ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "TriggerGroup";
    }

    public C180Y(AbsPanel<?> panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZIZ = panel;
    }
}
