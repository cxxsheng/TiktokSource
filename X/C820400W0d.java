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

/* renamed from: X.0W0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820400W0d extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    public final int LIZIZ() {
        this.b.getClass();
        Integer value = PrivacySettingViewModel.q.getValue().getValue();
        if (value != null) {
            return value.intValue();
        }
        return 1;
    }

    public final List<C820380W0b> LIZJ() {
        ArrayList arrayList = new ArrayList();
        if (!C233500oU.LIZ() || LIZIZ() == 0) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117e7a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new C820380W0b(0, "public", string, "", R.id.xx2));
        }
        if (C233500oU.LIZ() || LIZIZ() == 2) {
            arrayList.add(new C820380W0b(2, "mutual_follow", "互关的人可见", "", R.id.xx3));
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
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
            OperateMonitor.onClick(view, C820400W0d.class.getName());
            LIZ(this, view);
        }
    }

    public final C820380W0b LIZLLL(int i) {
        C820380W0b next;
        Iterator<C820380W0b> it = LIZJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (i == next.LIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C820380W0b c820380W0b = next;
        if (c820380W0b == null) {
            return new C820380W0b(-1, "", "", "", 0);
        }
        return c820380W0b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820400W0d(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.q.getValue().observe(fragmentActivity, new C511940Jvh(new ALambdaS903S0100000_19(this, 622)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C820400W0d c820400W0d, View view) {
        Dialog dialog;
        c820400W0d.getClass();
        ClickUtils.LIZ.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c820400W0d.b.d;
            C820240Vzn.LIZLLL("click_follow_n_fans_list_privacy", c820250Vzo.LIZ());
            if (!c820400W0d.a.isFinishing()) {
                ArrayList arrayList = new ArrayList();
                ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(c820400W0d.a, c820400W0d.LIZIZ(), arrayList, null, null, null);
                String string = c820400W0d.a.getString(R.string.__res_0x7f117e13);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                ACListenerS32S0200000_19 aCListenerS32S0200000_19 = new ACListenerS32S0200000_19(iSettingControlItemDialogCreateSettingControlItemDialog, c820400W0d, 52);
                Iterator it = ((ArrayList) c820400W0d.LIZJ()).iterator();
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
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820400W0d.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyFollowListItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyFollowListItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
