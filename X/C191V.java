package X;

import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191V, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191V {
    public static final String LIZ(ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C215124190t.LIZ[type.ordinal()]) {
            case 1:
                return "landing_page";
            case 2:
                return "personal_page";
            case 3:
                return "ad_profile_page";
            case 4:
                return "live_page";
            case 5:
                return "goods_detail_page";
            case 6:
                return "other_app_page";
            case 7:
                return "chat_room";
            case 8:
                return "poi_page";
            case 9:
                return "sku_page";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
