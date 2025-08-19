package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ssY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648030ssY extends GiftStateMachineConfig.Event {
    public final List<? extends C1648220ssr> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "SyncPropSuccess";
    }

    public C1648030ssY(List propPanel) {
        Intrinsics.checkNotNullParameter(propPanel, "propPanel");
        this.LIZIZ = propPanel;
        this.LIZJ = false;
        this.LIZLLL = true;
    }
}
