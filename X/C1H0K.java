package X;

import android.os.Build;
import android.util.Log;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.SurfaceViewHacker;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;

/* renamed from: X.1H0K, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H0K implements C1H01 {
    public final void LIZ(final C2354791Gzq c2354791Gzq) {
        try {
            final int iIntValue = new SSettingKey<Integer>() { // from class: X.04VM
            }.getValue().intValue();
            if (iIntValue != 0) {
                if (Build.VERSION.SDK_INT == 30) {
                    Object objLIZ = C1H0M.LIZ(C1H0M.LIZIZ, c2354791Gzq);
                    final Object objLIZ2 = C1H0M.LIZ(C1H0M.LIZ, c2354791Gzq);
                    Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(objLIZ2.getClass().getClassLoader(), objLIZ2.getClass().getInterfaces(), new InvocationHandler(objLIZ2, c2354791Gzq, iIntValue) { // from class: X.1H0L
                        public final Object a;
                        public final WeakReference<SurfaceView> b;
                        public final int c;

                        {
                            this.a = objLIZ2;
                            this.b = new WeakReference<>(c2354791Gzq);
                            this.c = iIntValue;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x011e A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x013f A[Catch: all -> 0x01bc, TryCatch #1 {all -> 0x01bc, blocks: (B:48:0x00cd, B:51:0x0120, B:58:0x0180, B:53:0x013f, B:54:0x014a, B:56:0x0152, B:57:0x015b, B:63:0x01ba), top: B:70:0x006b }] */
                        /* JADX WARN: Removed duplicated region for block: B:56:0x0152 A[Catch: all -> 0x01bc, TryCatch #1 {all -> 0x01bc, blocks: (B:48:0x00cd, B:51:0x0120, B:58:0x0180, B:53:0x013f, B:54:0x014a, B:56:0x0152, B:57:0x015b, B:63:0x01ba), top: B:70:0x006b }] */
                        @Override // java.lang.reflect.InvocationHandler
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invoke(java.lang.Object r28, java.lang.reflect.Method r29, java.lang.Object[] r30) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 447
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1H0L.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
                        }
                    });
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C1H0M.LJIIJ, objLIZ, new Object[]{objLIZ2});
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.sur2", "remposulis", "java/lang/Throwable", ProfileManager.VERSION);
                        C439160H3v.LIZ(Log.getStackTraceString(th));
                    }
                    C1H0M.LIZIZ(c2354791Gzq, C1H0M.LIZ, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C1H0M.LJIIIZ, objLIZ, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance});
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.li.sur2", "aposulis", "java/lang/Throwable", ProfileManager.VERSION);
                        C439160H3v.LIZ(Log.getStackTraceString(th2));
                    }
                } else {
                    C1H0M.LIZIZ(c2354791Gzq, C1H0M.LJII, new SurfaceViewHacker.ProxyPoint(c2354791Gzq));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("install proxy for: ");
                sb.append(c2354791Gzq);
                C439160H3v.LIZ(StringBuilderCache.release(sb));
                return;
            }
            C439160H3v.LIZ("ignore install proxy, settings disabled");
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.SurfaceViewHacker$1", "onNewInstance", "java/lang/Throwable", ProfileManager.VERSION);
            C439160H3v.LIZ(Log.getStackTraceString(th3));
        }
    }
}
