package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0c7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003700c7J {
    public static NearbyCities.CityBean LIZ;

    public static NearbyCities.CityBean LIZ() {
        String str;
        NearbyCities.CityBean cityBean = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCityBean cityBean = ");
        sb.append(cityBean);
        sb.append("currentPositionName = ");
        if (cityBean == null) {
            str = "";
        } else {
            str = cityBean.currentPositionName;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NearbySameCityStore : ");
        sb2.append(strRelease);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
        return cityBean;
    }
}
