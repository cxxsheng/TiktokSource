package com.alipay.sdk.m.k;

import O.O;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.k.a;
import com.alipay.sdk.m.u.c;
import com.alipay.sdk.m.u.e;
import com.alipay.sdk.m.u.n;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class b {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h = "";
    public String i = "";
    public String j;

    public static String a(Context context) {
        String packageName;
        String strC = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(applicationContext.getPackageManager(), packageName, 64);
                    String str = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
                    String strA = a(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
                    new StringBuilder();
                    strC = O.C(str, "|", strA);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        } else {
            packageName = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return String.format("%s,%s,-,-,-", c(packageName), c(strC));
    }

    private boolean d() {
        return TextUtils.isEmpty(this.i);
    }

    public static String e() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    public static String c() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    public static String b() {
        return String.format("%s,%s", e(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    public static String a() {
        return String.format("%s,%s,-,-,-", c(com.alipay.sdk.m.t.a.a(com.alipay.sdk.m.s.b.d().b()).d()), c(com.alipay.sdk.m.s.b.d().c()));
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return str;
    }

    public static String b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", c(c.c(context)), "android", c(Build.VERSION.RELEASE), c(Build.MODEL), Constants.ACCEPT_TIME_SEPARATOR_SERVER, "0", c(c.d(context).b()), "gw", c(com.alipay.sdk.m.w.b.b(null, context)));
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(Constants.ACCEPT_TIME_SEPARATOR_SP, "，").replace("^", Constants.WAVE_SEPARATOR).replace("#", "＃");
    }

    public String a(String str) {
        String strB = b(str);
        this.b = strB;
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.a, strB, this.c, this.d, this.e, this.f, this.g, d(this.h), d(this.i), this.j);
    }

    public static String a(long j) {
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", c("15.8.15"), c("h.a.3.8.15"), Constants.WAVE_SEPARATOR + j);
    }

    public static String b(String str) {
        String string;
        String strReplace;
        if (str == null) {
            str = "";
        }
        String[] strArrSplit = str.split("&");
        String strReplace2 = null;
        if (strArrSplit != null) {
            string = null;
            strReplace = null;
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    if (strArrSplit2[0].equalsIgnoreCase("partner")) {
                        strReplace2 = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase("out_trade_no")) {
                        string = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase("trade_no")) {
                        strReplace = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase("biz_content")) {
                        try {
                            JSONObject jSONObject = new JSONObject(n.e(com.alipay.sdk.m.s.a.h(), strArrSplit2[1]));
                            if (TextUtils.isEmpty(string)) {
                                string = jSONObject.getString("out_trade_no");
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (strArrSplit2[0].equalsIgnoreCase(Constants.APP_ID) && TextUtils.isEmpty(strReplace2)) {
                        strReplace2 = strArrSplit2[1];
                    }
                }
            }
        } else {
            string = null;
            strReplace = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", c(strReplace), c(string), c(strReplace2));
    }

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(th.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                int i = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append(" 》 ");
                    i++;
                    if (i > 5) {
                        break;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public static String a(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String strSubstring;
        String strA;
        if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length != 0) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(packageInfo.signatures.length);
                for (Signature signature : packageInfo.signatures) {
                    try {
                        strA = n.a((com.alipay.sdk.m.s.a) null, signature.toByteArray());
                    } catch (Throwable unused) {
                    }
                    if (TextUtils.isEmpty(strA)) {
                        strSubstring = "?";
                    } else {
                        strSubstring = n.g(strA).substring(0, 8);
                    }
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(strSubstring);
                }
                return sb.toString();
            } catch (Throwable unused2) {
                return "?";
            }
        }
        return "0";
    }

    public void a(String str, String str2) {
        c("", str, str2);
    }

    public b(Context context, boolean z) {
        long jA;
        context = context != null ? context.getApplicationContext() : context;
        this.a = b();
        this.c = a(context);
        if (z) {
            jA = 0;
        } else {
            jA = a.e.a(context);
        }
        this.d = a(jA);
        this.e = a();
        this.f = b(context);
        this.g = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        this.j = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    }

    public void b(String str, String str2, String str3) {
        d(str, str2, str3);
    }

    public void a(String str, String str2, Throwable th) {
        d(str, str2, a(th));
    }

    public void a(String str, String str2, String str3) {
        new StringBuilder();
        c("", str, O.C(str2, "|", str3));
    }

    private synchronized void d(String str, String str2, String str3) {
        String strC;
        e.c("mspl", String.format("err %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.i)) {
            str4 = "^";
        }
        new StringBuilder();
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        if (TextUtils.isEmpty(str3)) {
            strC = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        } else {
            strC = c(str3);
        }
        objArr[2] = strC;
        objArr[3] = c(c());
        String strC2 = O.C(str4, String.format("%s,%s,%s,%s", objArr));
        new StringBuilder();
        this.i = O.C(this.i, strC2);
    }

    private synchronized void c(String str, String str2, String str3) {
        String strC;
        e.d("mspl", String.format("event %s %s %s", str, str2, str3));
        String str4 = "";
        if (!TextUtils.isEmpty(this.h)) {
            str4 = "^";
        }
        new StringBuilder();
        Object[] objArr = new Object[4];
        if (TextUtils.isEmpty(str)) {
            strC = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        } else {
            strC = c(str);
        }
        objArr[0] = strC;
        objArr[1] = c(str2);
        objArr[2] = c(str3);
        objArr[3] = c(c());
        String strC2 = O.C(str4, String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
        new StringBuilder();
        this.h = O.C(this.h, strC2);
    }

    public void a(String str, String str2, Throwable th, String str3) {
        String strA = a(th);
        new StringBuilder();
        d(str, str2, O.C(str3, ": ", strA));
    }
}
