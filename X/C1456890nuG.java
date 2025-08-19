package X;

import Y.ACListenerS554S0100000_30;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456890nuG extends BaseStatefulMethod<C1456900nuH, C1456910nuI> {
    public RoomCenterDialog a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        RoomCenterDialog roomCenterDialog = this.a;
        if (roomCenterDialog != null) {
            roomCenterDialog.dismiss();
        }
        this.a = null;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1456900nuH c1456900nuH, CallContext context) {
        int i;
        String strLIZIZ;
        String strLIZJ;
        String strLIZIZ2;
        C1456900nuH params = c1456900nuH;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(params.LIZJ())) {
            i = 1;
        } else {
            i = 2;
        }
        C1456850nuC c1456850nuC = new C1456850nuC(context.getContext(), i);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a8c;
        c1456860nuD.LJIJI = false;
        if (!TextUtils.isEmpty(params.LIZ())) {
            try {
                byte[] bArrDecode = Base64.decode(params.LIZ(), 0);
                c1456850nuC.LJII(new BitmapDrawable(context.getContext().getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.roo59", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                c1456850nuC.LJII(null);
            }
        } else {
            c1456850nuC.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4));
        }
        if (!TextUtils.isEmpty(params.LJ())) {
            c1456850nuC.LIZ.LJFF = params.LJ();
        }
        if (!TextUtils.isEmpty(params.LIZLLL())) {
            c1456850nuC.LIZ.LJI = params.LIZLLL();
        }
        if (i == 1) {
            if (TextUtils.isEmpty(params.LIZIZ())) {
                strLIZIZ2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            } else {
                strLIZIZ2 = params.LIZIZ();
            }
            c1456850nuC.LJIIIIZZ(strLIZIZ2, new ACListenerS554S0100000_30(this, 44));
        } else {
            if (TextUtils.isEmpty(params.LIZIZ())) {
                strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            } else {
                strLIZIZ = params.LIZIZ();
            }
            c1456850nuC.LIZLLL(strLIZIZ, new ACListenerS554S0100000_30(this, 45));
            if (TextUtils.isEmpty(params.LIZJ())) {
                strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a812);
            } else {
                strLIZJ = params.LIZJ();
            }
            c1456850nuC.LJFF(strLIZJ, new ACListenerS554S0100000_30(this, 46));
            c1456850nuC.LIZ.LJIL = R.style.__res_0x7f120c12;
        }
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        this.a = roomCenterDialogLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(roomCenterDialogLIZ);
    }
}
