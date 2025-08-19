package X;

import Y.ACListenerS73S1100000_19;
import Y.ADListenerS707S0100000_19;
import Y.ADListenerS713S0100000_29;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.service.ILegacyBindService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0Vsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815890Vsm {
    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notify_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bond_phone_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bind.BindGuideUtils", "com.ss.android.ugc.aweme.bind.BindGuideUtils", "mobShow", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static boolean LIZIZ(Context context, String str, ADListenerS707S0100000_19 aDListenerS707S0100000_19) {
        ILegacyBindService iLegacyBindServiceLJIIJ;
        C1G9S c1g9sLJI;
        int i;
        if ((context != null && (context instanceof Activity) && ((Activity) context).isFinishing()) || (c1g9sLJI = (iLegacyBindServiceLJIIJ = LegacyBindServiceImpl.LJIIJ()).LJI()) == null) {
            return false;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setIcon(R.drawable.__res_0x7f08245a);
        builder.setTitle(c1g9sLJI.LIZIZ());
        builder.setMessage(c1g9sLJI.LIZ());
        builder.setPositiveButton(context.getString(R.string.__res_0x7f110df4), new ACListenerS73S1100000_19(context, str, 7));
        if ("launch_app".equals(str)) {
            i = R.string.__res_0x7f110df0;
        } else {
            i = R.string.__res_0x7f110cca;
        }
        builder.setNegativeButton(context.getString(i), (DialogInterface.OnClickListener) null);
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS713S0100000_29(aDListenerS707S0100000_19, 7));
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
        LIZ(str);
        if ("launch_app".equals(str)) {
            iLegacyBindServiceLJIIJ.LJIIIZ(false);
            return true;
        }
        return true;
    }
}
