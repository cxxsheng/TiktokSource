package X;

import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ss5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647740ss5 extends GiftStateMachineConfig.Event {
    public final LocateGiftInfo LIZIZ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "LocateGift";
    }

    public C1647740ss5(LocateGiftInfo locateGiftInfo) {
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        this.LIZIZ = locateGiftInfo;
    }
}
