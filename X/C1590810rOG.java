package X;

import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;

/* renamed from: X.0rOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590810rOG {
    public static final void LIZ(AbstractC1589960rMt abstractC1589960rMt, int i) {
        DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV2;
        if ((abstractC1589960rMt instanceof DynamicSpeedMessageUpdaterV2) && (dynamicSpeedMessageUpdaterV2 = (DynamicSpeedMessageUpdaterV2) abstractC1589960rMt) != null) {
            dynamicSpeedMessageUpdaterV2.LJIJI = (int) Math.ceil(i / Math.max(dynamicSpeedMessageUpdaterV2.LJIILIIL.LIZJ(), 1));
            if (!dynamicSpeedMessageUpdaterV2.LJIILIIL.LIZ()) {
                dynamicSpeedMessageUpdaterV2.LJIJI = 0;
            }
        }
    }
}
