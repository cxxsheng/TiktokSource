package X;

import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.protection.api.TimeLockApi;
import com.ss.android.ugc.aweme.teen.protection.ui.TeenTimeLockActivity;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0kDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1314910kDG extends TeenAmeBaseFragment {
    public DmtStatusView g;
    public int h;

    public abstract EditText getEditText();

    public abstract String getEnterFrom();

    public abstract int getLayout();

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/protection/ui/TeenLockBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenLockBaseFragment";
    }

    public abstract DmtTextView zV();

    public void onSuccess() {
        TeenTimeLockActivity teenTimeLockActivity;
        FragmentActivity activity = getActivity();
        if (activity instanceof TeenTimeLockActivity) {
            teenTimeLockActivity = (TeenTimeLockActivity) activity;
        } else {
            teenTimeLockActivity = null;
        }
        if (teenTimeLockActivity != null) {
            teenTimeLockActivity.c = true;
        }
        BV(true);
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1189f1).show();
        EditText editText = getEditText();
        if (editText != null) {
            editText.setText((CharSequence) null);
            AV(editText);
        }
    }

    public final void AV(View v) {
        FragmentActivity activity;
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(v, "v");
        if (isViewValid() && (activity = getActivity()) != null) {
            Object systemService = activity.getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
        }
    }

    public final void BV(boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target", getEnterFrom());
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_success", str);
        linkedHashMap.put("is_teen_mode", ProfileManager.VERSION);
        C1298460jmj.LIZ.onEvent("teen_input_password", linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public void initViews(View view) {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        final EditText editText = getEditText();
        if (editText != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("target", getEnterFrom());
            linkedHashMap.put("is_teen_mode", ProfileManager.VERSION);
            C1298460jmj.LIZ.onEvent("teen_input_password_page_show", linkedHashMap);
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0hhw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    editText.requestFocus();
                    final AbstractC1314910kDG abstractC1314910kDG = this;
                    final EditText editText2 = editText;
                    abstractC1314910kDG.getClass();
                    Intrinsics.checkNotNullParameter(editText2, "editText");
                    TimonTransmit.android_view_View_post(editText2, new Runnable() { // from class: X.0hhv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InputMethodManager inputMethodManager;
                            if (!abstractC1314910kDG.isViewValid()) {
                                return;
                            }
                            editText2.requestFocus();
                            FragmentActivity activity = abstractC1314910kDG.getActivity();
                            if (activity != null) {
                                EditText editText3 = editText2;
                                Object systemService = activity.getSystemService("input_method");
                                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                                    inputMethodManager.showSoftInput(editText3, 1);
                                }
                            }
                        }
                    });
                }
            });
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0kDH
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) throws NumberFormatException {
                    if (editable != null && editable.length() == 4) {
                        AbstractC1314910kDG abstractC1314910kDG = this;
                        EditText editText2 = editText;
                        abstractC1314910kDG.getClass();
                        Intrinsics.checkNotNullParameter(editText2, "editText");
                        if (C442330HGa.LJIIIZ() || C442330HGa.LJIIIIZZ()) {
                            abstractC1314910kDG.AV(editText2);
                        }
                        String string = editText2.getText().toString();
                        if (string.length() != 4) {
                            DmtToast.makeNeutralToast(abstractC1314910kDG.getContext(), R.string.__res_0x7f1189ef).show();
                            return;
                        }
                        if (ComplianceServiceProvider.parentalService().getRole() == IParentalPlatformService.Role.CHILD) {
                            abstractC1314910kDG.CV(string, true);
                            return;
                        }
                        if (AccountProxyService.userService().isLogin()) {
                            abstractC1314910kDG.CV(string, false);
                            return;
                        }
                        if (ComplianceServiceProvider.teenModeService().hasPassPort()) {
                            abstractC1314910kDG.CV(string, false);
                            return;
                        }
                        Context context = abstractC1314910kDG.getContext();
                        if (context == null) {
                            return;
                        }
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f1189f0).show();
                        editText2.setText((CharSequence) null);
                        abstractC1314910kDG.BV(false);
                    }
                }
            });
        }
        DmtTextView dmtTextViewZV = zV();
        if (dmtTextViewZV != null) {
            if (ComplianceServiceProvider.parentalService().getRole() == IParentalPlatformService.Role.CHILD) {
                dmtTextViewZV.setVisibility(4);
                return;
            }
            C1362860lSb.LIZJ(dmtTextViewZV);
            String string = getString(R.string.__res_0x7f1189eb);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TeenModeServiceProxy teenModeServiceProxy = TeenModeServiceProxy.INSTANCE;
            if (!teenModeServiceProxy.hasPhoneNumber() && !teenModeServiceProxy.isOversea()) {
                spannableString = new SpannableString(getString(R.string.__res_0x7f1189e5));
            } else {
                spannableString = new SpannableString("验证家长身份");
            }
            C1345890l1E.LJFF(spannableString, 0, spannableString.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextViewZV.getContext(), R.color.__res_0x7f0600fd));
            dmtTextViewZV.setText(new SpannableStringBuilder().append((CharSequence) string).append((CharSequence) " ").append((CharSequence) spannableString));
            dmtTextViewZV.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewZV, new ACListenerS65S0100000_28(this, 86));
        }
    }

    public final void CV(String password, boolean z) throws NumberFormatException {
        final String str;
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.g) != null) {
            dmtStatusView.showLoading();
        }
        if (this instanceof C1314850kDA) {
            str = "teen_mode_new_time_lock";
        } else {
            str = "teen_mode_new_curfew";
        }
        TimeLockApi timeLockApi = C1314870kDC.LIZ;
        final int i = this.h;
        this.h = i + 1;
        final ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 538);
        Intrinsics.checkNotNullParameter(password, "password");
        if (z) {
            C1314870kDC.LIZ.dynamicCodeCheck(password).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<BaseResponse>() { // from class: X.0L5S
                @Override // X.AbstractC1515405pl, io.reactivex.Observer
                public final void onError(Throwable e) throws JSONException {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function1<Boolean, Unit> function1 = aLambdaS912S0100000_28;
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                    }
                    String message = e.getMessage();
                    if (e instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) e;
                        if (StringUtilsKt.isNonNullOrEmpty(apiServerException.getErrorMsg())) {
                            message = apiServerException.getErrorMsg();
                        }
                    }
                    C1314860kDB.LIZLLL(i, message);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dynamicCodeCheck fail, message: ");
                    sb.append(message);
                    ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
                    C819590Vyk.LJ(AppContextManager.INSTANCE.getApplicationContext(), e);
                    ComplianceServiceProvider.teenModeService().monitorApiResult("/aweme/v1/guardian/platform/verify/password/", -1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
                }

                @Override // X.AbstractC1515405pl, io.reactivex.Observer
                public final void onNext(Object obj) throws JSONException {
                    BaseResponse t2 = (BaseResponse) obj;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.status_code == 0) {
                        Function1<Boolean, Unit> function1 = aLambdaS912S0100000_28;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                        ALog.i("TeenTimeLock", "dynamicCodeCheck success");
                    } else {
                        Function1<Boolean, Unit> function12 = aLambdaS912S0100000_28;
                        if (function12 != null) {
                            function12.invoke(Boolean.FALSE);
                        }
                        C1314860kDB.LIZLLL(i, t2.status_msg);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dynamicCodeCheck fail, message: ");
                        sb.append(t2.status_msg);
                        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
                    }
                    ComplianceServiceProvider.teenModeService().monitorApiResult("/aweme/v1/guardian/platform/verify/password/", t2.status_code, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
                }
            });
            return;
        }
        TimeLockApi timeLockApi2 = C1314870kDC.LIZ;
        try {
            if (TextUtils.isEmpty(password)) {
                password = "";
            } else {
                int i2 = Integer.parseInt(password);
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = ((i2 * i2) + "dmt").getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                int length = bytes.length;
                for (int i3 = 0; i3 < length; i3++) {
                    bytes[i3] = (byte) (bytes[i3] ^ 5);
                }
                String hexString = DigestUtils.toHexString(bytes, 0, bytes.length);
                Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                password = hexString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.api.tim27", "enc1wxo", "java/lang/Exception", ProfileManager.VERSION);
        }
        timeLockApi2.normalPasswordCheck(password).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<BaseResponse>() { // from class: X.0L5R
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object obj) throws JSONException {
                BaseResponse t2 = (BaseResponse) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.status_code == 0) {
                    ALog.i("TeenTimeLock", "checkPassword success");
                    Function1<Boolean, Unit> function1 = aLambdaS912S0100000_28;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                } else {
                    Function1<Boolean, Unit> function12 = aLambdaS912S0100000_28;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    C1314860kDB.LIZLLL(i, t2.status_msg);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkPassword fail, message: ");
                    sb.append(t2.status_msg);
                    ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
                }
                ComplianceServiceProvider.teenModeService().monitorApiResult("/aweme/v1/minor/user/check/password/", t2.status_code, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e2) throws JSONException {
                String errorMsg;
                Intrinsics.checkNotNullParameter(e2, "e");
                Function1<Boolean, Unit> function1 = aLambdaS912S0100000_28;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                String message = e2.getMessage();
                if (e2 instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e2;
                    if (StringUtilsKt.isNonNullOrEmpty(apiServerException.getErrorMsg())) {
                        message = apiServerException.getErrorMsg();
                    }
                    if (TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        errorMsg = applicationContext.getString(R.string.__res_0x7f11880f);
                    } else {
                        errorMsg = apiServerException.getErrorMsg();
                    }
                    DmtToast.makeNeutralToast(applicationContext, errorMsg).show();
                } else {
                    DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f11880f).show();
                }
                C1314860kDB.LIZLLL(i, message);
                ComplianceServiceProvider.teenModeService().monitorApiResult("/aweme/v1/minor/user/check/password/", -1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkPassword fail, ");
                sb.append(message);
                ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayout(), viewGroup, false);
    }
}
