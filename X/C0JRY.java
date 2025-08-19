package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0JRY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JRY {
    public static SharedPreferences LIZ() {
        return BdpAppKVUtil.getInstance().getProcessSafeSp(HostAppInfoUtil.getHostApplication(), "ad_status_record_sp");
    }

    public static SharedPreferences LIZIZ(Context context, String str) {
        if (context == null) {
            return new SharedPreferences() { // from class: X.0Az6
                @Override // android.content.SharedPreferences
                public final boolean contains(String str2) {
                    return false;
                }

                @Override // android.content.SharedPreferences
                public final boolean getBoolean(String str2, boolean z) {
                    return z;
                }

                @Override // android.content.SharedPreferences
                public final float getFloat(String str2, float f) {
                    return f;
                }

                @Override // android.content.SharedPreferences
                public final int getInt(String str2, int i) {
                    return i;
                }

                @Override // android.content.SharedPreferences
                public final long getLong(String str2, long j) {
                    return j;
                }

                @Override // android.content.SharedPreferences
                public final String getString(String str2, String str3) {
                    return str3;
                }

                @Override // android.content.SharedPreferences
                public final Set<String> getStringSet(String str2, Set<String> set) {
                    return set;
                }

                @Override // android.content.SharedPreferences
                public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
                }

                @Override // android.content.SharedPreferences
                public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
                }

                @Override // android.content.SharedPreferences
                public final SharedPreferences.Editor edit() {
                    return new SharedPreferences.Editor() { // from class: X.0Az7
                        @Override // android.content.SharedPreferences.Editor
                        public final void apply() {
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor clear() {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final boolean commit() {
                            return false;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor putBoolean(String str2, boolean z) {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor putFloat(String str2, float f) {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor putInt(String str2, int i) {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor putLong(String str2, long j) {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor putString(String str2, String str3) {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor putStringSet(String str2, Set<String> set) {
                            return this;
                        }

                        @Override // android.content.SharedPreferences.Editor
                        public final SharedPreferences.Editor remove(String str2) {
                            return this;
                        }
                    };
                }

                @Override // android.content.SharedPreferences
                public final Map<String, ?> getAll() {
                    return new HashMap();
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.mgl.shared_sp_new_");
        sb.append(str);
        return KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 4);
    }
}
