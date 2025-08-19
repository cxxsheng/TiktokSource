package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherLive;
import com.amap.api.services.weather.WeatherSearchQuery;

/* loaded from: classes41.dex */
public final class as extends at<WeatherSearchQuery, LocalWeatherLive> {
    public LocalWeatherLive k;

    @Override // com.amap.api.col.s.at, com.amap.api.col.s.df
    public final /* bridge */ /* synthetic */ String h() {
        return super.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("output=json");
        String city = ((WeatherSearchQuery) ((a) this).b).getCity();
        if (!q.g(city)) {
            String strB = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strB);
        }
        stringBuffer.append("&extensions=base");
        stringBuffer.append(O.C("&key=", bk.f(((a) this).e)));
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LocalWeatherLive a(String str) throws AMapException {
        LocalWeatherLive localWeatherLiveE = q.e(str);
        this.k = localWeatherLiveE;
        return localWeatherLiveE;
    }

    public as(Context context, WeatherSearchQuery weatherSearchQuery) {
        super(context, weatherSearchQuery);
        this.k = new LocalWeatherLive();
    }
}
