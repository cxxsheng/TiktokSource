package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.16Lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20801216Lf {
    public static final Map<Class, Object> LIZ = new ConcurrentHashMap();

    public static <T> T LIZ(Context context, Class<T> cls) {
        final Context applicationContext;
        if (context != null && (applicationContext = context.getApplicationContext()) != null && cls.isInterface()) {
            if (InterfaceC2222111BrK.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
                T t2 = (T) concurrentHashMap.get(cls);
                if (t2 == null || !(t2 instanceof C20715315v2)) {
                    T t3 = (T) new InterfaceC2222111BrK(applicationContext) { // from class: X.15v2
                        public final Keva LIZ;

                        @Override // X.InterfaceC2222111BrK
                        public final int LIZ() {
                            return this.LIZ.getInt("current_video_height", 0);
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final String LJFF() {
                            return this.LIZ.getString("live_wall_paper_list", "");
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final String LJI() {
                            return this.LIZ.getString("current_video_path", "");
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final int Z0() {
                            return this.LIZ.getInt("current_video_width", 0);
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final String getSource() {
                            return this.LIZ.getString("source", "");
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final void LIZIZ(int i) {
                            this.LIZ.storeInt("current_video_height", i);
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final void LIZJ(int i) {
                            this.LIZ.storeInt("current_video_width", i);
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final void LIZLLL(String str) {
                            this.LIZ.storeString("current_video_path", str);
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final void LJ(String str) {
                            this.LIZ.storeString("live_wall_paper_list", str);
                        }

                        @Override // X.InterfaceC2222111BrK
                        public final void setSource(String str) {
                            this.LIZ.storeString("source", str);
                        }

                        {
                            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "LiveWallPaper", 0);
                        }
                    };
                    concurrentHashMap.put(cls, t3);
                    return t3;
                }
                return t2;
            }
            if (InterfaceC20801716Lk.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZ;
                T t4 = (T) concurrentHashMap2.get(cls);
                if (t4 == null || !(t4 instanceof C20801316Lg)) {
                    T t5 = (T) new InterfaceC20801716Lk(applicationContext) { // from class: X.16Lg
                        {
                            KevaSpAopHook.getSharedPreferences(applicationContext, "IActivityStateSp", 0);
                        }
                    };
                    concurrentHashMap2.put(cls, t5);
                    return t5;
                }
                return t4;
            }
            if (InterfaceC20801916Lm.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) LIZ;
                T t6 = (T) concurrentHashMap3.get(cls);
                if (t6 == null || !(t6 instanceof C20801416Lh)) {
                    T t7 = (T) new InterfaceC20801916Lm(applicationContext) { // from class: X.16Lh
                        {
                            KevaSpAopHook.getSharedPreferences(applicationContext, "ShowDiscoveryGuide", 0);
                        }
                    };
                    concurrentHashMap3.put(cls, t7);
                    return t7;
                }
                return t6;
            }
            if (InterfaceC20787316Fw.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) LIZ;
                T t8 = (T) concurrentHashMap4.get(cls);
                if (t8 == null || !(t8 instanceof C16LY)) {
                    T t9 = (T) new InterfaceC20787316Fw(applicationContext) { // from class: X.16LY
                        {
                            KevaSpAopHook.getSharedPreferences(applicationContext, "RankSp", 0);
                        }
                    };
                    concurrentHashMap4.put(cls, t9);
                    return t9;
                }
                return t8;
            }
            if (InterfaceC20801816Ll.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap5 = (ConcurrentHashMap) LIZ;
                T t10 = (T) concurrentHashMap5.get(cls);
                if (t10 == null || !(t10 instanceof C20801516Li)) {
                    T t11 = (T) new InterfaceC20801816Ll(applicationContext) { // from class: X.16Li
                        {
                            KevaSpAopHook.getSharedPreferences(applicationContext, "LogpbPreference", 0);
                        }
                    };
                    concurrentHashMap5.put(cls, t11);
                    return t11;
                }
                return t10;
            }
            if (InterfaceC20802016Ln.class.equals(cls)) {
                ConcurrentHashMap concurrentHashMap6 = (ConcurrentHashMap) LIZ;
                T t12 = (T) concurrentHashMap6.get(cls);
                if (t12 == null || !(t12 instanceof C20801616Lj)) {
                    T t13 = (T) new InterfaceC20802016Ln(applicationContext) { // from class: X.16Lj
                        {
                            KevaSpAopHook.getSharedPreferences(applicationContext, "StoryFestivalPreloadSp", 0);
                        }
                    };
                    concurrentHashMap6.put(cls, t13);
                    return t13;
                }
                return t12;
            }
        }
        return null;
    }
}
