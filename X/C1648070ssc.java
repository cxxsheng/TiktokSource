package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ssc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648070ssc extends GiftStateMachineConfig.Event {
    public final C1647950ssQ LIZIZ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "SyncListSuccess";
    }

    public C1648070ssc(C1647950ssQ GiftData) {
        Intrinsics.checkNotNullParameter(GiftData, "GiftData");
        this.LIZIZ = GiftData;
    }
}
