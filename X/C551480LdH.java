package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551480LdH {
    public static final void LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        String stringExtra = activity.getIntent().getStringExtra("ezparam-page-kay");
        if (stringExtra != null) {
            Map<String, Map<String, Object>> map = C564150Lxi.a;
            C564150Lxi.a.remove(stringExtra);
        }
    }

    public static final String LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        String stringExtra = activity.getIntent().getStringExtra("ezparam-page-kay");
        if (stringExtra != null) {
            return stringExtra;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailFeedSingletonCenter-");
        sb.append(activity.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        activity.getIntent().putExtra("ezparam-page-kay", strRelease);
        return strRelease;
    }

    public static final <T> T LIZIZ(Fragment fragment, String key) {
        String string;
        T t2;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle arguments = fragment.getArguments();
        if (arguments != null && (string = arguments.getString("ezparam-page-kay", null)) != null) {
            Map<String, Map<String, Object>> map = C564150Lxi.a;
            Map map2 = (Map) ((LinkedHashMap) C564150Lxi.a).get(string);
            if (map2 != null && (t2 = (T) map2.get(key)) != null) {
                return t2;
            }
        }
        return null;
    }

    public static final Object LIZJ(FragmentActivity fragmentActivity, String key) {
        String stringExtra;
        Object obj;
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intent intent = fragmentActivity.getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("ezparam-page-kay");
        } else {
            stringExtra = null;
        }
        Map map = (Map) ((LinkedHashMap) C564150Lxi.a).get(stringExtra);
        if (map == null || (obj = map.get(key)) == null) {
            return null;
        }
        return obj;
    }

    public static final void LJ(Activity activity, String key, Object param) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(param, "param");
        Map<String, Map<String, Object>> map = C564150Lxi.a;
        Map<String, Map<String, Object>> map2 = C564150Lxi.a;
        String strLIZ = LIZ(activity);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        Object linkedHashMap2 = linkedHashMap.get(strLIZ);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(strLIZ, linkedHashMap2);
        }
        ((Map) linkedHashMap2).put(key, param);
    }
}
