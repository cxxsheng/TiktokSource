package X;

import Y.ACListenerS542S0100000_15;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.base.AlertResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415620mph extends AbstractC1411850mjc<C1415630mpi, AlertResultModel> {
    public boolean a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.a = true;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int i;
        String strLIZIZ;
        String strLIZ;
        String strLIZIZ2;
        String strLIZ2;
        C1415630mpi params = (C1415630mpi) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(params.LIZ()) && !TextUtils.isEmpty(params.LIZIZ())) {
            i = 2;
        } else {
            i = 1;
        }
        C1456850nuC c1456850nuC = new C1456850nuC(context.getContext(), i);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJI = false;
        if (!TextUtils.isEmpty(params.LIZLLL())) {
            c1456850nuC.LIZ.LJFF = params.LIZLLL();
        }
        if (!TextUtils.isEmpty(params.LIZJ())) {
            c1456850nuC.LIZ.LJI = params.LIZJ();
        }
        if (!TextUtils.isEmpty(params.LIZ()) && !TextUtils.isEmpty(params.LIZIZ())) {
            if (TextUtils.isEmpty(params.LIZIZ())) {
                strLIZIZ2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            } else {
                strLIZIZ2 = params.LIZIZ();
            }
            c1456850nuC.LIZLLL(strLIZIZ2, new ACListenerS542S0100000_15(this, 0));
            if (TextUtils.isEmpty(params.LIZ())) {
                strLIZ2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a812);
            } else {
                strLIZ2 = params.LIZ();
            }
            c1456850nuC.LJFF(strLIZ2, new ACListenerS542S0100000_15(this, 1));
            c1456850nuC.LIZ.LJIL = R.style.__res_0x7f120c12;
        } else if (!TextUtils.isEmpty(params.LIZ())) {
            if (TextUtils.isEmpty(params.LIZ())) {
                strLIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119a57);
            } else {
                strLIZ = params.LIZ();
            }
            c1456850nuC.LJIIIIZZ(strLIZ, new ACListenerS542S0100000_15(this, 2));
        } else if (!TextUtils.isEmpty(params.LIZIZ())) {
            if (TextUtils.isEmpty(params.LIZIZ())) {
                strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119a57);
            } else {
                strLIZIZ = params.LIZIZ();
            }
            c1456850nuC.LJIIIIZZ(strLIZIZ, new ACListenerS542S0100000_15(this, 3));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c1456850nuC.LIZ());
    }
}
