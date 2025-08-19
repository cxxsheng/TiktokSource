package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.help.Tip;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class p extends b<InputtipsQuery, ArrayList<Tip>> {
    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.a());
        sb.append("/assistant/inputtips?");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("output=json");
        String strB = b.b(((InputtipsQuery) ((a) this).b).getKeyword());
        if (!TextUtils.isEmpty(strB)) {
            stringBuffer.append("&keywords=");
            stringBuffer.append(strB);
        }
        String city = ((InputtipsQuery) ((a) this).b).getCity();
        if (!q.g(city)) {
            String strB2 = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strB2);
        }
        String type = ((InputtipsQuery) ((a) this).b).getType();
        if (!q.g(type)) {
            String strB3 = b.b(type);
            stringBuffer.append("&type=");
            stringBuffer.append(strB3);
        }
        if (((InputtipsQuery) ((a) this).b).getCityLimit()) {
            stringBuffer.append("&citylimit=true");
        } else {
            stringBuffer.append("&citylimit=false");
        }
        LatLonPoint location = ((InputtipsQuery) ((a) this).b).getLocation();
        if (location != null) {
            stringBuffer.append("&location=");
            stringBuffer.append(location.getLongitude());
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(location.getLatitude());
        }
        stringBuffer.append("&key=");
        stringBuffer.append(bk.f(((a) this).e));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return c(str);
    }

    public static ArrayList<Tip> c(String str) {
        try {
            return q.h(new JSONObject(str));
        } catch (JSONException e) {
            i.a(e, "InputtipsHandler", "paseJSON");
            return null;
        }
    }

    public p(Context context, InputtipsQuery inputtipsQuery) {
        super(context, inputtipsQuery);
    }
}
