package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* renamed from: X.0gay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175850gay {
    public final FragmentActivity LIZ;
    public final DmtTabLayout LIZIZ;
    public final SearchResultParam LIZJ;
    public final C1176010gbE LIZLLL;
    public AbstractC1175840gax LJ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1175850gay(androidx.fragment.app.FragmentActivity r8, com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r9, com.ss.android.ugc.aweme.search.model.SearchResultParam r10) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "tabLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r7.<init>()
            r7.LIZ = r8
            r7.LIZIZ = r9
            r7.LIZJ = r10
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchTabHeaderConfigExp.LIZIZ
            java.lang.Object r4 = r0.getValue()
            X.0gbE r4 = (X.C1176010gbE) r4
            r7.LIZLLL = r4
            com.ss.android.ugc.aweme.framework.services.ServiceManager r2 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService> r1 = com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService.class
            java.lang.String r0 = r4.LIZIZ()
            java.lang.Object r3 = r2.getService(r1, r0)
            com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService r3 = (com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService) r3
            r2 = 0
            if (r3 == 0) goto L45
            java.lang.String[] r1 = r3.LIZIZ()
            if (r1 == 0) goto L45
            java.lang.String r0 = r4.LIZIZ()
            boolean r1 = kotlin.collections.ArraysKt.contains(r1, r0)
            r0 = 1
            if (r1 != r0) goto L45
        L41:
            r5 = 0
            if (r0 == 0) goto La9
            goto L47
        L45:
            r0 = 0
            goto L41
        L47:
            java.lang.Class r1 = r3.LIZ()     // Catch: java.lang.Exception -> L5c
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L5c
            java.lang.reflect.Constructor r1 = r1.getConstructor(r0)     // Catch: java.lang.Exception -> L5c
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L5c
            java.lang.Object r6 = r1.newInstance(r0)     // Catch: java.lang.Exception -> L5c
            X.0gax r6 = (X.AbstractC1175840gax) r6     // Catch: java.lang.Exception -> L5c
            if (r6 == 0) goto La9
            goto L6e
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ui.tab.he.SearchTabHeaderHelper"
            java.lang.String r2 = "generateModuleByExp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "SearchTabHeaderHelper"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
            goto La9
        L6e:
            X.0gaz r4 = new X.0gaz
            androidx.fragment.app.FragmentActivity r3 = r7.LIZ
            X.0gbE r0 = r7.LIZLLL
            java.lang.String r2 = r0.LIZ()
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r1 = r7.LIZIZ
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r7.LIZJ
            r4.<init>(r3, r2, r1, r0)
            r6.LIZJ = r4
            android.view.View r2 = r6.LIZIZ()
            r6.LIZ = r2
            if (r2 == 0) goto L93
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 4534(0x11b6, float:6.353E-42)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L93:
            X.0gaz r0 = r6.LIZJ
            if (r0 == 0) goto Lb7
            androidx.fragment.app.FragmentActivity r0 = r0.LIZ
        L99:
            boolean r0 = X.C0ZDO.LIZ(r0)
            if (r0 == 0) goto La3
            X.0gbV r5 = r6.LIZJ()
        La3:
            r6.LIZIZ = r5
            r6.LJ()
            r5 = r6
        La9:
            r7.LJ = r5
            if (r5 == 0) goto Lb6
            android.view.View r1 = r5.LIZ
            if (r1 == 0) goto Lb6
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r7.LIZIZ
            r0.setLeftView(r1)
        Lb6:
            return
        Lb7:
            r0 = r5
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1175850gay.<init>(androidx.fragment.app.FragmentActivity, com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, com.ss.android.ugc.aweme.search.model.SearchResultParam):void");
    }
}
