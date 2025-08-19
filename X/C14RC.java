package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.14RC, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RC {
    public static Class LIZ;
    public static C14R8 LIZIZ;

    public static int[] LIZ(String str) {
        int[] iArr = new int[0];
        LIZIZ(true, false);
        Class cls = LIZ;
        if (cls != null) {
            try {
                return (int[]) C639502Us.LIZIZ(cls, str).get(LIZ);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.cat15.AndroidR", "getStyleable", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                C14RF.LIZIZ("Cathy", O.C("AndroidR getStyleable ", str, " fail"), e);
                C14RD c14rd = C14RF.LIZIZ;
                if (c14rd != null) {
                    c14rd.LIZ();
                }
            }
        }
        return iArr;
    }

    public static synchronized void LIZIZ(boolean z, boolean z2) {
        try {
            if (LIZ == null) {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$styleable");
            }
            LIZJ(z, z2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cat15.AndroidR", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C14RF.LIZIZ("Cathy", "AndroidR hook fail", th);
            C14RD c14rd = C14RF.LIZIZ;
            if (c14rd != null) {
                c14rd.LIZIZ();
            }
        }
    }

    public static void LIZJ(boolean z, boolean z2) throws IllegalAccessException, IllegalArgumentException {
        if (LIZIZ != null) {
            return;
        }
        C14R8 c14r8 = new C14R8(z, z2);
        LIZIZ = c14r8;
        if (!c14r8.LIZJ) {
            Iterator it = ((ArrayList) c14r8.LIZ).iterator();
            while (it.hasNext()) {
                C14R9 c14r9 = (C14R9) it.next();
                Field[] fieldArrLIZ = C639502Us.LIZ(c14r9.LIZ);
                if (fieldArrLIZ.length > 0) {
                    for (Field field : fieldArrLIZ) {
                        Object obj = field.get(null);
                        if (obj instanceof int[]) {
                            c14r9.LIZ(field.getName(), (int[]) obj);
                        }
                    }
                } else {
                    for (Field field2 : C639502Us.LIZ(c14r9.LIZ.getSuperclass())) {
                        Object obj2 = field2.get(null);
                        if (obj2 instanceof int[]) {
                            c14r9.LIZ(field2.getName(), (int[]) obj2);
                        }
                    }
                }
                Field[] fieldArrLIZ2 = C639502Us.LIZ(c14r9.LIZIZ);
                if (fieldArrLIZ2.length > 0) {
                    for (Field field3 : fieldArrLIZ2) {
                        Object obj3 = field3.get(null);
                        if (obj3 instanceof Integer) {
                            ((HashMap) c14r9.LIZLLL).put(Integer.valueOf(((Integer) obj3).intValue()), field3.getName());
                        }
                    }
                }
            }
            c14r8.LIZJ = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5 A[EDGE_INSN: B:52:0x00b5->B:26:0x00b5 BREAK  A[LOOP:0: B:13:0x006f->B:53:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[LOOP:0: B:13:0x006f->B:53:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(int r11, int r12, int[] r13) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14RC.LIZLLL(int, int, int[]):java.lang.String");
    }
}
