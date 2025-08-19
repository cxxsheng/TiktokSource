package X;

import android.content.Context;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.saas.depend.LogoutParam;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0VPA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPA implements InterfaceC801370VOy, C0V2S {
    public final DIContainer a;
    public final C0VPE b = new InterfaceC801350VOw() { // from class: X.0VPE
        public final LogoutParam LIZJ(C0VP6 c0vp6, Object obj) {
            LogoutParam logoutParam;
            C801630VPy c801630VPy = null;
            if (obj instanceof LogoutParam) {
                logoutParam = (LogoutParam) obj;
            } else {
                logoutParam = null;
            }
            if (logoutParam == null) {
                logoutParam = new LogoutParam(this.LIZ.LJJIIZ());
                if (Intrinsics.areEqual("frontier", c0vp6.LIZIZ) || Intrinsics.areEqual("sdk_expired_logout", c0vp6.LIZIZ)) {
                    logoutParam.setKickLogout(true);
                }
            }
            String logoutType = logoutParam.getLogoutType();
            if (logoutType == null || logoutType.length() == 0) {
                logoutParam.setLogoutType(c0vp6.LIZIZ);
            }
            String from = logoutParam.getFrom();
            if (from == null || from.length() == 0) {
                logoutParam.setFrom(c0vp6.LIZ);
            }
            if (obj instanceof C801630VPy) {
                c801630VPy = (C801630VPy) obj;
            }
            C0VPF.LIZ(logoutParam, c801630VPy);
            return logoutParam;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [X.0VPJ] */
        @Override // X.InterfaceC801350VOw
        public final void LIZ(C0VP6 logoutContent, Object obj, final C801270VOo callback) throws Throwable {
            C0VPL c0vplLJJIIJ;
            final C801540VPp c801540VPpLIZ;
            Intrinsics.checkNotNullParameter(logoutContent, "logoutContent");
            Intrinsics.checkNotNullParameter(callback, "callback");
            final LogoutParam logoutParamLIZJ = LIZJ(logoutContent, obj);
            DIContainer dIContainer = this.LIZ.a;
            if (dIContainer != null) {
                C0VD5 c0vd5 = dIContainer.LIZLLL().get(C0VP9.class);
                if (!(c0vd5 instanceof C0VP9)) {
                    c0vd5 = null;
                }
                C0VP9 c0vp9 = (C0VP9) c0vd5;
                if (c0vp9 != null && (c0vplLJJIIJ = c0vp9.LJJIIJ()) != null && (c801540VPpLIZ = c0vplLJJIIJ.LIZ()) != 0) {
                    if (logoutParamLIZJ.isKickLogout() && logoutParamLIZJ.getDialog() != null) {
                        c801540VPpLIZ.LJ(logoutParamLIZJ, new C0VPN() { // from class: X.0VPJ
                            @Override // X.C0VPN
                            public final void onDialogShow() {
                                C0VPK c0vpk = c801540VPpLIZ;
                                final LogoutParam logoutParam = logoutParamLIZJ;
                                final InterfaceC801320VOt interfaceC801320VOt = callback;
                                c0vpk.LIZ(logoutParam, new C0VPM() { // from class: X.0VPI
                                    @Override // X.C0VPM
                                    public final void LIZ(Object obj2, Map requestExtraParams) {
                                        Intrinsics.checkNotNullParameter(requestExtraParams, "requestExtraParams");
                                        ((C801270VOo) interfaceC801320VOt).LIZ(new C0VPG(logoutParam, obj2), requestExtraParams);
                                    }
                                });
                            }
                        });
                    } else {
                        c801540VPpLIZ.LIZ(logoutParamLIZJ, new C0VPM() { // from class: X.0VPH
                            @Override // X.C0VPM
                            public final void LIZ(Object obj2, Map requestExtraParams) {
                                Intrinsics.checkNotNullParameter(requestExtraParams, "requestExtraParams");
                                ((C801270VOo) callback).LIZ(new C0VPG(logoutParamLIZJ, obj2), requestExtraParams);
                            }
                        });
                    }
                }
            }
        }

        @Override // X.InterfaceC801350VOw
        public final void LIZIZ(C0VP6 logoutContent, C798910VFm logoutApiResponse, Object obj) throws JSONException {
            C0VPG c0vpg;
            C0VPL c0vplLJJIIJ;
            C801540VPp c801540VPpLIZ;
            Intrinsics.checkNotNullParameter(logoutContent, "logoutContent");
            Intrinsics.checkNotNullParameter(logoutApiResponse, "logoutApiResponse");
            C0VD5 c0vd5 = null;
            if (obj instanceof C0VPG) {
                c0vpg = (C0VPG) obj;
            } else {
                c0vpg = new C0VPG(LIZJ(logoutContent, obj), null);
            }
            DIContainer dIContainer = this.LIZ.a;
            if (dIContainer != null) {
                C0VD5 c0vd52 = dIContainer.LIZLLL().get(C0VP9.class);
                if (c0vd52 instanceof C0VP9) {
                    c0vd5 = c0vd52;
                }
                C0VP9 c0vp9 = (C0VP9) c0vd5;
                if (c0vp9 != null && (c0vplLJJIIJ = c0vp9.LJJIIJ()) != null && (c801540VPpLIZ = c0vplLJJIIJ.LIZ()) != null) {
                    c801540VPpLIZ.LIZIZ(logoutApiResponse, c0vpg.LIZ, c0vpg.LIZIZ);
                }
            }
        }
    };

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    @Override // X.InterfaceC801370VOy
    public final InterfaceC801350VOw LJIILIIL() {
        return this.b;
    }

    public final String LJJIIZ() {
        C0VPL c0vplLJJIIJ;
        String curUserId;
        IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
        C0VP9 c0vp9 = (C0VP9) IESAccountSaasKit.LIZ(C0VP9.class);
        if (c0vp9 == null || (c0vplLJJIIJ = c0vp9.LJJIIJ()) == null || (curUserId = c0vplLJJIIJ.getCurUserId()) == null) {
            return "";
        }
        return curUserId;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VPE] */
    public C0VPA(DIContainer dIContainer) {
        this.a = dIContainer;
    }

    @Override // X.InterfaceC801370VOy
    public final void LJIJJLI(C0VM3 expiredInfo) {
        C0VPD c0vpdLJIIIIZZ;
        Context applicationContext;
        IBDAccount iBDAccountInstance;
        Intrinsics.checkNotNullParameter(expiredInfo, "expiredInfo");
        if (expiredInfo instanceof C0VPB) {
            C0VPB c0vpb = (C0VPB) expiredInfo;
            String str = c0vpb.LIZ;
            String str2 = c0vpb.LIZIZ;
            String str3 = c0vpb.LIZJ;
            LogoutParam logoutParam = new LogoutParam(LJJIIZ());
            logoutParam.setKickLogout(true);
            TTTokenManager.LJIIJ(logoutParam, str, str2, str3);
            return;
        }
        if (expiredInfo instanceof C0VM1) {
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            C0VP9 c0vp9 = (C0VP9) IESAccountSaasKit.LIZ(C0VP9.class);
            if (c0vp9 == null || (c0vpdLJIIIIZZ = c0vp9.LJIIIIZZ()) == null || (applicationContext = c0vpdLJIIIIZZ.getApplicationContext()) == null || (iBDAccountInstance = BDAccountDelegate.instance(applicationContext)) == null) {
                return;
            }
            iBDAccountInstance.onReceiveLongConnectionMessage(((C0VM1) expiredInfo).LIZ);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @Override // X.InterfaceC801370VOy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logout(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.account.saas.depend.LogoutParam r3 = new com.ss.android.ugc.aweme.account.saas.depend.LogoutParam
            java.lang.String r0 = r4.LJJIIZ()
            r3.<init>(r0)
            r0 = 0
            r3.setKickLogout(r0)
            r3.setLogoutType(r5)
            r3.setFrom(r6)
            com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer r0 = r4.a
            r2 = 0
            if (r0 == 0) goto L3d
            java.util.Map r1 = r0.LIZLLL()
            java.lang.Class<X.0VP9> r0 = X.C0VP9.class
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof X.C0VP9
            if (r0 != 0) goto L27
            r1 = r2
        L27:
            X.0VP9 r1 = (X.C0VP9) r1
            if (r1 == 0) goto L3d
            X.0VPD r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L3d
            android.content.Context r0 = r0.getApplicationContext()
        L35:
            X.0V0J r0 = com.bytedance.sdk.account.impl.BDAccountDelegate.createBDAccountApi(r0)
            r0.LIZIZ(r5, r2, r3, r2)
            return
        L3d:
            r0 = r2
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VPA.logout(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // X.InterfaceC801370VOy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r5, java.util.List r6, X.C801630VPy r7) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.account.saas.depend.LogoutParam r3 = new com.ss.android.ugc.aweme.account.saas.depend.LogoutParam
            java.lang.String r0 = r4.LJJIIZ()
            r3.<init>(r0)
            r0 = 1
            r3.setKickLogout(r0)
            r3.setUrl(r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            if (r6 != 0) goto L18
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L18:
            r0.<init>(r6)
            r3.setHeaders(r0)
            X.C0VPF.LIZ(r3, r7)
            com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer r0 = r4.a
            r2 = 0
            if (r0 == 0) goto L4d
            java.util.Map r1 = r0.LIZLLL()
            java.lang.Class<X.0VP9> r0 = X.C0VP9.class
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof X.C0VP9
            if (r0 != 0) goto L35
            r1 = r2
        L35:
            X.0VP9 r1 = (X.C0VP9) r1
            if (r1 == 0) goto L4d
            X.0VPD r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L4d
            android.content.Context r0 = r0.getApplicationContext()
        L43:
            X.0V0J r1 = com.bytedance.sdk.account.impl.BDAccountDelegate.createBDAccountApi(r0)
            java.lang.String r0 = "sdk_expired_logout"
            r1.LIZIZ(r0, r2, r3, r2)
            return
        L4d:
            r0 = r2
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VPA.LIZJ(java.lang.String, java.util.List, X.0VPy):void");
    }
}
