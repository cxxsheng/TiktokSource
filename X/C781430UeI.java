package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0UeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781430UeI {
    public static final Map<Class, Object> LIZ = new ConcurrentHashMap();

    public static <T> T LIZ(Context context, Class<T> cls) {
        final Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null || !cls.isInterface() || !InterfaceC821140W2z.class.equals(cls)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        T t2 = (T) concurrentHashMap.get(cls);
        if (t2 == null || !(t2 instanceof C779880Ubn)) {
            T t3 = (T) new InterfaceC821140W2z(applicationContext) { // from class: X.0Ubn
                public final Keva LIZ;

                @Override // X.InterfaceC821140W2z
                public final int LIZ() {
                    return this.LIZ.getInt("alert_show_count", 0);
                }

                @Override // X.InterfaceC821140W2z
                public final void LIZIZ() {
                    this.LIZ.storeBoolean("read_contact_denied", true);
                }

                @Override // X.InterfaceC821140W2z
                public final boolean LJ() {
                    return this.LIZ.getBoolean("read_contact_denied", false);
                }

                @Override // X.InterfaceC821140W2z
                public final int LJI() {
                    return this.LIZ.getInt("page_enter_time", 0);
                }

                @Override // X.InterfaceC821140W2z
                public final long LJII() {
                    return this.LIZ.getLong("alert_last_show_time", 0L);
                }

                @Override // X.InterfaceC821140W2z
                public final void LIZJ(long j) {
                    this.LIZ.storeLong("alert_last_show_time", j);
                }

                @Override // X.InterfaceC821140W2z
                public final void LIZLLL(int i) {
                    this.LIZ.storeInt("page_enter_time", i);
                }

                @Override // X.InterfaceC821140W2z
                public final void LJFF(int i) {
                    this.LIZ.storeInt("alert_show_count", i);
                }

                {
                    this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "FriendsSharePreferences", 0);
                }
            };
            concurrentHashMap.put(cls, t3);
            return t3;
        }
        return t2;
    }
}
