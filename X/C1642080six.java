package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;

/* renamed from: X.0six, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642080six {
    public static final IGift LIZ(IGift iGift) {
        String bannerScheme;
        if (iGift == null || (((bannerScheme = iGift.getBannerScheme()) != null && bannerScheme.length() != 0) || iGift.getType() != 12)) {
            return null;
        }
        return iGift;
    }

    public static final IGift LIZIZ(AbsPanel<?> absPanel) {
        Object obj;
        IGift iGift;
        if (absPanel != null) {
            obj = absPanel.LJII;
        } else {
            obj = null;
        }
        if (!(obj instanceof IGift) || (iGift = (IGift) obj) == null) {
            return null;
        }
        return LIZ(iGift);
    }
}
