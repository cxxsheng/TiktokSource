package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0UhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783220UhB {
    public static final Map<Class, Object> LIZ = new ConcurrentHashMap();

    public static <T> T LIZ(Context context, Class<T> cls) {
        final Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null || !cls.isInterface() || !C0VII.class.equals(cls)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        T t2 = (T) concurrentHashMap.get(cls);
        if (t2 == null || !(t2 instanceof C0VMT)) {
            T t3 = (T) new C0VII(applicationContext) { // from class: X.0VMT
                public final SharedPreferences LIZ;

                @Override // X.C0VII
                public final boolean LIZ() {
                    return this.LIZ.getBoolean("save_login_info", true);
                }

                @Override // X.C0VII
                public final String LIZIZ() {
                    return this.LIZ.getString("latest_login_info", "[]");
                }

                {
                    this.LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "LoginSharePreferences", 0);
                }

                @Override // X.C0VII
                public final void LIZJ(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("save_login_info", z);
                    editorEdit.apply();
                }

                @Override // X.C0VII
                public final void LIZLLL(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("latest_login_info", str);
                    editorEdit.apply();
                }
            };
            concurrentHashMap.put(cls, t3);
            return t3;
        }
        return t2;
    }
}
