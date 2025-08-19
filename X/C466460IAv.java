package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466460IAv {
    public static final C466490IAy LIZ = new AbstractC442510HGs<SharedPreferences>() { // from class: X.0IAy
        @Override // X.AbstractC442510HGs
        public final SharedPreferences LIZ(Object[] objArr) {
            return KevaSpAopHook.getSharedPreferences((Context) objArr[0], "ug_install_settings_pref", 0);
        }
    };

    public static SharedPreferences LIZ(Context context, C466050I9g c466050I9g) {
        if (c466050I9g != null) {
            if (c466050I9g.LJJJI) {
                return LIZ.LIZIZ(context);
            }
            String strValueOf = String.valueOf(c466050I9g.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_install_settings_pref_");
            sb.append(strValueOf);
            return KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        }
        return LIZ.LIZIZ(context);
    }

    public static String LIZIZ(AbstractC466450IAu abstractC466450IAu, String str) {
        if (abstractC466450IAu.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_i18n");
            str = StringBuilderCache.release(sb);
        }
        if (abstractC466450IAu.d) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_boe");
            str = StringBuilderCache.release(sb2);
        }
        if (abstractC466450IAu.a) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("_cm");
            return StringBuilderCache.release(sb3);
        }
        return str;
    }
}
