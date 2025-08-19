package X;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEU, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEU implements C1BRG {
    public final FragmentActivity LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public C1DEZ LJIIIZ;
    public final IHomePageRouteService LJIIJ;
    public final InterfaceC1146810fq8 LJIIJJI;
    public final C1DEY LJIIL;
    public final HomePageTabsOnSelectManager LJIILIIL;
    public IRouteListener LJIILJJIL;
    public final C1DEX LJIILL;
    public final C1DEW LJIILLIIL;
    public final C1DEV LJIIZILJ;

    @Override // X.C1BRG
    public final void onClear() {
        this.LJIILJJIL = null;
        AccountProxyService.get().removeLoginOrLogoutListener(this.LJIILL);
        this.LJIILIIL.LIZ();
        this.LJIIJ.removeRouteListener(this.LJIIZILJ);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1DEX] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1DEW] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1DEV] */
    public C1DEU(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = "HomePageGenericLandingManager";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        C0M1D.LIZ(activity);
        AbstractC21647719h2.w.getClass();
        C565630M0g.LIZ(activity);
        this.LJIIJ = HomePageRouteServiceImpl.LJIIIIZZ();
        C788130Up6.LIZ.getClass();
        this.LJIIJJI = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, activity);
        this.LJIIL = new C1DEY(activity);
        this.LJIILIIL = new HomePageTabsOnSelectManager(activity);
        this.LJIILL = new IAccountService.ILoginOrLogoutListener() { // from class: X.1DEX
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "HomePageGenericLandingManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                int i3;
                if (z) {
                    C1BSE.LIZ(this.a.LIZIZ, "onAccountChange");
                    C20301014Ov c20301014OvLIZ = this.a.LJIIL.LIZ();
                    C1DEU c1deu = this.a;
                    String str = c1deu.LIZLLL;
                    String str2 = c1deu.LJ;
                    String str3 = c1deu.LIZJ;
                    if (c20301014OvLIZ.LIZJ <= 0 && c20301014OvLIZ.LIZ <= 0) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    boolean z2 = c20301014OvLIZ.LIZLLL;
                    C1BQN.LIZJ(i3, z2 ? 1 : 0, c20301014OvLIZ.LIZIZ, 1, str, str2, str3, "", c1deu.LJII);
                    AccountProxyService.get().removeLoginOrLogoutListener(this);
                    this.a.LJIILIIL.LIZ();
                }
            }
        };
        this.LJIILLIIL = new InterfaceC2209351BSg() { // from class: X.1DEW
            @Override // X.InterfaceC2209351BSg
            public final void LIZ(String str) {
                int i;
                String str2 = str;
                if (Intrinsics.areEqual(str2, this.LIZ.LIZJ)) {
                    String str3 = this.LIZ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tab onSelect,the same tabId ");
                    sb.append(str2);
                    ALog.i(str3, StringBuilderCache.release(sb));
                    return;
                }
                String str4 = this.LIZ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("leave landing tab, from tabId:");
                sb2.append(this.LIZ.LIZJ);
                sb2.append(",to tabId ");
                sb2.append(str2);
                ALog.i(str4, StringBuilderCache.release(sb2));
                C20301014Ov c20301014OvLIZ = this.LIZ.LJIIL.LIZ();
                C1DEU c1deu = this.LIZ;
                String str5 = c1deu.LIZLLL;
                String str6 = c1deu.LJ;
                String str7 = c1deu.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                if (c20301014OvLIZ.LIZJ <= 0 && c20301014OvLIZ.LIZ <= 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                boolean z = c20301014OvLIZ.LIZLLL;
                C1BQN.LIZJ(i, z ? 1 : 0, c20301014OvLIZ.LIZIZ, 0, str5, str6, str7, str2, c1deu.LJII);
                AccountProxyService.get().removeLoginOrLogoutListener(this.LIZ.LJIILL);
                this.LIZ.LJIILIIL.LIZ();
            }
        };
        this.LJIIZILJ = new IRouteListener() { // from class: X.1DEV
            /* JADX WARN: Removed duplicated region for block: B:13:0x009e A[PHI: r15
              0x009e: PHI (r15v3 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String) binds: [B:12:0x009c, B:10:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x00a4 A[PHI: r15
              0x00a4: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:12:0x009c, B:14:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.String r20, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener.SuccessType r21) throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 270
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DEV.onSuccess(java.lang.String, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener$SuccessType):void");
            }

            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            public final void Lx(Bundle params, String tabId, String scene) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(params, "params");
                C1013620cNJ.LIZ(tabId, scene, params);
                String str = this.a.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startRoute, targetId:");
                sb.append(tabId);
                sb.append(", scene:");
                sb.append(scene);
                C1BSE.LIZ(str, StringBuilderCache.release(sb));
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0063 A[PHI: r10
              0x0063: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:7:0x005b, B:9:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x005d A[PHI: r10
              0x005d: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:7:0x005b, B:5:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFailed(java.lang.String r15, java.lang.String r16, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener.FailType r17) {
                /*
                    r14 = this;
                    java.lang.String r0 = "tabId"
                    r4 = r15
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "url"
                    r6 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "type"
                    r1 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    X.1DEU r0 = r14.a
                    java.lang.String r3 = r0.LIZIZ
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "landing tab is false,reason is "
                    r2.append(r0)
                    java.lang.String r0 = r1.getValue()
                    r2.append(r0)
                    java.lang.String r0 = ", tabId:"
                    r2.append(r0)
                    r2.append(r4)
                    java.lang.String r0 = ", url:"
                    r2.append(r0)
                    r2.append(r6)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    X.C1BSE.LIZ(r3, r0)
                    X.1DEU r0 = r14.a
                    java.lang.String r2 = r0.LIZLLL
                    java.lang.String r3 = r0.LJ
                    java.lang.String r5 = r0.LJII
                    r7 = 1
                    java.lang.String r8 = r1.getValue()
                    X.1DEU r0 = r14.a
                    java.lang.String r9 = r0.LJIIIIZZ
                    X.1DEZ r0 = r0.LJIIIZ
                    java.lang.String r12 = ""
                    if (r0 == 0) goto L5a
                    java.lang.String r10 = r0.LJI
                    if (r10 != 0) goto L5d
                L5a:
                    r10 = r12
                    if (r0 == 0) goto L63
                L5d:
                    java.lang.String r11 = r0.LIZLLL()
                    if (r11 != 0) goto L64
                L63:
                    r11 = r12
                L64:
                    X.1DEU r0 = r14.a
                    X.1DEZ r0 = r0.LJIIIZ
                    if (r0 == 0) goto L71
                    java.lang.String r0 = r0.LJ()
                    if (r0 == 0) goto L71
                    r12 = r0
                L71:
                    X.1DEU r0 = r14.a
                    X.1DEZ r0 = r0.LJIIIZ
                    r13 = 0
                    if (r0 == 0) goto L7c
                    java.util.Map r13 = r0.LIZ()
                L7c:
                    X.C1BQQ.LIZ(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                    X.1DEU r0 = r14.a
                    com.ss.android.ugc.aweme.homepage.land.router.IRouteListener r0 = r0.LJIILJJIL
                    if (r0 == 0) goto L88
                    r0.onFailed(r4, r6, r1)
                L88:
                    X.1DEU r1 = r14.a
                    r0 = 0
                    r1.LJIILJJIL = r0
                    com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r1.LJIIJ
                    r0.removeRouteListener(r14)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DEV.onFailed(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener$FailType):void");
            }
        };
    }

    @Override // X.C1BRG
    public final void LIZ(String landTabSchema, IRouteListener outerListener) {
        Intrinsics.checkNotNullParameter(landTabSchema, "landTabSchema");
        Intrinsics.checkNotNullParameter(outerListener, "outerListener");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start landing strategy,landTabSchema is ");
        sb.append(landTabSchema);
        sb.append(", scene:");
        sb.append("cold_landing");
        C1BSE.LIZ(str, StringBuilderCache.release(sb));
        this.LJIILJJIL = outerListener;
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "route_scene", "cold_landing");
        Uri uri = Uri.parse(landTabSchema);
        String queryParameter = uri.getQueryParameter("tabid");
        String str2 = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        this.LIZJ = queryParameter;
        String queryParameter2 = uri.getQueryParameter("enter_from");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        this.LIZLLL = queryParameter2;
        String queryParameter3 = uri.getQueryParameter("enter_method");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        this.LJ = queryParameter3;
        String queryParameter4 = uri.getQueryParameter("url");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        this.LJI = queryParameter4;
        String queryParameter5 = uri.getQueryParameter("activityid");
        if (queryParameter5 != null) {
            str2 = queryParameter5;
        }
        this.LJII = str2;
        this.LJIIIIZZ = "cold_landing";
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            Intrinsics.checkNotNull(str3);
            FragmentBundleDataDelegateKt.put(bundle, str3, uri.getQueryParameter(str3));
        }
        FragmentBundleDataDelegateKt.put(bundle, "hp_original_uri", landTabSchema);
        C1BQQ.LIZIZ(this.LIZJ, this.LJI, this.LIZLLL, this.LJ, "", "", "", "", MapsKt__MapsKt.emptyMap());
        InterfaceC1146810fq8 interfaceC1146810fq8 = this.LJIIJJI;
        if (interfaceC1146810fq8 != null) {
            this.LJIIJ.LJFF(this.LIZ, this.LJIIZILJ);
            interfaceC1146810fq8.z81(bundle, this.LIZ);
        }
    }
}
