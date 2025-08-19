package X;

import X.C0XNL;
import X.C855730Xaq;
import Y.AObjectS156S0100000_18;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2_ViewBinding;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.viewmodel.QuickEntranceSwitchViewModel;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TimeLockDesc;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS65S0010000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kEB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315480kEB extends AbstractC1315490kEC {
    public TimeLockDesc h;
    public TimeLockDesc j;
    public TimeLockDesc k;
    public TimeLockDesc l;

    /* renamed from: m, reason: collision with root package name */
    public View f3159m;
    public TextView n;

    @Override // X.AbstractC1315490kEC
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0a67;
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenmode/ui/fragment/TeenagerLockAboutFragmentV2";
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenagerLockAboutFragmentV2";
    }

    @Override // X.AbstractC1315490kEC
    public final void onClickOpen() {
        String str;
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if (wV()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("open_minor_teen_mode_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "onClickOpen", "()V", "0");
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("open_teen_mode", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "onClickOpen", "()V", "0");
        }
        super.onClickOpen();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SpannableString spannableString;
        super.onResume();
        if (wV()) {
            FragmentActivity activity = getActivity();
            View view = getView();
            if (view != null && activity != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8r);
                C837210Wm4.LIZIZ(view, activity.findViewById(R.id.root), viewGroup);
                C837210Wm4.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3mg_res_0x7f0ac053));
                C837210Wm4.LJFF(-1726605277, ArraysKt___ArraysKt.toList(new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jd_res_0x7f0aace1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, viewGroup.getChildCount() - 1), this.n}));
                C837210Wm4.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8r));
                C837210Wm4.LIZLLL(-1726605277, ArraysKt___ArraysKt.toList(new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0je_res_0x7f0aace2)}));
                C837210Wm4.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider));
                String highlight = getString(R.string.__res_0x7f1100f5);
                View[] viewArr = {this.n};
                Intrinsics.checkNotNullParameter(highlight, "highlight");
                C837210Wm4.LJFF(-1726605277, ArraysKt___ArraysKt.toList(viewArr));
                ArrayList arrayList = new ArrayList();
                View view2 = viewArr[0];
                if ((view2 instanceof TextView) && view2 != null) {
                    arrayList.add(view2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    TextView textView = (TextView) it.next();
                    CharSequence text = textView.getText();
                    if ((text instanceof SpannableString) && (spannableString = (SpannableString) text) != null) {
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-16496243);
                        String string = spannableString.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, highlight, 0, false, 6, (Object) null);
                        String string2 = spannableString.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIndexOf$default, StringsKt__StringsKt.indexOf$default((CharSequence) string2, highlight, 0, false, 6, (Object) null) + highlight.length(), 33);
                        textView.setText(spannableString);
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String str;
        this.mUnBinder = new TeenagerLockAboutFragmentV2_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8s);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (AccountProxyService.userService().isLogin() && !C818910Vxe.LIZ.LJI().getCache().booleanValue() && !wV()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                final CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8r);
                if (commonItemView != null) {
                    FragmentActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity);
                    final QuickEntranceSwitchViewModel quickEntranceSwitchViewModel = (QuickEntranceSwitchViewModel) ViewModelProviders.of(activity).get(QuickEntranceSwitchViewModel.class);
                    quickEntranceSwitchViewModel.a.observe(this, new AObjectS156S0100000_18(commonItemView, 0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeQuickEntranceSwitchHelper$initView$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) throws Throwable {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, TeenModeQuickEntranceSwitchHelper$initView$2.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(TeenModeQuickEntranceSwitchHelper$initView$2 teenModeQuickEntranceSwitchHelper$initView$2, View view2) throws Throwable {
                            String simpleName;
                            final QuickEntranceSwitchViewModel quickEntranceSwitchViewModel2 = quickEntranceSwitchViewModel;
                            final boolean z = !commonItemView.LJIIIZ();
                            final AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(116);
                            quickEntranceSwitchViewModel2.a.setValue(Boolean.valueOf(z));
                            Single.create(new SingleOnSubscribe() { // from class: X.0Ga5
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                                    try {
                                        BaseResponse pushSettingItem = SettingServiceImpl.LIZ().setPushSettingItem(quickEntranceSwitchViewModel2.c, z ? 1 : 0);
                                        if (pushSettingItem != null) {
                                            emitter.onSuccess(pushSettingItem);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.vie1.QuickEntranceSwitchViewModel$sendQuickEntranceSwitchSetting$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                        emitter.tryOnError(e);
                                    }
                                }
                            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.viewmodel.QuickEntranceSwitchViewModel$sendQuickEntranceSwitchSetting$2
                                @Override // io.reactivex.SingleObserver
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    LiveData liveData = quickEntranceSwitchViewModel2.a;
                                    Lazy lazy = TeenageEERefactorExp.LIZ;
                                    liveData.setValue(TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(228), AFLambdaS326S0000000_28.get$arr$(229)));
                                    Function1<Boolean, Unit> function1 = aFLambdaS354S0000000_2;
                                    if (function1 != null) {
                                        function1.invoke(Boolean.FALSE);
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // io.reactivex.SingleObserver
                                public final void onSuccess(BaseResponse baseResponse) {
                                    String str2;
                                    BaseResponse t2 = baseResponse;
                                    Intrinsics.checkNotNullParameter(t2, "t");
                                    if (t2.status_code == 0) {
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        if (z) {
                                            str2 = "on";
                                        } else {
                                            str2 = "off";
                                        }
                                        eventMapBuilderNewBuilder.appendParam("to_status", str2);
                                        eventMapBuilderNewBuilder.appendParam("enter_from", "teen_mode");
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_settings", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.viewmodel.QuickEntranceSwitchViewModel", "com.ss.android.ugc.aweme.compliance.protection.teenmode.viewmodel.QuickEntranceSwitchViewModel$sendQuickEntranceSwitchSetting$2", "onSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                                        C855730Xaq.LIZJ.LIZLLL(z ? 1 : 0, "quick_teen_switch_open");
                                        Lazy lazy = TeenageEERefactorExp.LIZ;
                                        TeenageEERefactorExp.LIZ(new ALambdaS65S0010000_28(z, 6), new ALambdaS65S0010000_28(z, 7));
                                        Function1<Boolean, Unit> function1 = aFLambdaS354S0000000_2;
                                        if (function1 != null) {
                                            function1.invoke(Boolean.TRUE);
                                            return;
                                        }
                                        return;
                                    }
                                    MutableLiveData<Boolean> mutableLiveData = quickEntranceSwitchViewModel2.a;
                                    Lazy lazy2 = TeenageEERefactorExp.LIZ;
                                    mutableLiveData.setValue(TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(230), AFLambdaS326S0000000_28.get$arr$(231)));
                                    Function1<Boolean, Unit> function12 = aFLambdaS354S0000000_2;
                                    if (function12 == null) {
                                        return;
                                    }
                                    function12.invoke(Boolean.FALSE);
                                }
                            });
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(teenModeQuickEntranceSwitchHelper$initView$2.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ut.TeenModeQuickEntranceSwitchHelper$initView$2", "com_ss_android_ugc_aweme_compliance_protection_teenmode_utils_TeenModeQuickEntranceSwitchHelper$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.PARENT && AccountProxyService.userService().isLogin()) {
            this.h.setText(getString(R.string.__res_0x7f11628e));
        } else {
            this.h.setText(getString(R.string.__res_0x7f11622e));
        }
        if (wV()) {
            this.l.setVisibility(8);
            this.h.setVisibility(8);
            this.c.setText(getString(R.string.__res_0x7f11625b));
            this.j.setText(getString(R.string.__res_0x7f11628e));
            this.j.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f081668));
            this.k.setText(getString(R.string.__res_0x7f11626b));
            this.k.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f081669));
        }
        this.n.setVisibility(0);
        String string = getString(R.string.__res_0x7f1100f2);
        String string2 = getString(R.string.__res_0x7f1100f5);
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf = string.indexOf(string2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0kED
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                textPaint.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view2) {
                C1315250kDo.LJIILLIIL(this.a.getContext());
            }
        }, iIndexOf, string2.length() + iIndexOf, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601f2)), iIndexOf, string2.length() + iIndexOf, 33);
        this.n.setText(spannableString);
        this.n.setMovementMethod(new LinkMovementMethod());
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if (wV()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("open_minor_teen_mode_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", str);
        eventMapBuilderNewBuilder2.appendParam("is_login", Boolean.valueOf(AccountProxyService.userService().isLogin()));
        TeenDialogController.LIZ.getClass();
        eventMapBuilderNewBuilder2.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder2.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_teen_mode", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockAboutFragmentV2", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}
