package X;

import Y.ACListenerS32S0200000_19;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS39S0301000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W21, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W21 extends C0W06 {
    public final CommonItemView c;
    public final String d;
    public int e;

    @Override // X.C0W08
    public final boolean isVisible() {
        return C2253641D2p.LIZIZ.LJJLIIIJL();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W21.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0W21(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        int i;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.d = "privacy_setting";
        if (commonItemView != null) {
            commonItemView.setLeftText(fragmentActivity.getString(R.string.__res_0x7f117e34));
        }
        if (commonItemView != null) {
            if (isVisible()) {
                i = 0;
            } else {
                i = 8;
            }
            commonItemView.setVisibility(i);
        }
        this.b.getClass();
        PrivacySettingViewModel.gl1().observe(fragmentActivity, new C511800JvT(new ALambdaS903S0100000_19(this, 641)));
        String str = this.b.f;
        this.d = str.length() != 0 ? str : "privacy_setting";
        this.b.getClass();
        Integer num = (Integer) PrivacySettingViewModel.gl1().getValue();
        this.e = num != null ? num.intValue() : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C0W21 c0w21, View view) {
        int iIntValue;
        c0w21.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            c2253641D2p.LJJLIIIJJIZ("privacy_setting", c0w21.d, "click");
            if (!c0w21.a.isFinishing()) {
                c2253641D2p.LJJLIIIJILLIZJL("show", c0w21.d);
                c0w21.b.getClass();
                Integer num = (Integer) PrivacySettingViewModel.gl1().getValue();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                c0w21.e = iIntValue;
                ArrayList arrayList = new ArrayList();
                ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(c0w21.a, c0w21.e, arrayList, null, null, null);
                String string = c0w21.a.getString(R.string.__res_0x7f117e35);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                ACListenerS32S0200000_19 aCListenerS32S0200000_19 = new ACListenerS32S0200000_19(c0w21, iSettingControlItemDialogCreateSettingControlItemDialog, 49);
                ItemData.Builder builder = new ItemData.Builder();
                String string2 = c0w21.a.getString(R.string.__res_0x7f117e69);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                builder.withTitle(string2);
                builder.withViewId(R.id.xxr);
                builder.withItemValue(0);
                builder.withItemOnClickListener(aCListenerS32S0200000_19);
                arrayList.add(builder.build());
                ItemData.Builder builder2 = new ItemData.Builder();
                String string3 = c0w21.a.getString(R.string.__res_0x7f117e68);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                builder2.withTitle(string3);
                builder2.withViewId(R.id.xxk);
                builder2.withItemValue(1);
                builder2.withItemOnClickListener(aCListenerS32S0200000_19);
                arrayList.add(builder2.build());
                if (iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) {
                    Dialog dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog;
                    dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0W25
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w21.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyRecommendItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyRecommendItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(int i, String str, String str2) {
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        if (i == 1) {
            str3 = "fans";
        } else {
            str3 = "mutual";
        }
        eventMapBuilderNewBuilder.appendParam("choose_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_range_setting_confirm_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyRecommendItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyRecommendItemAction", "mobRecommendRangeSettingConfirmPopup", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(final ISettingControlItemDialog iSettingControlItemDialog, final View view, final int i) {
        String str;
        String str2;
        if (!(iSettingControlItemDialog instanceof Dialog)) {
            return;
        }
        LIZIZ(i, "show", this.d);
        if (i != 0) {
            if (i != 1) {
                str2 = "";
                str = "";
            } else {
                str = "确认修改为粉丝可见？";
                str2 = "修改后，你的所有推荐内容都会变为粉丝可见";
            }
        } else {
            str = "确认修改为互相关注的人可见？";
            str2 = "修改后，你的所有推荐内容都会变为互相关注的人可见";
        }
        Context context = ((Dialog) iSettingControlItemDialog).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.message(str2);
        duxAlertDialogBuilder.title(str);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.0W24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C0W21.LIZIZ(i, "cancel", this.a.d);
                dialogInterface.dismiss();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认修改", new DialogInterface.OnClickListener() { // from class: X.0W22
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C0W21.LIZIZ(i, "confirm", this.d);
                C0W21 c0w21 = this;
                ISettingControlItemDialog iSettingControlItemDialog2 = iSettingControlItemDialog;
                View view2 = view;
                int i3 = i;
                c0w21.b.al1(i3, "recommend_visibility", new ALambdaS39S0301000_19(iSettingControlItemDialog2, view2, c0w21, i3, 2));
                dialogInterface.dismiss();
                ((Dialog) iSettingControlItemDialog).dismiss();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.show();
    }
}
