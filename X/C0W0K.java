package X;

import Y.ACListenerS21S0200000_8;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingSwitchTitle;
import com.ss.android.ugc.aweme.setting.ui.action.MateAddPermissionItemAction$1;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0K extends C0W06 {
    public final CommonItemView c;
    public final MateAddPermissionSettingManager d;

    @Override // X.C0W08
    public final boolean isVisible() {
        this.d.getClass();
        return MateAddPermissionSettingManager.LIZLLL();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W0K.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W0K(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        LifecycleCoroutineScope coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
        this.d = MateAddPermissionSettingManager.LIZ;
        coroutineScope.launchWhenCreated(new MateAddPermissionItemAction$1(this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C0W0K c0w0k, View view) {
        Dialog dialog;
        c0w0k.getClass();
        ClickUtils.LIZ.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            c0w0k.d.getClass();
            if (((Number) MateAddPermissionSettingManager.LIZJ().getValue()).intValue() == -1) {
                DuxToastV2.INSTANCE.LJFF(c0w0k.a, new DuxToastContent.DuxToastTextContent("网络失败，请稍后再试"), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c0w0k.b.d);
                eventMapBuilderNewBuilder.appendParam("previous_page", c0w0k.b.e);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_friend_adding_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.MateAddPermissionItemAction", "com.ss.android.ugc.aweme.setting.ui.action.MateAddPermissionItemAction", "mobClickFriendAddingSetting", "()V", "0");
                if (!c0w0k.a.isFinishing()) {
                    ArrayList arrayList = new ArrayList();
                    C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                    FragmentActivity fragmentActivity = c0w0k.a;
                    c0w0k.d.getClass();
                    ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = c2397761Imx.createSettingControlItemDialog(fragmentActivity, ((Number) MateAddPermissionSettingManager.LIZJ().getValue()).intValue(), arrayList, null, null, null);
                    iSettingControlItemDialogCreateSettingControlItemDialog.setHeader((String) MateAddPermissionSettingSwitchTitle.LIZ.getValue());
                    ACListenerS21S0200000_8 aCListenerS21S0200000_8 = new ACListenerS21S0200000_8(iSettingControlItemDialogCreateSettingControlItemDialog, c0w0k, 41);
                    c0w0k.d.getClass();
                    List listLIZIZ = MateAddPermissionSettingManager.LIZIZ();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    Iterator it = ((ArrayList) listLIZIZ).iterator();
                    while (it.hasNext()) {
                        C373360Edf c373360Edf = (C373360Edf) it.next();
                        ItemData.Builder builder = new ItemData.Builder();
                        builder.withTitle(c373360Edf.LIZJ);
                        builder.withViewId(c373360Edf.LIZLLL);
                        builder.withItemValue(c373360Edf.LIZ);
                        builder.withItemOnClickListener(aCListenerS21S0200000_8);
                        arrayList2.add(builder.build());
                    }
                    arrayList.addAll(arrayList2);
                    if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w0k.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.MateAddPermissionItemAction", "com_ss_android_ugc_aweme_setting_ui_action_MateAddPermissionItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
