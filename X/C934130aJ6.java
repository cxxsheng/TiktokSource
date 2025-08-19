package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934130aJ6 implements NitaViewFactory {
    public static final C934130aJ6 LIZ = new C934130aJ6();

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final String name() {
        if (LIZJ()) {
            return "X2C";
        }
        return "ORIGINAL";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            X.1Ipx r0 = X.C2399611Ipw.LIZ
            boolean r0 = r0.LJIIIIZZ()
            java.lang.String r2 = "live_sdk_view_x2c"
            r5 = 0
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto L7d
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r1 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r1
            if (r1 == 0) goto L7d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L7d
            boolean r0 = r0.booleanValue()
        L29:
            if (r0 == 0) goto L7d
            r2 = 1
            goto L52
        L2d:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto L7d
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r0
            if (r0 == 0) goto L7d
            X.0jhD r1 = r0.LLJJJJ()
            if (r1 == 0) goto L7d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.LIZ(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L7d
            boolean r0 = r0.booleanValue()
            goto L29
        L52:
            java.lang.Class<X.1CQz> r1 = X.C2234501CQz.class
            java.lang.String r0 = "LIZIZ"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Exception -> L71
            r1.setAccessible(r2)     // Catch: java.lang.Exception -> L71
            r0 = 0
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L71
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L71
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L71
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L7d
            r5 = 1
            return r5
        L71:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.l.uti.liv406"
            java.lang.String r2 = "isx2cena2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L7d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C934130aJ6.LIZJ():boolean");
    }

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final View inflate(Context context, ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (LIZJ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, i, new FrameLayout(context), false, -1);
            Intrinsics.checkNotNull(viewLIZIZ);
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
