package X;

import com.bytedance.android.livesdk.gift.platform.business.effect.widget.VideoGiftWidgetV2;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher.GiftMsgConsumeDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639650sf2 {
    public static GiftMsgConsumeDispatcher LIZ() {
        GiftMsgConsumeDispatcher giftMsgConsumeDispatcher = VideoGiftWidgetV2.Q;
        if (giftMsgConsumeDispatcher.b == null) {
            C1640170sfs giftManager = VideoGiftWidgetV2.P;
            giftMsgConsumeDispatcher.getClass();
            Intrinsics.checkNotNullParameter(giftManager, "giftManager");
            giftMsgConsumeDispatcher.b = giftManager;
            giftManager.LJIIIZ(giftMsgConsumeDispatcher, 3);
        }
        return giftMsgConsumeDispatcher;
    }
}
