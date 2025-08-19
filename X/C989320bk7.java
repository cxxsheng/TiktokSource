package X;

import com.bytedance.locallife.aweme.groupon.event.CityDataSource;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989320bk7 {
    public final NearbyCities.CityBean LIZ;
    public final NearbyPageType LIZIZ;

    public C989320bk7(NearbyCities.CityBean city, NearbyPageType pageType) {
        CityDataSource cityDataSource = CityDataSource.FEED_DATA;
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = city;
        this.LIZIZ = pageType;
    }
}
