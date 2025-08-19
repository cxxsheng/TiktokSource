package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NF8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NF8 {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();
    public static final ArrayList<String> LIZIZ;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        arrayList.add("xtab_homepage");
        arrayList.add("order_homepage");
        arrayList.add("popup_mall_homepage");
    }

    public static boolean LIZ(String str) {
        Boolean bool = (Boolean) ((LinkedHashMap) LIZ).get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static void LIZJ(String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (Intrinsics.areEqual(pageName, "popup_mall_homepage")) {
            LIZ.put(pageName, Boolean.FALSE);
        } else {
            LIZ.put(pageName, Boolean.valueOf(z));
        }
    }

    public static void LIZIZ(Context context, String pageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "ec_mall_theme_data", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("theme");
        sb.append(pageName);
        LIZ.put(pageName, Boolean.valueOf(sharedPreferences.getBoolean(StringBuilderCache.release(sb), false)));
    }
}
