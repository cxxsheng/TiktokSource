package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0su7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649000su7 extends GiftStateMachineConfig.Event {
    public final AbsPanel<?> LIZIZ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "ComboFinish";
    }

    public C1649000su7(AbsPanel<?> panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZIZ = panel;
    }
}
