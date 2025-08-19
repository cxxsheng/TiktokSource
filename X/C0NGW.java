package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGW implements InterfaceC594200NCd {
    static {
        new Object() { // from class: X.0NCX
        };
    }

    @Override // X.InterfaceC594200NCd
    public final boolean checkPluginReady() {
        C2260831DUg.LIZ.getClass();
        if (C2260831DUg.LIZIZ || !C2260831DUg.LIZJ) {
            C2260831DUg.LIZIZ(37, "x_tab_home_page_mall", "check", null, 0L);
        }
        C2260831DUg.LIZIZ = false;
        if (!C01ZB.LIZ) {
            C2260831DUg.LIZ();
        } else {
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.bytedance.android.shopping.lite") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.plugin.veffect_engine") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.live.plugin") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.lynx.svs.impl")) {
                return false;
            }
            C2260831DUg.LIZJ = true;
        }
        return true;
    }

    @Override // X.InterfaceC594200NCd
    public final void LIZ(Context context, final Function2<? super String, ? super Boolean, Unit> onSuccess, final Function2<? super String, ? super Boolean, Unit> onFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        C2260831DUg.LIZ.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C2260831DUg.LIZIZ(37, "x_tab_home_page_mall", "start", null, 0L);
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
        c2219431Bn0.LIZ = context;
        c2219431Bn0.LIZJ = false;
        c2219431Bn0.LIZIZ("m.l.plugin.veffect_engine");
        c2219431Bn0.LIZIZ("m.l.live.plugin");
        c2219431Bn0.LIZIZ("m.l.lynx.svs.impl");
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0NGX
            public final /* synthetic */ int LIZIZ = 37;
            public final /* synthetic */ String LIZJ = "x_tab_home_page_mall";

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String packageName, boolean z) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                C789140Uqj.LIZ(this, str, z, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                C789140Uqj.LIZIZ(this, str, z);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String packageName, boolean z) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C1027220cjF.LIZIZ().reportPluginInstallTime("mall_second_page_plugin", jCurrentTimeMillis2 - jCurrentTimeMillis, true);
                C2260831DUg c2260831DUg = C2260831DUg.LIZ;
                int i = this.LIZIZ;
                String str = this.LIZJ;
                Long lValueOf = Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
                c2260831DUg.getClass();
                C2260831DUg.LIZIZ(i, str, "success", null, lValueOf);
                C2260831DUg.LIZJ = true;
                onSuccess.invoke(packageName, Boolean.valueOf(z));
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z, int i) {
                String str2;
                C2260831DUg c2260831DUg = C2260831DUg.LIZ;
                int i2 = this.LIZIZ;
                String str3 = this.LIZJ;
                Long lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                String strValueOf = String.valueOf(i);
                c2260831DUg.getClass();
                C2260831DUg.LIZIZ(i2, str3, "failed", strValueOf, lValueOf);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                if (i == -10) {
                    str2 = C2260831DUg.LIZLLL;
                } else {
                    str2 = "mall_second_page_plugin";
                }
                iCommerceServiceLIZIZ.reportPluginInstallTime(str2, jCurrentTimeMillis2 - jCurrentTimeMillis, false);
                if (str != null) {
                    onFail.invoke(str, Boolean.valueOf(z));
                }
            }
        };
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }
}
