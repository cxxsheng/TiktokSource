package X;

import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;

/* renamed from: X.09IM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IM {
    public static EntBannerItemType LIZ(Integer num) {
        if (num == null) {
            return EntBannerItemType.UNKNOWN;
        }
        EntBannerItemType entBannerItemType = EntBannerItemType.map.get(num);
        if (entBannerItemType != null) {
            return entBannerItemType;
        }
        return EntBannerItemType.UNKNOWN;
    }
}
