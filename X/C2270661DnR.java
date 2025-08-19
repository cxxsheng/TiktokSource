package X;

import Y.AObjectS139S0000000_49;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.1DnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270661DnR {
    public static final C2270661DnR LIZ = new C2270661DnR();

    public final void LIZ(Context context) {
        final IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS139S0000000_49(0))).booleanValue() && (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.needUpgradePlugin("com.ss.android.ies.live.liveresource")) {
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZ = context;
            c2219431Bn0.LIZIZ = "com.ss.android.ies.live.liveresource";
            c2219431Bn0.LIZJ = true;
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1DnQ
                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str, boolean z, int i) {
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
                public final void onFailed(String str, boolean z) {
                    this.LIZIZ.getClass();
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str, boolean z) {
                    iPluginServiceCreateIPluginServicebyMonsterPlugin.loadLibrary("com.ss.android.ies.live.liveresource", "livestream");
                    this.LIZIZ.getClass();
                }
            };
            iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
        }
    }
}
