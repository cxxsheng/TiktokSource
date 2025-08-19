package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.da;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class dq {
    public File[] e;
    public static HashSet<String> d = new HashSet<>();
    public static byte[] a = "FDF1F436161AEF5B".getBytes();
    public static byte[] b = "0102030405060708".getBytes();
    public static String c = "SOCRASH";
    public static final String f = "SOCRASH";

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public a() {
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return new a();
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.optString("mk", ""), jSONObject.optString("ak", ""), jSONObject.optString("bk", ""), jSONObject.optString("ik", ""), jSONObject.optString("nk", ""));
            } catch (Throwable unused) {
                return new a();
            }
        }

        public static List<a> b(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(a(JSONArrayProtectorUtils.getString(jSONArray, i)));
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return arrayList;
        }

        public a(String str, String str2, String str3, String str4, String str5) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
        }
    }

    public static String a() {
        return cx.b("SO_DYNAMIC_FILE_KEY");
    }

    public static class b {
        public int a;
        public String b;
    }

    private void a(File file) {
        if (file == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception unused) {
        }
    }

    private File[] b(Context context) {
        File file = new File(dm.a(context));
        if (!file.isDirectory()) {
            return null;
        }
        return file.listFiles();
    }

    private byte[] b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            byte[] bArrA = cv.a("a1f5886b7153004c5c99559f5261676f".getBytes(), bArr, "nFy1THrhajaZzz8U".getBytes());
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[bArrA.length - 16];
            System.arraycopy(bArrA, 0, bArr2, 0, 16);
            System.arraycopy(bArrA, 16, bArr3, 0, bArrA.length - 16);
            if (!a(cx.a(bArr3, "MD5"), bArr2)) {
                return new byte[0];
            }
            return bArr3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(Context context) {
        da daVarA;
        try {
            File[] fileArrB = b(context);
            if (fileArrB == null) {
                return;
            }
            this.e = fileArrB;
            try {
                da.a aVar = new da.a(f, "1.0", "");
                aVar.a(new String[0]);
                daVarA = aVar.a();
            } catch (Throwable unused) {
                daVarA = null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < fileArrB.length && i < 10; i++) {
                File file = fileArrB[i];
                if (file != null && file.exists() && file.isFile()) {
                    byte[] bArrB = b(file);
                    if (bArrB != null && bArrB.length != 0 && bArrB.length <= 100000) {
                        String strA = cx.a(bArrB);
                        if (!a(arrayList, strA) && !d.contains(strA)) {
                            a(context, bArrB);
                            d.add(strA);
                            dp.a(daVarA, context, f, cv.b(bArrB));
                            a(file);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private boolean a(List<b> list, String str) {
        if (list == null) {
            return false;
        }
        for (b bVar : list) {
            if (bVar.b.equals(str)) {
                bVar.a++;
                return true;
            }
        }
        return false;
    }

    private void a(Context context, byte[] bArr) {
        List<a> listB;
        if (context == null) {
            return;
        }
        try {
            String str = new String(bArr, "ISO-8859-1");
            if (str.indexOf("{\"") > 0 && str.indexOf("\"}") > 0) {
                JSONObject jSONObject = new JSONObject(str.substring(str.indexOf("{\""), str.lastIndexOf("\"}") + 2));
                String strOptString = jSONObject.optString("ik");
                String strOptString2 = jSONObject.optString("jk");
                if (TextUtils.isEmpty(strOptString2) || (listB = a.b(strOptString)) == null) {
                    return;
                }
                for (int i = 0; i < listB.size(); i++) {
                    a aVar = listB.get(i);
                    if (strOptString2.contains(aVar.e())) {
                        a(context, aVar);
                    }
                }
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void a(Context context, a aVar) throws JSONException {
        if (!TextUtils.isEmpty(aVar.b()) && !TextUtils.isEmpty(aVar.c()) && !TextUtils.isEmpty(aVar.d())) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, a(), 0);
            JSONArray jSONArray = new JSONArray(db.a(co.b(db.e(sharedPreferences.getString("SO_ERROR_KEY", "")))));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                if (jSONObject.opt("mk").equals(aVar.a()) && jSONObject.opt("ak").equals(aVar.b()) && jSONObject.opt("bk").equals(aVar.c()) && jSONObject.opt("ik").equals(aVar.d()) && jSONObject.opt("nk").equals(aVar.e())) {
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("mk", aVar.a());
            jSONObject2.putOpt("ak", aVar.b());
            jSONObject2.putOpt("bk", aVar.c());
            jSONObject2.putOpt("ik", aVar.d());
            jSONObject2.putOpt("nk", aVar.e());
            jSONArray.put(jSONObject2);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("SO_ERROR_KEY", db.g(co.a(db.a(jSONArray.toString()))));
            editorEdit.commit();
        }
    }

    private boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0 || bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
