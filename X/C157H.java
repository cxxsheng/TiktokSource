package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.157H, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157H {
    @JvmStatic
    public static Object LIZ(Class clazz) {
        final Context applicationContext;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (contextLIZJ != null && (applicationContext = contextLIZJ.getApplicationContext()) != null && clazz.isInterface()) {
            if (InterfaceC19439010uf.class.equals(clazz)) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C777560UVj.LIZ;
                Object obj = concurrentHashMap.get(clazz);
                if (obj == null || !(obj instanceof C157I)) {
                    InterfaceC19439010uf interfaceC19439010uf = new InterfaceC19439010uf(applicationContext) { // from class: X.157I
                        public final SharedPreferences LIZ;

                        @Override // X.InterfaceC19439010uf
                        public final String LIZ() {
                            return this.LIZ.getString("privacy_reminder", "");
                        }

                        @Override // X.InterfaceC19439010uf
                        public final int LIZJ() {
                            return this.LIZ.getInt("notice_count_latency", 0);
                        }

                        @Override // X.InterfaceC19439010uf
                        public final int LIZLLL() {
                            return this.LIZ.getInt("privacy_account_follow_count", 0);
                        }

                        @Override // X.InterfaceC19439010uf
                        public final int LJFF() {
                            return this.LIZ.getInt("notice_guide_cancel_limit", 0);
                        }

                        @Override // X.InterfaceC19439010uf
                        public final long LJII() {
                            return this.LIZ.getLong("noticeGuideShownStamp", 0L);
                        }

                        @Override // X.InterfaceC19439010uf
                        public final int LJIIIIZZ() {
                            return this.LIZ.getInt("im_can_im", 1);
                        }

                        {
                            this.LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "aweme-app", 0);
                        }

                        @Override // X.InterfaceC19439010uf
                        public final void LIZIZ(int i) {
                            SharedPreferences.Editor editorEdit = this.LIZ.edit();
                            editorEdit.putInt("privacy_account_follow_count", i);
                            editorEdit.apply();
                        }

                        @Override // X.InterfaceC19439010uf
                        public final void LJ(long j) {
                            SharedPreferences.Editor editorEdit = this.LIZ.edit();
                            editorEdit.putLong("noticeGuideShownStamp", j);
                            editorEdit.apply();
                        }

                        @Override // X.InterfaceC19439010uf
                        public final void LJI(int i) {
                            SharedPreferences.Editor editorEdit = this.LIZ.edit();
                            editorEdit.putInt("notice_guide_cancel_limit", i);
                            editorEdit.apply();
                        }
                    };
                    concurrentHashMap.put(clazz, interfaceC19439010uf);
                    return interfaceC19439010uf;
                }
                return obj;
            }
            if (C157L.class.equals(clazz)) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) C777560UVj.LIZ;
                Object obj2 = concurrentHashMap2.get(clazz);
                if (obj2 != null && (obj2 instanceof C157J)) {
                    return obj2;
                }
                C157L c157l = new C157L(applicationContext) { // from class: X.157J
                    {
                        KevaSpAopHook.getSharedPreferences(applicationContext, "default_config", 0);
                    }
                };
                concurrentHashMap2.put(clazz, c157l);
                return c157l;
            }
            if (C157M.class.equals(clazz)) {
                ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) C777560UVj.LIZ;
                Object obj3 = concurrentHashMap3.get(clazz);
                if (obj3 != null && (obj3 instanceof C157K)) {
                    return obj3;
                }
                C157M c157m = new C157M(applicationContext) { // from class: X.157K
                    {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "TutorialVideoPreference", 0);
                    }
                };
                concurrentHashMap3.put(clazz, c157m);
                return c157m;
            }
            if (InterfaceC20343114c6.class.equals(clazz)) {
                ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) C777560UVj.LIZ;
                Object obj4 = concurrentHashMap4.get(clazz);
                if (obj4 != null && (obj4 instanceof C20343014c5)) {
                    return obj4;
                }
                InterfaceC20343114c6 interfaceC20343114c6 = new InterfaceC20343114c6(applicationContext) { // from class: X.14c5
                    public final SharedPreferences LIZ;

                    @Override // X.InterfaceC20343114c6
                    public final void LIZ() {
                        SharedPreferences.Editor editorEdit = this.LIZ.edit();
                        editorEdit.putBoolean("stick_game_assistant", true);
                        editorEdit.apply();
                    }

                    {
                        this.LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "IMPreferences", 0);
                    }
                };
                concurrentHashMap4.put(clazz, interfaceC20343114c6);
                return interfaceC20343114c6;
            }
            return null;
        }
        return null;
    }
}
