package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Hld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454740Hld {
    public static final Map<String, String> LIZ = new ConcurrentHashMap(4);

    public static String LIZLLL(Context context) {
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, C454760Hlf.LIZJ(), 0);
        String string = sharedPreferences.getString("cdid", null);
        if (TextUtils.isEmpty(string)) {
            String string2 = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("cdid", string2).apply();
            return string2;
        }
        return string;
    }

    public static String LIZIZ(C466050I9g c466050I9g) {
        String str;
        String strLIZJ = null;
        if (c466050I9g == null) {
            return null;
        }
        String strLIZ = c466050I9g.LIZ();
        Map<String, String> map = LIZ;
        String str2 = (String) ((ConcurrentHashMap) map).get(strLIZ);
        if (str2 == null) {
            synchronized (C454740Hld.class) {
                if (C440250H8a.LJI(c466050I9g.LIZJ)) {
                    strLIZJ = LIZJ(c466050I9g);
                    ((ConcurrentHashMap) map).put(strLIZ, strLIZJ);
                    C0HH5.LIZ(c466050I9g.LIZJ).LIZJ(c466050I9g.LIZ(), "cdid", strLIZJ);
                } else {
                    Context context = c466050I9g.LIZJ;
                    if (context != null) {
                        C0HH5.LIZ(context).LIZIZ(c466050I9g.LIZ(), "cdid", new C0HH9() { // from class: X.0Hle
                            @Override // X.C0HH9
                            public final void LIZ(String str3, String str4) {
                                ((ConcurrentHashMap) C454740Hld.LIZ).put(str4, str3);
                            }
                        });
                        strLIZJ = (String) ((ConcurrentHashMap) map).get(c466050I9g.LIZ());
                    }
                }
                str = strLIZJ;
            }
            return str;
        }
        return str2;
    }

    public static String LIZJ(C466050I9g c466050I9g) {
        String strRelease;
        if (c466050I9g == null) {
            return null;
        }
        SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(c466050I9g.LIZJ, c466050I9g);
        String string = sharedPreferencesLIZ.getString("cdid", null);
        if (TextUtils.isEmpty(string)) {
            if (c466050I9g.LJJJI) {
                strRelease = C454760Hlf.LIZJ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C454760Hlf.LIZJ());
                sb.append("_");
                sb.append(c466050I9g.LIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(c466050I9g.LIZJ, strRelease, 0);
            string = sharedPreferences.getString("cdid", null);
            if (TextUtils.isEmpty(string)) {
                string = UUID.randomUUID().toString();
            }
            sharedPreferences.edit().putString("cdid", string).apply();
            sharedPreferencesLIZ.edit().putString("cdid", string).putBoolean("cdid_migrate", true).apply();
        }
        return string;
    }

    public static void LIZ(Context context, C466050I9g c466050I9g) {
        String strRelease;
        if (context != null && c466050I9g != null) {
            ((ConcurrentHashMap) LIZ).remove(c466050I9g.LIZ());
            C466460IAv.LIZ(context, c466050I9g).edit().remove("cdid").apply();
            if (c466050I9g.LJJJI) {
                strRelease = C454760Hlf.LIZJ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C454760Hlf.LIZJ());
                sb.append("_");
                sb.append(c466050I9g.LIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, strRelease, 0);
            if (sharedPreferences.contains("cdid")) {
                sharedPreferences.edit().remove("cdid").apply();
            }
        }
    }
}
