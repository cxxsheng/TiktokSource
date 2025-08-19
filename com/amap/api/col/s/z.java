package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.col.s.ae;
import com.amap.api.col.s.ag;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class z extends x<ac, PoiResult> {
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public List<String> f5163m;
    public List<SuggestionCity> n;

    public static String b(boolean z) {
        return z ? "distance" : "weight";
    }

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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.a
    public final ae.b d() {
        double dA;
        ae.b bVar = new ae.b();
        if (this.l) {
            ag agVarJ = j();
            if (agVarJ != null) {
                dA = agVarJ.a();
            } else {
                dA = 0.0d;
            }
            new StringBuilder();
            bVar.a = O.C(h(), a(false), "language=", ServiceSettings.getInstance().getLanguage());
            if (((ac) ((a) this).b).b.getShape().equals("Bound")) {
                bVar.b = new ag.a(i.a(((ac) ((a) this).b).b.getCenter().getLatitude()), i.a(((ac) ((a) this).b).b.getCenter().getLongitude()), dA);
            }
            return bVar;
        }
        new StringBuilder();
        bVar.a = O.C(h(), a_(), "language=", ServiceSettings.getInstance().getLanguage());
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/place");
        String strRelease = StringBuilderCache.release(sb);
        T t2 = ((a) this).b;
        if (((ac) t2).b == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("/text?");
            return StringBuilderCache.release(sb2);
        }
        if (((ac) t2).b.getShape().equals("Bound")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("/around?");
            String strRelease2 = StringBuilderCache.release(sb3);
            this.l = true;
            return strRelease2;
        }
        if (!((ac) ((a) this).b).b.getShape().equals("Rectangle") && !((ac) ((a) this).b).b.getShape().equals("Polygon")) {
            return strRelease;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("/polygon?");
        return StringBuilderCache.release(sb4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public PoiResult a(String str) {
        JSONObject jSONObject;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (str == null) {
            T t2 = ((a) this).b;
            return PoiResult.createPagedResult(((ac) t2).a, ((ac) t2).b, this.f5163m, this.n, ((ac) t2).a.getPageSize(), this.k, arrayList);
        }
        try {
            jSONObject = new JSONObject(str);
            this.k = jSONObject.optInt("count");
            arrayList = q.c(jSONObject);
        } catch (JSONException e) {
            i.a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            i.a(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        if (!jSONObject.has("suggestion")) {
            T t3 = ((a) this).b;
            return PoiResult.createPagedResult(((ac) t3).a, ((ac) t3).b, this.f5163m, this.n, ((ac) t3).a.getPageSize(), this.k, arrayList);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
        if (jSONObjectOptJSONObject == null) {
            T t4 = ((a) this).b;
            return PoiResult.createPagedResult(((ac) t4).a, ((ac) t4).b, this.f5163m, this.n, ((ac) t4).a.getPageSize(), this.k, arrayList);
        }
        this.n = q.a(jSONObjectOptJSONObject);
        this.f5163m = q.b(jSONObjectOptJSONObject);
        T t5 = ((a) this).b;
        return PoiResult.createPagedResult(((ac) t5).a, ((ac) t5).b, this.f5163m, this.n, ((ac) t5).a.getPageSize(), this.k, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        List<LatLonPoint> polyGonList;
        StringBuilder sb = new StringBuilder("output=json");
        T t2 = ((a) this).b;
        if (((ac) t2).b != null) {
            if (((ac) t2).b.getShape().equals("Bound")) {
                if (z) {
                    double dA = i.a(((ac) ((a) this).b).b.getCenter().getLongitude());
                    double dA2 = i.a(((ac) ((a) this).b).b.getCenter().getLatitude());
                    sb.append("&location=");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(dA);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(dA2);
                    sb.append(StringBuilderCache.release(sb2));
                }
                sb.append("&radius=");
                sb.append(((ac) ((a) this).b).b.getRange());
                sb.append("&sortrule=");
                sb.append(b(((ac) ((a) this).b).b.isDistanceSort()));
            } else if (((ac) ((a) this).b).b.getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((ac) ((a) this).b).b.getLowerLeft();
                LatLonPoint upperRight = ((ac) ((a) this).b).b.getUpperRight();
                double dA3 = i.a(lowerLeft.getLatitude());
                double dA4 = i.a(lowerLeft.getLongitude());
                double dA5 = i.a(upperRight.getLatitude());
                sb.append("&polygon=" + dA4 + Constants.ACCEPT_TIME_SEPARATOR_SP + dA3 + ";" + i.a(upperRight.getLongitude()) + Constants.ACCEPT_TIME_SEPARATOR_SP + dA5);
            } else if (((ac) ((a) this).b).b.getShape().equals("Polygon") && (polyGonList = ((ac) ((a) this).b).b.getPolyGonList()) != null && polyGonList.size() > 0) {
                sb.append("&polygon=" + i.a(polyGonList));
            }
        }
        String city = ((ac) ((a) this).b).a.getCity();
        if (!x.c(city)) {
            String strB = b.b(city);
            sb.append("&city=");
            sb.append(strB);
        }
        String strB2 = b.b(((ac) ((a) this).b).a.getQueryString());
        if (!x.c(strB2)) {
            sb.append("&keywords=");
            sb.append(strB2);
        }
        sb.append("&offset=");
        sb.append(((ac) ((a) this).b).a.getPageSize());
        sb.append("&page=");
        sb.append(((ac) ((a) this).b).a.getPageNum());
        String building = ((ac) ((a) this).b).a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((ac) ((a) this).b).a.getBuilding());
        }
        String strB3 = b.b(((ac) ((a) this).b).a.getCategory());
        if (!x.c(strB3)) {
            sb.append("&types=");
            sb.append(strB3);
        }
        if (!x.c(((ac) ((a) this).b).a.getExtensions())) {
            sb.append("&extensions=");
            sb.append(((ac) ((a) this).b).a.getExtensions());
        } else {
            sb.append("&extensions=base");
        }
        sb.append("&key=");
        sb.append(bk.f(((a) this).e));
        if (((ac) ((a) this).b).a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (((ac) ((a) this).b).a.isRequireSubPois()) {
            sb.append("&children=1");
        } else {
            sb.append("&children=0");
        }
        if (this.l) {
            if (((ac) ((a) this).b).a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        T t3 = ((a) this).b;
        if (((ac) t3).b == null && ((ac) t3).a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(b(((ac) ((a) this).b).a.isDistanceSort()));
            double dA6 = i.a(((ac) ((a) this).b).a.getLocation().getLongitude());
            double dA7 = i.a(((ac) ((a) this).b).a.getLocation().getLatitude());
            sb.append("&location=");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(dA6);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb3.append(dA7);
            sb.append(StringBuilderCache.release(sb3));
        }
        return sb.toString();
    }

    public z(Context context, ac acVar) {
        super(context, acVar);
        this.f5163m = new ArrayList();
        this.n = new ArrayList();
    }
}
