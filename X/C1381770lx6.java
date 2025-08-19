package X;

/* renamed from: X.0lx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381770lx6 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        if (r0.isDialogCoverInF2fPage(r1) == true) goto L16;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ() {
        /*
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            boolean r0 = r0.LJIILIIL()
            r3 = 0
            if (r0 != 0) goto Lc
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            return r3
        Lc:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r1 = r0.getCurrentActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L5c
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
        L18:
            r2 = 1
            if (r1 == 0) goto L5e
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.18oD r0 = r0.f2fService()
            r0.f2fService()
            X.0lxD r0 = X.C1381840lxD.LIZ
            boolean r0 = r0.LIZJ(r1)
            if (r0 != 0) goto L35
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateActivity
            if (r0 != 0) goto L35
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
        L32:
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            return r3
        L35:
            androidx.fragment.app.FragmentManager r0 = r1.getSupportFragmentManager()
            if (r0 == 0) goto L5e
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto L5e
            java.lang.Object r1 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L5e
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r3)
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.im.service.service.IExternalContactService r0 = r0.getContactService()
            if (r0 == 0) goto L5e
            boolean r0 = r0.isDialogCoverInF2fPage(r1)
            if (r0 != r2) goto L5e
            goto L32
        L5c:
            r1 = 0
            goto L18
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1381770lx6.LIZ():boolean");
    }
}
