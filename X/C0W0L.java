package X;

import Y.ACListenerS21S0200000_8;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0L, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0L extends C0W06 implements C0W0R {
    public CommonItemView c;
    public int d;
    public boolean e;

    @Override // X.C0W0R
    public final void release() {
        this.e = true;
        this.c = null;
    }

    @Override // X.C0W08
    public final boolean isVisible() {
        return ABManager.getInstance().getBooleanValue(true, "enable_friend_game_privacy_setting", 31744, false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W0L.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(int i) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "public";
        if (i == 1) {
            str = "friends";
        } else if (i != 2) {
            str = "public";
        } else {
            str = "private";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        int i2 = this.d;
        if (i2 == 1) {
            str2 = "friends";
        } else if (i2 == 2) {
            str2 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("from_status", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.b.d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_friends_game_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGamePermissionItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGamePermissionItemAction", "mobChangeGamePermissionStatus", "(I)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W0L(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        int iIntValue;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (commonItemView != null) {
            commonItemView.setLeftText(fragmentActivity.getString(R.string.__res_0x7f117e1a));
        }
        this.b.getClass();
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.f12322m;
        lazy.getValue().observe(fragmentActivity, new C0FQ6(new ALambdaS903S0100000_19(this, 627)));
        this.b.getClass();
        Integer value = lazy.getValue().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        this.d = iIntValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final C0W0L c0w0l, View view) {
        int iIntValue;
        Dialog dialog;
        c0w0l.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c0w0l.b.d;
            C820240Vzn.LIZLLL("click_friends_game_privacy", c820250Vzo.LIZ());
            HashMap map = new HashMap();
            map.put("user_type", "user");
            map.put("promote_scene", "official");
            map.put("module_name", "private_rights_game_content");
            map.put("attr", "{}");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_click", map, "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGamePermissionItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGamePermissionItemAction", "reportClickEvent", "()V", "0");
            if (!c0w0l.a.isFinishing()) {
                c0w0l.b.getClass();
                Integer value = PrivacySettingViewModel.f12322m.getValue().getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                c0w0l.d = iIntValue;
                ArrayList arrayList = new ArrayList();
                ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(c0w0l.a, c0w0l.d, arrayList, null, null, null);
                String string = c0w0l.a.getString(R.string.__res_0x7f117e16);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                ACListenerS21S0200000_8 aCListenerS21S0200000_8 = new ACListenerS21S0200000_8(iSettingControlItemDialogCreateSettingControlItemDialog, c0w0l, 40);
                ItemData.Builder builder = new ItemData.Builder();
                String string2 = c0w0l.a.getString(R.string.__res_0x7f117dee);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                builder.withTitle(string2);
                builder.withViewId(R.id.xxh);
                builder.withItemValue(0);
                builder.withItemOnClickListener(aCListenerS21S0200000_8);
                arrayList.add(builder.build());
                ItemData.Builder builder2 = new ItemData.Builder();
                String string3 = c0w0l.a.getString(R.string.__res_0x7f117deb);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                builder2.withTitle(string3);
                builder2.withViewId(R.id.xxo);
                builder2.withItemValue(1);
                builder2.withItemOnClickListener(aCListenerS21S0200000_8);
                arrayList.add(builder2.build());
                ItemData.Builder builder3 = new ItemData.Builder();
                String string4 = c0w0l.a.getString(R.string.__res_0x7f117dec);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                builder3.withTitle(string4);
                String string5 = c0w0l.a.getString(R.string.__res_0x7f117ded);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                builder3.withDec(string5);
                builder3.withViewId(R.id.xxy);
                builder3.withItemOnClickListener(aCListenerS21S0200000_8);
                builder3.withItemValue(2);
                arrayList.add(builder3.build());
                if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                    dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0FUe
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            C0W0L c0w0l2 = this.a;
                            c0w0l2.LIZIZ(c0w0l2.d);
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
                sb.append(c0w0l.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyGamePermissionItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyGamePermissionItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
