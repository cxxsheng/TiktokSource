package X;

import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Bqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221721Bqh implements Cloneable {
    public Context a;
    public String b = "";
    public final String c = "";
    public String d = "";
    public String e = "";
    public final String f = "";
    public final String g = "";
    public HashMap<String, String> h = new HashMap<>();

    public final boolean LIZIZ() {
        if (this.a != null && !TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(this.e)) {
            return true;
        }
        return false;
    }

    public final Object clone() {
        try {
            C2221721Bqh c2221721Bqh = (C2221721Bqh) super.clone();
            HashMap<String, String> map = new HashMap<>();
            for (Map.Entry<String, String> entry : c2221721Bqh.h.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            c2221721Bqh.h = map;
            return c2221721Bqh;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public static String LIZ(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }
}
