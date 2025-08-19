package com.amap.api.col.s;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.s.ae;
import com.amap.api.col.s.ag;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ai extends b<RegeocodeQuery, RegeocodeAddress> {
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return a(true);
    }

    public static ag j() {
        af afVarA = ae.a().a("regeo");
        if (afVarA == null) {
            return null;
        }
        return (ag) afVarA;
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/geocode/regeo?");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.a
    public final ae.b d() {
        double dA;
        ag agVarJ = j();
        if (agVarJ != null) {
            dA = agVarJ.a();
        } else {
            dA = 0.0d;
        }
        ae.b bVar = new ae.b();
        new StringBuilder();
        bVar.a = O.C(h(), a(false), "language=", ServiceSettings.getInstance().getLanguage());
        T t2 = ((a) this).b;
        if (t2 != 0 && ((RegeocodeQuery) t2).getPoint() != null) {
            bVar.b = new ag.a(((RegeocodeQuery) ((a) this).b).getPoint().getLatitude(), ((RegeocodeQuery) ((a) this).b).getPoint().getLongitude(), dA);
        }
        return bVar;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return c(str);
    }

    public static RegeocodeAddress c(String str) {
        JSONObject jSONObjectOptJSONObject;
        RegeocodeAddress regeocodeAddress = new RegeocodeAddress();
        try {
            jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
        } catch (JSONException e) {
            i.a(e, "ReverseGeocodingHandler", "paseJSON");
        }
        if (jSONObjectOptJSONObject == null) {
            return regeocodeAddress;
        }
        regeocodeAddress.setFormatAddress(q.a(jSONObjectOptJSONObject, "formatted_address"));
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
        if (jSONObjectOptJSONObject2 != null) {
            q.a(jSONObjectOptJSONObject2, regeocodeAddress);
        }
        regeocodeAddress.setPois(q.c(jSONObjectOptJSONObject));
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("roads");
        if (jSONArrayOptJSONArray != null) {
            q.b(jSONArrayOptJSONArray, regeocodeAddress);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("roadinters");
        if (jSONArrayOptJSONArray2 != null) {
            q.a(jSONArrayOptJSONArray2, regeocodeAddress);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("aois");
        if (jSONArrayOptJSONArray3 != null) {
            q.c(jSONArrayOptJSONArray3, regeocodeAddress);
            return regeocodeAddress;
        }
        return regeocodeAddress;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        StringBuilder sb = new StringBuilder("output=json&location=");
        if (z) {
            sb.append(i.a(((RegeocodeQuery) ((a) this).b).getPoint().getLongitude()));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(i.a(((RegeocodeQuery) ((a) this).b).getPoint().getLatitude()));
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((a) this).b).getPoiType())) {
            sb.append("&poitype=");
            sb.append(((RegeocodeQuery) ((a) this).b).getPoiType());
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((a) this).b).getMode())) {
            sb.append("&mode=");
            sb.append(((RegeocodeQuery) ((a) this).b).getMode());
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((a) this).b).getExtensions())) {
            sb.append("&extensions=");
            sb.append(((RegeocodeQuery) ((a) this).b).getExtensions());
        } else {
            sb.append("&extensions=base");
        }
        sb.append("&radius=");
        sb.append((int) ((RegeocodeQuery) ((a) this).b).getRadius());
        sb.append("&coordsys=");
        sb.append(((RegeocodeQuery) ((a) this).b).getLatLonType());
        sb.append("&key=");
        sb.append(bk.f(((a) this).e));
        return sb.toString();
    }

    public ai(Context context, RegeocodeQuery regeocodeQuery) {
        super(context, regeocodeQuery);
    }
}
