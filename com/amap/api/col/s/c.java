package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class c extends b<RouteSearch.BusRouteQuery, BusRouteResult> {
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/direction/transit/integrated?");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(bk.f(((a) this).e));
        stringBuffer.append("&origin=");
        stringBuffer.append(i.a(((RouteSearch.BusRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(i.a(((RouteSearch.BusRouteQuery) ((a) this).b).getFromAndTo().getTo()));
        String city = ((RouteSearch.BusRouteQuery) ((a) this).b).getCity();
        if (!q.g(city)) {
            city = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(city);
        }
        if (!q.g(((RouteSearch.BusRouteQuery) ((a) this).b).getCity())) {
            String strB = b.b(city);
            stringBuffer.append("&cityd=");
            stringBuffer.append(strB);
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((RouteSearch.BusRouteQuery) ((a) this).b).getMode());
        stringBuffer.append(StringBuilderCache.release(sb));
        stringBuffer.append("&nightflag=");
        stringBuffer.append(((RouteSearch.BusRouteQuery) ((a) this).b).getNightFlag());
        if (!TextUtils.isEmpty(((RouteSearch.BusRouteQuery) ((a) this).b).getExtensions())) {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.BusRouteQuery) ((a) this).b).getExtensions());
        } else {
            stringBuffer.append("&extensions=base");
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    public static BusRouteResult c(String str) {
        return q.a(str);
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return c(str);
    }

    public c(Context context, RouteSearch.BusRouteQuery busRouteQuery) {
        super(context, busRouteQuery);
    }
}
