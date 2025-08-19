package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.LatLonPoint;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class g extends e<CloudSearch.Query, CloudResult> {
    public int k;

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String j() {
        if (((CloudSearch.Query) ((a) this).b).getSortingrules() != null) {
            return ((CloudSearch.Query) ((a) this).b).getSortingrules().toString();
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String z() {
        StringBuffer stringBuffer = new StringBuffer();
        String filterString = ((CloudSearch.Query) ((a) this).b).getFilterString();
        String filterNumString = ((CloudSearch.Query) ((a) this).b).getFilterNumString();
        stringBuffer.append(filterString);
        if (!i.a(filterString) && !i.a(filterNumString)) {
            stringBuffer.append("&&");
        }
        stringBuffer.append(filterNumString);
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.e());
        sb.append("/datasearch");
        String strRelease = StringBuilderCache.release(sb);
        String shape = ((CloudSearch.Query) ((a) this).b).getBound().getShape();
        if (shape.equals("Bound")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("/around");
            return StringBuilderCache.release(sb2);
        }
        if (!shape.equals("Polygon") && !shape.equals("Rectangle")) {
            if (!shape.equals("Local")) {
                return strRelease;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("/local");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("/polygon");
        return StringBuilderCache.release(sb4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a, com.amap.api.col.s.df
    public final Map<String, String> e() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", bk.f(((a) this).e));
        hashtable.put("output", "json");
        if (((CloudSearch.Query) ((a) this).b).getBound() != null) {
            if (((CloudSearch.Query) ((a) this).b).getBound().getShape().equals("Bound")) {
                double dA = i.a(((CloudSearch.Query) ((a) this).b).getBound().getCenter().getLongitude());
                double dA2 = i.a(((CloudSearch.Query) ((a) this).b).getBound().getCenter().getLatitude());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(dA);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(dA2);
                hashtable.put("center", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((CloudSearch.Query) ((a) this).b).getBound().getRange());
                hashtable.put("radius", StringBuilderCache.release(sb2));
            } else if (((CloudSearch.Query) ((a) this).b).getBound().getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((CloudSearch.Query) ((a) this).b).getBound().getLowerLeft();
                LatLonPoint upperRight = ((CloudSearch.Query) ((a) this).b).getBound().getUpperRight();
                double dA3 = i.a(lowerLeft.getLatitude());
                double dA4 = i.a(lowerLeft.getLongitude());
                double dA5 = i.a(upperRight.getLatitude());
                double dA6 = i.a(upperRight.getLongitude());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(dA4);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(dA3);
                sb3.append(";");
                sb3.append(dA6);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(dA5);
                hashtable.put("polygon", StringBuilderCache.release(sb3));
            } else if (((CloudSearch.Query) ((a) this).b).getBound().getShape().equals("Polygon")) {
                List<LatLonPoint> polyGonList = ((CloudSearch.Query) ((a) this).b).getBound().getPolyGonList();
                if (polyGonList != null && polyGonList.size() > 0) {
                    hashtable.put("polygon", i.a(polyGonList, ";"));
                }
            } else if (((CloudSearch.Query) ((a) this).b).getBound().getShape().equals("Local")) {
                hashtable.put("city", ((CloudSearch.Query) ((a) this).b).getBound().getCity());
            }
        }
        hashtable.put("layerId", ((CloudSearch.Query) ((a) this).b).getTableID());
        if (!i.a(j())) {
            hashtable.put("sortrule", j());
        }
        String strZ = z();
        if (!i.a(strZ)) {
            hashtable.put("filter", strZ);
        }
        String queryString = ((CloudSearch.Query) ((a) this).b).getQueryString();
        if (queryString != null && !"".equals(queryString)) {
            hashtable.put("keywords", queryString);
        } else {
            hashtable.put("keywords", "");
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(((CloudSearch.Query) ((a) this).b).getPageSize());
        hashtable.put("pageSize", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(((CloudSearch.Query) ((a) this).b).getPageNum());
        hashtable.put("pageNum", StringBuilderCache.release(sb5));
        String strA = bn.a();
        String strA2 = bn.a(((a) this).e, strA, a(hashtable));
        hashtable.put("ts", strA);
        hashtable.put("scode", strA2);
        return hashtable;
    }

    public static String a(Map<String, String> map) {
        return g(b(map));
    }

    public static String e(String str) {
        if (str != null) {
            return str.replace("&&", "%26%26");
        }
        return str;
    }

    public static String f(String str) {
        if (str != null) {
            return str.replace("%26%26", "&&");
        }
        return str;
    }

    private ArrayList<CloudItem> d(JSONObject jSONObject) {
        ArrayList<CloudItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayA = e.a(jSONObject);
        if (jSONArrayA == null) {
            return arrayList;
        }
        this.k = e.b(jSONObject);
        for (int i = 0; i < jSONArrayA.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayA.optJSONObject(i);
            CloudItemDetail cloudItemDetailC = e.c(jSONObjectOptJSONObject);
            e.a(cloudItemDetailC, jSONObjectOptJSONObject);
            arrayList.add(cloudItemDetailC);
        }
        return arrayList;
    }

    public static String b(Map<String, String> map) {
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
            }
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public CloudResult a(String str) {
        ArrayList<CloudItem> arrayListD = null;
        if (str != null && !str.equals("")) {
            try {
                arrayListD = d(new JSONObject(str));
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            T t2 = ((a) this).b;
            return CloudResult.createPagedResult((CloudSearch.Query) t2, this.k, ((CloudSearch.Query) t2).getBound(), ((CloudSearch.Query) ((a) this).b).getPageSize(), arrayListD);
        }
        T t3 = ((a) this).b;
        return CloudResult.createPagedResult((CloudSearch.Query) t3, this.k, ((CloudSearch.Query) t3).getBound(), ((CloudSearch.Query) ((a) this).b).getPageSize(), null);
    }

    public static String g(String str) {
        try {
        } catch (Throwable th) {
            ci.a(th, "ut", "sPa");
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str = e(str);
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(str2);
            stringBuffer.append("&");
        }
        String strF = f(stringBuffer.toString());
        if (strF.length() > 1) {
            return (String) strF.subSequence(0, strF.length() - 1);
        }
        return str;
    }

    public g(Context context, CloudSearch.Query query) {
        super(context, query);
    }
}
