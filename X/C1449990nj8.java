package X;

import Y.ACListenerS67S1100000_3;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.share.ui.LiveScreenShotShareDialog;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449990nj8 extends BaseStatelessMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, final CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = JSONObjectProtectorUtils.getInt(params, "x");
        int i2 = JSONObjectProtectorUtils.getInt(params, "y");
        int i3 = JSONObjectProtectorUtils.getInt(params, "width");
        int i4 = JSONObjectProtectorUtils.getInt(params, "height");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveScreenShotShareDialog(context, (int) C06SV.LIZ(context.getContext(), i), (int) C06SV.LIZ(context.getContext(), i2), (int) C06SV.LIZ(context.getContext(), i3), (int) C06SV.LIZ(context.getContext(), i4), new InterfaceC1450010njA() { // from class: X.0WVt
            @Override // X.InterfaceC1450010njA
            public final void LIZJ(String channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
            }

            @Override // X.InterfaceC1450010njA
            public final void LIZIZ() {
                C1449990nj8 c1449990nj8 = this.LIZ;
                CallContext callContext = context;
                c1449990nj8.getClass();
                C1449990nj8.LJIIIIZZ(callContext, "", true);
            }

            @Override // X.InterfaceC1450010njA
            public final void LIZ(String channel, String title, String btnText, String packageName) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(btnText, "btnText");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                C1449990nj8 c1449990nj8 = this.LIZ;
                CallContext callContext = context;
                c1449990nj8.getClass();
                if (!StringUtils.isEmpty(channel) && !StringUtils.isEmpty(title) && !StringUtils.isEmpty(btnText) && !StringUtils.isEmpty(packageName)) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(callContext.getContext());
                    builder.LIZ.LIZJ = title;
                    builder.LIZIZ(btnText, new ACListenerS67S1100000_3(callContext, packageName, 0));
                    DialogInterfaceOnClickListenerC828630WVu dialogInterfaceOnClickListenerC828630WVu = new DialogInterface.OnClickListener() { // from class: X.0WVu
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            if (dialogInterface != null) {
                                dialogInterface.dismiss();
                            }
                        }
                    };
                    C828450WVc c828450WVc = builder.LIZ;
                    c828450WVc.LJFF = c828450WVc.LIZ.getText(R.string.__res_0x7f11921e);
                    builder.LIZ.LJI = dialogInterfaceOnClickListenerC828630WVu;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
                }
                C1449990nj8 c1449990nj82 = this.LIZ;
                CallContext callContext2 = context;
                c1449990nj82.getClass();
                C1449990nj8.LJIIIIZZ(callContext2, channel, false);
            }
        }));
        return new JSONObject();
    }

    public static void LJIIIIZZ(CallContext callContext, String str, boolean z) {
        if (Intrinsics.areEqual("qzone", str)) {
            str = "q_zone";
        } else if (Intrinsics.areEqual("weixin_moment", str) || Intrinsics.areEqual("weixin_moments", str)) {
            str = "moments";
        }
        callContext.sendJsEvent("H5_shareCompleted", MapsKt__MapsKt.mapOf(TuplesKt.to("isCancel", Boolean.valueOf(z)), TuplesKt.to("platform", str)));
    }
}
