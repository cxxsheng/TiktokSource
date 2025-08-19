package X;

import Y.AActionS583S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.onekey.LoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VBY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VBY extends BaseAccountFlowFragment {
    public OneLoginPhoneBean L;
    public C0VBZ M;
    public AccountStatusViewDialog N;

    /* renamed from: O, reason: collision with root package name */
    public AccountStatusViewDialog f2329O;
    public long P;
    public boolean Q = true;
    public final LoginDialogFragment R = new LoginDialogFragment();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "OneKeyLoginHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d038c;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        return "halfscreen";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/OneKeyLoginHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OneKeyLoginHalfScreenFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.ONE_KEY_LOGIN_HALF_SCREEN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        Intent intent;
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("need_pause_play", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Intent intent;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("need_pause_play", false);
        }
        getActivity().getWindow().setStatusBarColor(0);
    }

    public final <T extends View> T findViewById(int i) {
        View view;
        if (i == -1 || (view = this.R.getView()) == null) {
            return null;
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message).show();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        OneLoginPhoneBean oneLoginPhoneBean = this.L;
        if (oneLoginPhoneBean != null && extra.optBoolean("flag_id")) {
            NetworkHelper.LJIJI(this, oneLoginPhoneBean).doOnComplete(new AActionS583S0100000_19(this, 39)).LJIIL();
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VBZ] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        this.R.setHalfScreenFragment(this);
        super.onCreate(bundle);
        boolean zLIZ = C0VBE.LIZ();
        this.Q = zLIZ;
        if (!zLIZ) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putBoolean("can_back_to_last_page", false);
            arguments.putBoolean("before_jump_finish_current", true);
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
            notifyResult(arguments, 1);
            return;
        }
        this.M = new C0V1Q() { // from class: X.0VBZ
            @Override // X.C0V1Q
            public final void LIZ(Object obj, C0V1C c0v1c) {
                int i;
                String fromMobLabel;
                OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_method", this.LIZ.getEnterMethod());
                c793650Uy0.LIZIZ(System.currentTimeMillis() - this.LIZ.P, "duration");
                if (oneLoginPhoneBean == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                c793650Uy0.LIZ(i, "with_one_click");
                if (oneLoginPhoneBean == null) {
                    fromMobLabel = "";
                } else {
                    fromMobLabel = oneLoginPhoneBean.getFromMobLabel();
                }
                c793650Uy0.LJFF("carrier", fromMobLabel);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("login_main_pad_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment", "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment$onCreate$2", "onDataGet", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;Lcom/bytedance/sdk/account/platform/base/AuthorizeErrorResponse;)V", "0");
                if (!this.LIZ.isRemoving() && !this.LIZ.isDetached()) {
                    C0VBY c0vby = this.LIZ;
                    if (c0vby.f8385t) {
                        C0X1W.LIZ(c0vby.N);
                        if (oneLoginPhoneBean != null) {
                            C0VBY c0vby2 = this.LIZ;
                            c0vby2.L = oneLoginPhoneBean;
                            c0vby2.updateViewWithPhoneInfo(oneLoginPhoneBean);
                            return;
                        }
                        Bundle arguments2 = this.LIZ.getArguments();
                        if (arguments2 == null) {
                            arguments2 = new Bundle();
                        }
                        C0VBY c0vby3 = this.LIZ;
                        arguments2.putBoolean("can_back_to_last_page", false);
                        arguments2.putBoolean("before_jump_finish_current", true);
                        arguments2.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
                        c0vby3.notifyResult(arguments2, 1);
                    }
                }
            }
        };
        LoginDialogFragment loginDialogFragment = this.R;
        if (loginDialogFragment != null) {
            loginDialogFragment.show(getChildFragmentManager(), "bottom_sheet");
        }
    }

    public final void updateViewWithPhoneInfo(OneLoginPhoneBean oneLoginPhoneBean) {
        AccountPrivacyView accountPrivacyView;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        C0VLS.LIZ.getClass();
        HashMap<String, String> mapLIZ = C0VLS.LIZ(oneLoginPhoneBean);
        mapLIZ.put("carrier_one_click_other_phone_show", ProfileManager.VERSION);
        appendCommonParams(c793650Uy0, mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment", "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHalfScreenFragment", "updateViewWithPhoneInfo", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;)V", "0");
        View viewFindViewById = findViewById(R.id.one_key_login_group);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        TextView textView = (TextView) findViewById(R.id.one_key_login_phone_number);
        if (textView != null) {
            textView.setText(oneLoginPhoneBean.getMobile());
        }
        View viewFindViewById2 = findViewById(R.id.one_key_login);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setEnabled(true);
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) findViewById(R.id.one_key_login_other_phone_login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(true);
        }
        TextView textView2 = (TextView) findViewById(R.id.one_key_login_authentication_title);
        if (textView2 != null) {
            String from = oneLoginPhoneBean.getFrom();
            Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
            textView2.setText(C797760VBb.LIZ(from));
        }
        Context context = getContext();
        if (context != null && (accountPrivacyView = (AccountPrivacyView) findViewById(R.id.one_key_login_privacy_view)) != null) {
            Lazy lazy = AccountSpannableFactory.LIZ;
            String from2 = oneLoginPhoneBean.getFrom();
            Intrinsics.checkNotNullExpressionValue(from2, "getFrom(...)");
            String strLIZ = C797760VBb.LIZ(from2);
            C0VMS.LIZIZ();
            accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJI(context, strLIZ, 120));
        }
    }
}
