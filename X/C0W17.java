package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ab.CanBeSearchedByStrangersDialogContent;
import com.ss.android.ugc.aweme.setting.ab.CanBeSearchedByStrangersDialogSwitch;
import com.ss.android.ugc.aweme.setting.ab.CanBeSearchedByStrangersDialogTitle;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W17, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W17 extends C0W06 {
    public final CommonItemView c;
    public Integer d;

    @Override // X.C0W08
    public final boolean isVisible() {
        boolean zLJJII = C205139158s.LIZIZ.LJJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isVisible: result=");
        sb.append(zLJJII);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("FindMyWayCanBeSearchedByStrangersItemAction", msg);
        return zLJJII;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W17.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W17(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.K.getValue().observe(fragmentActivity, new C511820JvV(new ALambdaS903S0100000_19(this, 605)));
        String stringValue = SettingsManager.getInstance().getStringValue("can_be_searched_by_not_follow_title", "");
        if (stringValue != null && stringValue.length() != 0 && commonItemView != null) {
            commonItemView.setLeftTextOnly(stringValue);
        }
    }

    public static void LIZ(C0W17 c0w17, View view) {
        String simpleName;
        boolean z;
        int i;
        boolean z2;
        c0w17.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (c0w17.d == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, c0w17.a, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                C0W28.LIZ(c0w17.b.d, "hide_search_stranger");
            } else {
                boolean z3 = true;
                if (C805902yc.LIZ()) {
                    C820250Vzo c820250Vzo = new C820250Vzo();
                    PrivacySettingViewModel privacySettingViewModel = c0w17.b;
                    c820250Vzo.LIZ = privacySettingViewModel.d;
                    c820250Vzo.LIZIZ = privacySettingViewModel.e;
                    C820240Vzn.LIZLLL("click_unfollow_searched", c820250Vzo.LIZ());
                } else {
                    C820250Vzo c820250Vzo2 = new C820250Vzo();
                    c820250Vzo2.LIZ = c0w17.b.d;
                    CommonItemView commonItemView = c0w17.c;
                    if (commonItemView != null && commonItemView.LJIIIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c820250Vzo2.LIZJ = Boolean.valueOf(z);
                    C820240Vzn.LIZLLL("click_appear_in_search", c820250Vzo2.LIZ());
                }
                if (!c0w17.a.isFinishing()) {
                    C1464905hc c1464905hc = new C1464905hc((String) CanBeSearchedByStrangersDialogTitle.LIZ.getValue());
                    c1464905hc.LIZIZ = (String) CanBeSearchedByStrangersDialogContent.LIZ.getValue();
                    c1464905hc.LIZLLL((String) CanBeSearchedByStrangersDialogSwitch.LIZ.getValue());
                    if (C805902yc.LIZ()) {
                        i = R.drawable.__res_0x7f084e65;
                    } else {
                        i = R.drawable.__res_0x7f08585a;
                    }
                    c1464905hc.LIZJ(i);
                    c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                    c0w17.b.getClass();
                    Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.K;
                    Integer value = lazy.getValue().getValue();
                    if (value != null && value.intValue() == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c1464905hc.LJIIJ = z2;
                    c0w17.b.getClass();
                    Integer value2 = lazy.getValue().getValue();
                    if (value2 == null || value2.intValue() != 0) {
                        z3 = false;
                    }
                    c1464905hc.LJIIIZ = z3;
                    c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(469);
                    c1464905hc.LJI = new ALambdaS903S0100000_19(c0w17, 606);
                    C0W1G c0w1gLIZ = c1464905hc.LIZ();
                    FragmentManager supportFragmentManager = c0w17.a.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    c0w1gLIZ.showDialog(supportFragmentManager, "tag_can_be_searched_bt_strangers_dialog");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w17.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.FindMyWayCanBeSearchedByStrangersItemAction", "com_ss_android_ugc_aweme_setting_ui_action_FindMyWayCanBeSearchedByStrangersItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
