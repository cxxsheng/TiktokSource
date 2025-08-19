package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_widget_update_time")
/* renamed from: X.0I3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464660I3x {
    public static boolean LIZ;

    public static long LIZIZ() {
        try {
            return ABManager.getInstance().getLongValue(true, "search_widget_update_time", 31744, -1L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.ex.sea251", "guti", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[PHI: r5
      0x003c: PHI (r5v1 long) = (r5v0 long), (r5v5 long) binds: [B:7:0x0032, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZ(com.example.ug.explore.api.widget.AppWidgetKey r7) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
            r0.getClass()
            com.example.ug.explore.api.widget.utils.InstallStatusUtil r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
            r0.getClass()
            boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r7)
            r5 = -1
            if (r0 != 0) goto L2a
            X.0I3G r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ()
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            r1.getClass()
            X.C0I3G.LIZIZ(r0, r7)
            return r5
        L2a:
            long r3 = LIZIZ()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L3c
            long r5 = LIZIZ()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4c
        L3c:
            X.0I3G r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ()
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            r1.getClass()
            X.C0I3G.LIZIZ(r0, r7)
        L4c:
            r0 = 60
            long r0 = (long) r0
            long r5 = r5 * r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r5 = r5 * r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C464660I3x.LIZ(com.example.ug.explore.api.widget.AppWidgetKey):long");
    }
}
