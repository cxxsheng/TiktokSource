package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.col.s.ae;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class o extends b<GeocodeQuery, ArrayList<GeocodeAddress>> {
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/geocode/geo?");
        return StringBuilderCache.release(sb);
    }

    @Override // com.amap.api.col.s.a
    public final ae.b d() {
        ae.b bVar = new ae.b();
        new StringBuilder();
        bVar.a = O.C(h(), a_(), "language=", ServiceSettings.getInstance().getLanguage());
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("output=json&address=");
        stringBuffer.append(b.b(((GeocodeQuery) ((a) this).b).getLocationName()));
        String city = ((GeocodeQuery) ((a) this).b).getCity();
        if (!q.g(city)) {
            String strB = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strB);
        }
        if (!q.g(((GeocodeQuery) ((a) this).b).getCountry())) {
            stringBuffer.append("&country=");
            stringBuffer.append(b.b(((GeocodeQuery) ((a) this).b).getCountry()));
        }
        stringBuffer.append(O.C("&key=", bk.f(((a) this).e)));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return c(str);
    }

    public static ArrayList<GeocodeAddress> c(String str) {
        JSONObject jSONObject;
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            i.a(e, "GeocodingHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            i.a(e2, "GeocodingHandler", "paseJSONException");
            return arrayList;
        }
        if (!jSONObject.has("count")) {
            return arrayList;
        }
        if (JSONObjectProtectorUtils.getInt(jSONObject, "count") > 0) {
            arrayList = q.g(jSONObject);
            return arrayList;
        }
        return arrayList;
    }

    public o(Context context, GeocodeQuery geocodeQuery) {
        super(context, geocodeQuery);
    }
}
