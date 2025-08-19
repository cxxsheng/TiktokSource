package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearchQuery;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class k extends b<DistrictSearchQuery, DistrictResult> {
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/config/district?");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("output=json&page=");
        stringBuffer.append(((DistrictSearchQuery) ((a) this).b).getPageNum());
        stringBuffer.append("&offset=");
        stringBuffer.append(((DistrictSearchQuery) ((a) this).b).getPageSize());
        if (((DistrictSearchQuery) ((a) this).b).isShowBoundary()) {
            stringBuffer.append("&extensions=all");
        } else {
            stringBuffer.append("&extensions=base");
        }
        if (((DistrictSearchQuery) ((a) this).b).checkKeyWords()) {
            String strB = b.b(((DistrictSearchQuery) ((a) this).b).getKeywords());
            stringBuffer.append("&keywords=");
            stringBuffer.append(strB);
        }
        stringBuffer.append(O.C("&key=", bk.f(((a) this).e)));
        stringBuffer.append(O.C("&subdistrict=", String.valueOf(((DistrictSearchQuery) ((a) this).b).getSubDistrict())));
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public DistrictResult a(String str) {
        ArrayList arrayList = new ArrayList();
        DistrictResult districtResult = new DistrictResult((DistrictSearchQuery) ((a) this).b, arrayList);
        try {
            JSONObject jSONObject = new JSONObject(str);
            districtResult.setPageCount(jSONObject.optInt("count"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("districts");
            if (jSONArrayOptJSONArray == null) {
                return districtResult;
            }
            q.a(jSONArrayOptJSONArray, arrayList, null);
            return districtResult;
        } catch (JSONException e) {
            i.a(e, "DistrictServerHandler", "paseJSONJSONException");
            return districtResult;
        } catch (Exception e2) {
            i.a(e2, "DistrictServerHandler", "paseJSONException");
            return districtResult;
        }
    }

    public k(Context context, DistrictSearchQuery districtSearchQuery) {
        super(context, districtSearchQuery);
    }
}
