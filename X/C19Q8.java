package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19Q8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19Q8 {
    public static final Map<Class, Object> LIZ = new ConcurrentHashMap();

    public static <T> T LIZ(Context context, Class<T> cls) {
        final Context applicationContext;
        if (context != null && (applicationContext = context.getApplicationContext()) != null && cls.isInterface()) {
            if (C19QA.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
                T t2 = (T) concurrentHashMap.get(cls);
                if (t2 == null || !(t2 instanceof C21577919Py)) {
                    T t3 = (T) new C19QA(applicationContext) { // from class: X.19Py
                        public final Keva LIZ;

                        @Override // X.C19QA
                        public final void LIZ() {
                            this.LIZ.storeBoolean("has_show_private_album_guide", true);
                        }

                        {
                            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "PrivateAlbumSp", 0);
                        }
                    };
                    concurrentHashMap.put(cls, t3);
                    return t3;
                }
                return t2;
            }
            if (C10J5.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZ;
                T t4 = (T) concurrentHashMap2.get(cls);
                if (t4 == null || !(t4 instanceof C19Q9)) {
                    T t5 = (T) new C10J5(applicationContext) { // from class: X.19Q9
                        public final Keva LIZ;

                        @Override // X.C10J5
                        public final void LIZ() {
                            this.LIZ.storeBoolean("has_entered_dynamic_album_in_settings", true);
                        }

                        {
                            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "DynamicAlbumSp", 0);
                        }
                    };
                    concurrentHashMap2.put(cls, t5);
                    return t5;
                }
                return t4;
            }
            if (C10J3.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) LIZ;
                T t6 = (T) concurrentHashMap3.get(cls);
                if (t6 == null || !(t6 instanceof C817550VvS)) {
                    T t7 = (T) new C10J3(applicationContext) { // from class: X.0VvS
                        public final SharedPreferences LIZ;

                        @Override // X.C10J3
                        public final void LIZIZ() {
                            SharedPreferences.Editor editorEdit = this.LIZ.edit();
                            editorEdit.putBoolean("first_open_slide_setting_for_multi_account", false);
                            editorEdit.apply();
                        }

                        @Override // X.C10J3
                        public final boolean LIZJ() {
                            return this.LIZ.getBoolean("first_open_slide_setting_for_multi_account", true);
                        }

                        @Override // X.C10J3
                        public final void LIZ() {
                            SharedPreferences.Editor editorEdit = this.LIZ.edit();
                            editorEdit.putString("profile_cache_post_list", "");
                            editorEdit.apply();
                        }

                        {
                            this.LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "ProfilePreferences", 0);
                        }
                    };
                    concurrentHashMap3.put(cls, t7);
                    return t7;
                }
                return t6;
            }
        }
        return null;
    }
}
