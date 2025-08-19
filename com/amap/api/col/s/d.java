package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.core.SuggestionCity;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class d<T> extends b<T, Object> {
    public int k;
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public List<SuggestionCity> f5157m;

    @Override // com.amap.api.col.s.df
    public final String h() {
        String str;
        T t2 = ((a) this).b;
        if (t2 instanceof BusLineQuery) {
            if (((BusLineQuery) t2).getCategory() == BusLineQuery.SearchType.BY_LINE_ID) {
                str = "lineid";
            } else if (((BusLineQuery) ((a) this).b).getCategory() == BusLineQuery.SearchType.BY_LINE_NAME) {
                str = "linename";
            } else {
                str = "";
            }
        } else {
            str = "stopname";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/bus/");
        sb.append(str);
        sb.append("?");
        return StringBuilderCache.release(sb);
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuilder sb = new StringBuilder("output=json");
        T t2 = ((a) this).b;
        if (t2 instanceof BusLineQuery) {
            BusLineQuery busLineQuery = (BusLineQuery) t2;
            if (!TextUtils.isEmpty(busLineQuery.getExtensions())) {
                sb.append("&extensions=");
                sb.append(busLineQuery.getExtensions());
            } else {
                sb.append("&extensions=base");
            }
            if (busLineQuery.getCategory() == BusLineQuery.SearchType.BY_LINE_ID) {
                sb.append("&id=");
                sb.append(b.b(((BusLineQuery) ((a) this).b).getQueryString()));
            } else {
                String city = busLineQuery.getCity();
                if (!q.g(city)) {
                    String strB = b.b(city);
                    sb.append("&city=");
                    sb.append(strB);
                }
                sb.append("&keywords=" + b.b(busLineQuery.getQueryString()));
                sb.append("&offset=" + busLineQuery.getPageSize());
                sb.append("&page=" + busLineQuery.getPageNumber());
            }
        } else {
            BusStationQuery busStationQuery = (BusStationQuery) t2;
            String city2 = busStationQuery.getCity();
            if (!q.g(city2)) {
                String strB2 = b.b(city2);
                sb.append("&city=");
                sb.append(strB2);
            }
            sb.append("&keywords=" + b.b(busStationQuery.getQueryString()));
            sb.append("&offset=" + busStationQuery.getPageSize());
            sb.append("&page=" + busStationQuery.getPageNumber());
        }
        sb.append("&key=" + bk.f(((a) this).e));
        return sb.toString();
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final Object a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
            if (jSONObjectOptJSONObject != null) {
                this.f5157m = q.a(jSONObjectOptJSONObject);
                this.l = q.b(jSONObjectOptJSONObject);
            }
            this.k = jSONObject.optInt("count");
            if (((a) this).b instanceof BusLineQuery) {
                return BusLineResult.createPagedResult((BusLineQuery) ((a) this).b, this.k, this.f5157m, this.l, q.f(jSONObject));
            }
            return BusStationResult.createPagedResult((BusStationQuery) ((a) this).b, this.k, this.f5157m, this.l, q.e(jSONObject));
        } catch (Exception e) {
            i.a(e, "BusSearchServerHandler", "paseJSON");
            return null;
        }
    }

    public d(Context context, T t2) {
        super(context, t2);
        this.l = new ArrayList();
        this.f5157m = new ArrayList();
    }
}
