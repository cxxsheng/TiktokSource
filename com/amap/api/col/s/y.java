package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.col.s.ae;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiSearch;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class y extends x<String, PoiItem> {
    public PoiSearch.Query k;

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return j();
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/place/detail?");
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
    private String j() {
        StringBuilder sb = new StringBuilder("id=");
        sb.append((String) ((a) this).b);
        sb.append("&output=json");
        PoiSearch.Query query = this.k;
        if (query != null && !x.c(query.getExtensions())) {
            sb.append("&extensions=");
            sb.append(this.k.getExtensions());
        } else {
            sb.append("&extensions=base");
        }
        sb.append("&children=1");
        sb.append("&key=" + bk.f(((a) this).e));
        return sb.toString();
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return e(str);
    }

    public static PoiItem a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return q.d(jSONObjectOptJSONObject);
    }

    public static PoiItem e(String str) {
        try {
            return a(new JSONObject(str));
        } catch (JSONException e) {
            i.a(e, "PoiSearchIdHandler", "paseJSONJSONException");
            return null;
        } catch (Exception e2) {
            i.a(e2, "PoiSearchIdHandler", "paseJSONException");
            return null;
        }
    }

    public y(Context context, String str, PoiSearch.Query query) {
        super(context, str);
        this.k = query;
    }
}
