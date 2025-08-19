package com.alipay.sdk.m.r;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class b {
    public a a;
    public String b;
    public String[] c;

    public a a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String[] c() {
        return this.c;
    }

    public b(String str) {
        this.b = str;
    }

    public static String[] a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(";");
        }
        return null;
    }

    public static void a(b bVar) throws JSONException {
        String[] strArrC = bVar.c();
        if (strArrC.length == 3 && TextUtils.equals("tid", strArrC[0])) {
            com.alipay.sdk.m.t.a aVarA = com.alipay.sdk.m.t.a.a(com.alipay.sdk.m.s.b.d().b());
            if (!TextUtils.isEmpty(strArrC[1]) && !TextUtils.isEmpty(strArrC[2])) {
                aVarA.a(strArrC[1], strArrC[2]);
            }
        }
    }

    public static List<b> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] strArrA = a(jSONObject.optString("name", ""));
        for (int i = 0; i < strArrA.length; i++) {
            a aVarA = a.a(strArrA[i]);
            if (aVarA != a.None) {
                b bVar = new b(strArrA[i], aVarA);
                bVar.c = b(strArrA[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public static String[] b(String str) {
        ArrayList arrayList = new ArrayList();
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf != -1 && iLastIndexOf != -1 && iLastIndexOf > iIndexOf) {
            String[] strArrSplit = str.substring(iIndexOf + 1, iLastIndexOf).split("' *, *'", -1);
            for (String str2 : strArrSplit) {
                arrayList.add(str2.trim().replaceAll("'", "").replaceAll("\"", ""));
            }
            return (String[]) arrayList.toArray(new String[0]);
        }
        return null;
    }

    public b(String str, a aVar) {
        this.b = str;
        this.a = aVar;
    }
}
