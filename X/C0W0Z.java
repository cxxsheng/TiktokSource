package X;

import Y.ACListenerS32S0200000_19;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0Z, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0Z extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    public final List<C820380W0b> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f117e7a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new C820380W0b(0, "public", string, "", R.id.xx2));
        String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f117e77);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f117e78);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new C820380W0b(1, "private", string2, string3, R.id.xx4));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W0Z.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W0Z(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.r.getValue().observe(fragmentActivity, new C511930Jvg(new ALambdaS903S0100000_19(this, 621)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C0W0Z c0w0z, View view) {
        int iIntValue;
        Dialog dialog;
        c0w0z.getClass();
        ClickUtils.LIZ.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !c0w0z.a.isFinishing()) {
            ArrayList arrayList = new ArrayList();
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            FragmentActivity fragmentActivity = c0w0z.a;
            c0w0z.b.getClass();
            Integer value = PrivacySettingViewModel.r.getValue().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = c2397761Imx.createSettingControlItemDialog(fragmentActivity, iIntValue, arrayList, null, null, null);
            String string = c0w0z.a.getString(R.string.__res_0x7f117e10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
            ACListenerS32S0200000_19 aCListenerS32S0200000_19 = new ACListenerS32S0200000_19(iSettingControlItemDialogCreateSettingControlItemDialog, c0w0z, 51);
            Iterator it = ((ArrayList) c0w0z.LIZIZ()).iterator();
            while (it.hasNext()) {
                C820380W0b c820380W0b = (C820380W0b) it.next();
                ItemData.Builder builder = new ItemData.Builder();
                builder.withTitle(c820380W0b.LIZJ);
                builder.withDec(c820380W0b.LIZLLL);
                builder.withViewId(c820380W0b.LJ);
                builder.withItemOnClickListener(aCListenerS32S0200000_19);
                builder.withItemValue(c820380W0b.LIZ);
                arrayList.add(builder.build());
            }
            if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w0z.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyFansPageItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyFansPageItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
