package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.authorize.VerifyActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0VG7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VG7 extends BaseAccountFlowFragment implements View.OnClickListener {
    public static final /* synthetic */ int S = 0;
    public DmtEditText L;
    public DmtTextView M;
    public DmtButton N;

    /* renamed from: O, reason: collision with root package name */
    public DmtStatusView f2331O;
    public DmtTextView P;
    public String Q;
    public String R;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "VerifyIDCardFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03ac;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/authorize/VerifyIDCardFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifyIDCardFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.VERIFY_ID_CARD.getValue());
    }

    public final int ZV() {
        if (getActivity() instanceof VerifyActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.VerifyActivity");
            Integer num = ((VerifyActivity) activity).h;
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        return -1;
    }

    public final void aW() {
        DmtStatusView dmtStatusView = this.f2331O;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(8);
        DmtStatusView dmtStatusView3 = this.f2331O;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        dmtStatusView2.reset();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        DmtEditText dmtEditText = this.L;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEtPassport");
            dmtEditText = null;
        }
        IBinder windowToken = dmtEditText.getWindowToken();
        Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
        IV(windowToken);
        C0VHW.LIZ().LIZIZ(new C799310VHa(null, 0, ZV(), this.R));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
            return true;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            YV(this, view);
        } else {
            OperateMonitor.onClick(view, C0VG7.class.getName());
            YV(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtTextView dmtTextView = this.P;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(0);
        DmtTextView dmtTextView3 = this.P;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setText(message);
    }

    public static void YV(final C0VG7 c0vg7, View view) {
        boolean z;
        c0vg7.getClass();
        if (view != null && view.getId() == R.id.bmt) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            c0vg7.aW();
            DmtStatusView dmtStatusView = c0vg7.f2331O;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.showLoading();
            String strLIZLLL = C800460VLl.LIZLLL();
            DmtEditText dmtEditText = c0vg7.L;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEtPassport");
                dmtEditText = null;
            }
            Futures.addCallback(AccountApiInModule.LIZIZ.verifyVerifyInfo(strLIZLLL, "id_number", String.valueOf(dmtEditText.getText()), c0vg7.Q), new AbstractC555901zO() { // from class: X.0VG9
                @Override // com.google.common.util.concurrent.FutureCallback
                public final void onFailure(Throwable t2) {
                    String string;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (this.LIZ.getActivity() == null) {
                        return;
                    }
                    this.LIZ.aW();
                    C0VG7 c0vg72 = this.LIZ;
                    Context context = c0vg72.getContext();
                    if (context == null || (string = context.getString(R.string.network_unavailable)) == null) {
                        string = "";
                    }
                    c0vg72.showErrorToast(string);
                }

                @Override // X.AbstractC555901zO
                public final void LIZ(JSONObject jSONObject) {
                    if (this.LIZ.getActivity() != null) {
                        this.LIZ.aW();
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        int iOptInt = jSONObjectOptJSONObject.optInt("error_code");
                        String strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC);
                        if (10003 == iOptInt) {
                            C0VHW.LIZ().LIZIZ(new C799310VHa(null, 0, this.LIZ.ZV(), this.LIZ.R));
                            Intent intent = new Intent();
                            intent.putExtra("error_code", iOptInt);
                            FragmentActivity activity = this.LIZ.getActivity();
                            Intrinsics.checkNotNull(activity);
                            activity.setResult(0, intent);
                            FragmentActivity activity2 = this.LIZ.getActivity();
                            Intrinsics.checkNotNull(activity2);
                            activity2.finish();
                            return;
                        }
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        C0VG7 c0vg72 = this.LIZ;
                        Intrinsics.checkNotNull(strOptString);
                        c0vg72.showErrorToast(strOptString);
                    }
                }

                @Override // X.AbstractC555901zO
                public final void LIZIZ(JSONObject result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (this.LIZ.getActivity() == null) {
                        return;
                    }
                    this.LIZ.aW();
                    C0VHW.LIZ().LIZIZ(new C799310VHa(null, -1, this.LIZ.ZV(), this.LIZ.R));
                    FragmentActivity activity = this.LIZ.getActivity();
                    Intrinsics.checkNotNull(activity);
                    activity.setResult(-1);
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    Intrinsics.checkNotNull(activity2);
                    activity2.finish();
                }
            }, ExecutorC2017607oZ.b);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0vg7.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.aut7.VerifyIDCardFragment", "com_ss_android_ugc_aweme_account_business_authorize_VerifyIDCardFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hxx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.L = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bmt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.N = (DmtButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f2331O = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17y_res_0x7f0ab715);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.M = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.P = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DmtStatusView dmtStatusView = this.f2331O;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setColorMode(0);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtEditText dmtEditText = this.L;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEtPassport");
            dmtEditText = null;
        }
        dmtEditText.addTextChangedListener(new SimpleTextWatcher() { // from class: X.0VGA
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                C0VG7 c0vg7 = this.a;
                DmtTextView dmtTextView = c0vg7.P;
                DmtButton dmtButton = null;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
                    dmtTextView = null;
                }
                dmtTextView.setVisibility(8);
                DmtTextView dmtTextView2 = c0vg7.P;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
                    dmtTextView2 = null;
                }
                dmtTextView2.setText("");
                if (editable == null) {
                    return;
                }
                if (editable.length() == 6) {
                    DmtButton dmtButton2 = this.a.N;
                    if (dmtButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBtnFinish");
                    } else {
                        dmtButton = dmtButton2;
                    }
                    dmtButton.setEnabled(true);
                    return;
                }
                DmtButton dmtButton3 = this.a.N;
                if (dmtButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBtnFinish");
                } else {
                    dmtButton = dmtButton3;
                }
                dmtButton.setEnabled(false);
            }
        });
        DmtButton dmtButton = this.N;
        if (dmtButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnFinish");
            dmtButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("shark_ticket");
        } else {
            string = null;
        }
        this.Q = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("uid");
        } else {
            string2 = null;
        }
        this.R = string2;
        aW();
        DmtStatusView dmtStatusView3 = this.f2331O;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        dmtStatusView2.showLoading();
        Futures.addCallback(AccountApiInModule.LIZIZ.getVerifyInfo(C800460VLl.LIZLLL(), "id_number", this.Q), new FutureCallback<C0VGD>() { // from class: X.0VG8
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                String string3;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.LIZ.getActivity() == null) {
                    return;
                }
                this.LIZ.aW();
                C0VG7 c0vg7 = this.LIZ;
                Context context = c0vg7.getContext();
                if (context == null || (string3 = context.getString(R.string.network_unavailable)) == null) {
                    string3 = "";
                }
                c0vg7.showErrorToast(string3);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(C0VGD c0vgd) {
                String string3;
                C0VGD c0vgd2 = c0vgd;
                this.LIZ.aW();
                if (this.LIZ.getActivity() != null && c0vgd2 != null) {
                    if (TextUtils.equals(c0vgd2.LIZ, "success")) {
                        String str = c0vgd2.LIZIZ.LIZJ;
                        String string4 = this.LIZ.getString(R.string.__res_0x7f11b66b);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        String str2 = String.format(string4, Arrays.copyOf(new Object[]{str}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        Intrinsics.checkNotNull(str);
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null);
                        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str2);
                        spannableNewSpannable.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f0616e7)), iIndexOf$default, str.length() + iIndexOf$default, 17);
                        DmtTextView dmtTextView = this.LIZ.M;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mTvDsp");
                            dmtTextView = null;
                        }
                        dmtTextView.setText(spannableNewSpannable);
                        return;
                    }
                    C0VGC c0vgc = c0vgd2.LIZIZ;
                    if (10003 == c0vgc.LIZ) {
                        Intent intent = new Intent();
                        intent.putExtra("error_code", c0vgd2.LIZIZ.LIZ);
                        FragmentActivity activity = this.LIZ.getActivity();
                        Intrinsics.checkNotNull(activity);
                        activity.setResult(0, intent);
                        FragmentActivity activity2 = this.LIZ.getActivity();
                        Intrinsics.checkNotNull(activity2);
                        activity2.finish();
                        return;
                    }
                    if (TextUtils.isEmpty(c0vgc.LIZIZ)) {
                        return;
                    }
                    C0VG7 c0vg7 = this.LIZ;
                    String errorMsg = c0vgd2.LIZIZ.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                    c0vg7.showErrorToast(errorMsg);
                    return;
                }
                C0VG7 c0vg72 = this.LIZ;
                Context context = c0vg72.getContext();
                if (context == null || (string3 = context.getString(R.string.network_unavailable)) == null) {
                    string3 = "";
                }
                c0vg72.showErrorToast(string3);
            }
        }, ExecutorC2017607oZ.b);
    }
}
