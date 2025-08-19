package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Vzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820290Vzs extends C0W06 {
    public final boolean c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return ABManager.getInstance().getBooleanValue(true, "live_linkmic_weak_distribution_enabled", 31744, true);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820290Vzs.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(String str) {
        boolean z;
        String str2;
        String string;
        String queryParameter;
        PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment = new PrivacyManagerLiveSettingFragment();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (TextUtils.equals(str, "tag_recommend_goods_to_friend_dialog")) {
                if (this.c) {
                    str2 = "click_live_privacy";
                } else {
                    str2 = "click_commerce_privacy";
                }
                C820250Vzo c820250Vzo = new C820250Vzo();
                Bundle extras = this.a.getIntent().getExtras();
                if (extras != null) {
                    string = extras.getString("uri_string");
                } else {
                    string = null;
                }
                Uri uri = Uri.parse(string);
                if (uri == null || (queryParameter = uri.getQueryParameter("enter_from")) == null) {
                    queryParameter = "";
                }
                c820250Vzo.LIZ = queryParameter;
                c820250Vzo.LIZIZ = "homepage_hot";
                C820240Vzn.LIZLLL(str2, c820250Vzo.LIZ());
            }
            Bundle bundle = new Bundle();
            bundle.putString("default_show_dialog", str);
            privacyManagerLiveSettingFragment.setArguments(bundle);
        }
        privacyManagerLiveSettingFragment.u = this.c;
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        fragmentTransactionBeginTransaction.replace(R.id.un6, privacyManagerLiveSettingFragment, (String) null);
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820290Vzs(FragmentActivity fragmentActivity, boolean z) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = z;
    }

    public static void LIZ(C820290Vzs c820290Vzs, View view) {
        String str;
        c820290Vzs.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            if (c820290Vzs.c) {
                str = "click_live_privacy";
            } else {
                str = "click_commerce_privacy";
            }
            C820250Vzo c820250Vzo = new C820250Vzo();
            PrivacySettingViewModel privacySettingViewModel = c820290Vzs.b;
            c820250Vzo.LIZ = privacySettingViewModel.d;
            c820250Vzo.LIZIZ = privacySettingViewModel.e;
            C820240Vzn.LIZLLL(str, c820250Vzo.LIZ());
            c820290Vzs.LIZIZ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820290Vzs.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyLiveItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyLiveItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
