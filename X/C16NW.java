package X;

import Y.ACListenerS562S0100000_42;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.16NW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16NW extends OnPermissionResult {
    public final /* synthetic */ C16NZ LIZ;
    public final /* synthetic */ C16NV LIZIZ;

    @Override // com.bytedance.android.ug.OnPermissionResult
    public final void onSuccess() {
        ((C16NY) this.LIZ).LIZ();
    }

    @Override // com.bytedance.android.ug.OnPermissionResult
    public final void onFailed() {
        C16NV c16nv = ((C16NY) this.LIZ).LIZIZ;
        c16nv.LIZLLL(-1, c16nv.b);
        c16nv.LIZIZ("downloadCardAD", c16nv.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(this.LIZIZ.c, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, null, R.string.__res_0x7f111e64, new ACListenerS562S0100000_42(this, 16)));
    }

    public C16NW(C16NV c16nv, C16NY c16ny) {
        this.LIZIZ = c16nv;
        this.LIZ = c16ny;
    }
}
