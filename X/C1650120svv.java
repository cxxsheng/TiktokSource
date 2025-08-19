package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650120svv extends GiftStateMachineConfig.Event {
    public final AbsPanel<?> LIZIZ;
    public final AbsPanel.GiftPanelSelectType LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "SelectGift";
    }

    public C1650120svv(AbsPanel<?> panel, AbsPanel.GiftPanelSelectType selectType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        this.LIZIZ = panel;
        this.LIZJ = selectType;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
