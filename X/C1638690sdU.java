package X;

import com.bytedance.android.livesdk.gift.platform.business.tray2.GiftTrayMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638690sdU {
    public static GiftTrayMessageManager LIZ() {
        if (GiftTrayMessageManager.r == null) {
            synchronized (GiftTrayMessageManager.class) {
                if (GiftTrayMessageManager.r == null) {
                    GiftTrayMessageManager.r = new GiftTrayMessageManager();
                }
            }
        }
        GiftTrayMessageManager giftTrayMessageManager = GiftTrayMessageManager.r;
        Intrinsics.checkNotNull(giftTrayMessageManager);
        return giftTrayMessageManager;
    }
}
