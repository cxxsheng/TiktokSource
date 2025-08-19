package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0IE2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IE2 {
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    public static final void LIZ(Context context) {
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache_v2", 0).getAll();
        if (all != null && (!all.isEmpty())) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache_v2_for_mini_process", 0).edit();
            Iterator<T> it = all.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    editorEdit.putBoolean(str, ((Boolean) value).booleanValue());
                } else if (value instanceof String) {
                    editorEdit.putString(str, (String) value);
                } else if (value instanceof Integer) {
                    editorEdit.putInt(str, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    editorEdit.putLong(str, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    editorEdit.putFloat(str, ((Number) value).floatValue());
                } else if (value instanceof Set) {
                    editorEdit.putStringSet(str, (Set) value);
                }
            }
            editorEdit.commit();
            if (context != null) {
                KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache_v2_flags", 0).edit().putBoolean("need_update_for_mini_process", false).apply();
            }
        }
    }
}
