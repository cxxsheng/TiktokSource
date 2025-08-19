package X;

import android.text.TextUtils;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IM2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IM2 {
    public static Object LIZ;
    public static boolean LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.Object r10) {
        /*
            boolean r0 = X.C0IM2.LIZIZ
            if (r0 != 0) goto L52
            java.lang.Object r0 = X.C0IM2.LIZ
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "tj"
            java.lang.String r4 = "c.s.tt.sel.str.gea1"
            r9 = 0
            r8 = 1
            if (r0 != 0) goto L27
            java.lang.String r0 = "com.google.gson.Gson"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Throwable -> L21
            X.C0IM2.LIZ = r0     // Catch: java.lang.Throwable -> L21
            X.C0IM2.LIZIZ = r9     // Catch: java.lang.Throwable -> L21
            goto L27
        L21:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            X.C0IM2.LIZIZ = r8
        L27:
            java.lang.Object r0 = X.C0IM2.LIZ
            if (r0 == 0) goto L52
            java.lang.Class r3 = r0.getClass()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "toJson"
            java.lang.Class[] r1 = new java.lang.Class[r8]     // Catch: java.lang.Throwable -> L4e
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            r1[r9] = r0     // Catch: java.lang.Throwable -> L4e
            java.lang.reflect.Method r2 = r3.getDeclaredMethod(r2, r1)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r1 = X.C0IM2.LIZ     // Catch: java.lang.Throwable -> L4e
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L4e
            r0[r9] = r10     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r1, r0)     // Catch: java.lang.Throwable -> L4e
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L52
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L4e
            goto L53
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L52:
            r1 = 0
        L53:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L5a
            return r1
        L5a:
            java.lang.String r0 = java.lang.String.valueOf(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IM2.LIZJ(java.lang.Object):java.lang.String");
    }

    public static void LIZIZ(Object obj, String str, Map map) {
        ((HashMap) map).put(str, String.valueOf(obj));
    }

    public static VideoInfo LIZ(IVideoModel iVideoModel, int i, String str, boolean z) {
        Resolution resolutionValueOf;
        HashMap map = null;
        if (i >= 0) {
            resolutionValueOf = Resolution.valueOf(i);
        } else {
            resolutionValueOf = null;
        }
        if (!TextUtils.isEmpty(str)) {
            map = new HashMap();
            map.put(32, str);
        }
        return iVideoModel.getVideoInfo(resolutionValueOf, map, z);
    }
}
