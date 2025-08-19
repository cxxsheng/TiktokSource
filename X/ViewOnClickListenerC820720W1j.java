package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ab.BrowserRecordAndProfileVisitorDescSettings;
import com.ss.android.ugc.aweme.setting.privacy.browserecord.BrowseRecordSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.profilevisitor.ProfileVisitorSettingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC820720W1j extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerBrowserRecordAndProfileVisitorFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerBrowserRecordAndProfileVisitorFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void wV() {
        String strRelease;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.mbz);
        boolean z = false;
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        if (BrowseRecordSettingManager.LIZLLL() != -1) {
            if (BrowseRecordSettingManager.LIZLLL() == 1) {
                z = true;
            }
            this.d = z;
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mbz);
            if (commonItemView != null) {
                commonItemView.setChecked(z);
            }
            updateContentDescription(_$_findCachedViewById(R.id.mbz), vV((CommonItemView) _$_findCachedViewById(R.id.mbz), z));
        } else {
            CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mbz);
            if (commonItemView2 != null) {
                commonItemView2.setRightUIMode(-1);
            }
            C0W28.LIZJ("privacy_setting", "viewlist_permission_card");
            C0W28.LIZLLL();
        }
        CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.mbz);
        if (commonItemView3 != null) {
            String str = BrowserRecordAndProfileVisitorDescSettings.LIZ;
            MomentService momentService = MomentService.INSTANCE;
            if (momentService.LJIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BrowserRecordAndProfileVisitorDescSettings.LIZ);
                sb.append(BrandService.INSTANCE.getString("{social_brand}的浏览记录不受此开关影响"));
                strRelease = StringBuilderCache.release(sb);
            } else if (momentService.LJFF()) {
                strRelease = BrowserRecordAndProfileVisitorDescSettings.LIZ;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(BrowserRecordAndProfileVisitorDescSettings.LIZ);
                sb2.append(momentService.LJJIL());
                strRelease = StringBuilderCache.release(sb2);
            }
            commonItemView3.setDesc(strRelease);
        }
    }

    public final void xV() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.mb0);
        boolean z = false;
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        if (!ProfileVisitorSettingManager.LIZJ().getBoolean("has_init", false)) {
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mb0);
            if (commonItemView != null) {
                commonItemView.setRightUIMode(-1);
            }
            C0W28.LIZJ("privacy_setting", "profile_visitor_permission");
            C0W28.LIZLLL();
        } else {
            if (ProfileVisitorSettingManager.LIZJ().getInt("profile_visitor_permission", 0) == 1) {
                z = true;
            }
            this.e = z;
            CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mb0);
            if (commonItemView2 != null) {
                commonItemView2.setChecked(z);
            }
            updateContentDescription(_$_findCachedViewById(R.id.mb0), vV((CommonItemView) _$_findCachedViewById(R.id.mb0), z));
        }
        CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.mb0);
        if (commonItemView3 != null) {
            String str = BrowserRecordAndProfileVisitorDescSettings.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            BrowserRecordAndProfileVisitorDescSettings.BrowserRecordAndProfileVisitorDescContent browserRecordAndProfileVisitorDescContent = BrowserRecordAndProfileVisitorDescSettings.LIZIZ;
            BrowserRecordAndProfileVisitorDescSettings.BrowserRecordAndProfileVisitorDescContent browserRecordAndProfileVisitorDescContent2 = (BrowserRecordAndProfileVisitorDescSettings.BrowserRecordAndProfileVisitorDescContent) settingsManager.getValueSafely("viewer_visitor_settings_explain_text", BrowserRecordAndProfileVisitorDescSettings.BrowserRecordAndProfileVisitorDescContent.class, browserRecordAndProfileVisitorDescContent);
            if (browserRecordAndProfileVisitorDescContent2 == null) {
                browserRecordAndProfileVisitorDescContent2 = browserRecordAndProfileVisitorDescContent;
            }
            String profileVisitorDesc = browserRecordAndProfileVisitorDescContent2.getProfileVisitorDesc();
            if (profileVisitorDesc == null && (profileVisitorDesc = browserRecordAndProfileVisitorDescContent.getProfileVisitorDesc()) == null) {
                profileVisitorDesc = "";
            }
            commonItemView3.setDesc(profileVisitorDesc);
        }
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC820720W1j.class.getName());
            uV(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void updateContentDescription(View view, final String str) {
        if (view != null && !TextUtils.isEmpty(str)) {
            C0HHR.LJ(view, new C0T9N() { // from class: X.0X4G
                @Override // X.C0T9N
                public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                    accessibilityNodeInfoCompat.setContentDescription(str);
                }
            });
        }
    }

    public static String vV(CommonItemView commonItemView, boolean z) {
        CharSequence text;
        String str;
        TextView tvwLeft;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (commonItemView != null && (tvwLeft = commonItemView.getTvwLeft()) != null) {
            text = tvwLeft.getText();
        } else {
            text = null;
        }
        if (!TextUtils.isEmpty(text)) {
            spannableStringBuilder.append(text);
        }
        if (z) {
            str = "已开启";
        } else {
            str = "已关闭";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        spannableStringBuilder.append((CharSequence) " 开关");
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AbstractC817160Vup abstractC817160Vup;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup2;
        AbstractC817160Vup abstractC817160Vup3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        boolean zLJII = C114G.LIZIZ.LJII();
        Intent intent = null;
        boolean zShowProfileVisitorSwitch = C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false);
        if (zLJII) {
            if (zShowProfileVisitorSwitch) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
                if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup3 = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
                    abstractC817160Vup3.setTitle(R.string.__res_0x7f117e02);
                }
                wV();
                xV();
                _$_findCachedViewById(R.id.rz2).setVisibility(0);
            } else {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
                if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (abstractC817160Vup2 = (AbstractC817160Vup) view_$_findCachedViewById2) != null) {
                    abstractC817160Vup2.setTitle(R.string.__res_0x7f117e01);
                }
                wV();
            }
        } else if (zShowProfileVisitorSwitch) {
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.zub);
            if ((view_$_findCachedViewById3 instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById3) != null) {
                abstractC817160Vup.setTitle(R.string.__res_0x7f11727b);
            }
            xV();
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById4 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById4) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.mbz);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.mb0);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, this);
        }
        if (!this.h) {
            this.h = true;
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy0);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
    }

    public static void uV(final ViewOnClickListenerC820720W1j viewOnClickListenerC820720W1j, View view) {
        Integer numValueOf;
        viewOnClickListenerC820720W1j.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.mbz) {
                if (!viewOnClickListenerC820720W1j.f) {
                    if (BrowseRecordSettingManager.LIZLLL() != -1) {
                        viewOnClickListenerC820720W1j.f = true;
                        final boolean z = !viewOnClickListenerC820720W1j.d;
                        CommonItemView commonItemView = (CommonItemView) viewOnClickListenerC820720W1j._$_findCachedViewById(R.id.mbz);
                        if (commonItemView != null) {
                            commonItemView.setChecked(z);
                        }
                        BrowseRecordSettingManager.LIZIZ(z).subscribe(new Observer<BaseResponse>() { // from class: X.0W1l
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                CommonItemView commonItemView2 = (CommonItemView) viewOnClickListenerC820720W1j._$_findCachedViewById(R.id.mbz);
                                if (commonItemView2 != null) {
                                    commonItemView2.setChecked(!z);
                                }
                                if (viewOnClickListenerC820720W1j.getContext() != null) {
                                    DmtToast.makeNeutralToast(viewOnClickListenerC820720W1j.getContext(), R.string.__res_0x7f117d7e).show();
                                }
                                viewOnClickListenerC820720W1j.f = false;
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(BaseResponse t2) {
                                String str;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
                                if (z) {
                                    str = "on";
                                } else {
                                    str = "off";
                                }
                                eventMapBuilderNewBuilder.appendParam("to_status", str);
                                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "normal_output");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("viewlist_permission_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerBrowserRecordAndProfileVisitorFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerBrowserRecordAndProfileVisitorFragment$switchBrowseRecordSetting$1", "onNext", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                                ViewOnClickListenerC820720W1j viewOnClickListenerC820720W1j2 = viewOnClickListenerC820720W1j;
                                viewOnClickListenerC820720W1j2.d = z;
                                viewOnClickListenerC820720W1j2.updateContentDescription(viewOnClickListenerC820720W1j2._$_findCachedViewById(R.id.mbz), ViewOnClickListenerC820720W1j.vV((CommonItemView) viewOnClickListenerC820720W1j._$_findCachedViewById(R.id.mbz), z));
                                viewOnClickListenerC820720W1j.f = false;
                            }
                        });
                    } else {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context context = viewOnClickListenerC820720W1j.getContext();
                        if (context == null) {
                            context = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                        C0W28.LIZ("privacy_setting", "viewlist_permission_card");
                    }
                }
            } else if (numValueOf.intValue() == R.id.mb0 && !viewOnClickListenerC820720W1j.g) {
                if (!ProfileVisitorSettingManager.LIZJ().getBoolean("has_init", false)) {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context context2 = viewOnClickListenerC820720W1j.getContext();
                    if (context2 == null) {
                        context2 = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, context2, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                    C0W28.LIZ("privacy_setting", "profile_visitor_permission");
                } else {
                    viewOnClickListenerC820720W1j.g = true;
                    final boolean z2 = !viewOnClickListenerC820720W1j.e;
                    CommonItemView commonItemView2 = (CommonItemView) viewOnClickListenerC820720W1j._$_findCachedViewById(R.id.mb0);
                    if (commonItemView2 != null) {
                        commonItemView2.setChecked(z2);
                    }
                    ProfileVisitorSettingManager.LIZIZ(z2).subscribe(new Observer<BaseResponse>() { // from class: X.0W1k
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            CommonItemView commonItemView3 = (CommonItemView) viewOnClickListenerC820720W1j._$_findCachedViewById(R.id.mb0);
                            if (commonItemView3 != null) {
                                commonItemView3.setChecked(!z2);
                            }
                            if (viewOnClickListenerC820720W1j.getContext() != null) {
                                DmtToast.makeNeutralToast(viewOnClickListenerC820720W1j.getContext(), R.string.__res_0x7f117d7e).show();
                            }
                            viewOnClickListenerC820720W1j.g = false;
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(BaseResponse t2) {
                            String str;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
                            if (z2) {
                                str = "turn_on";
                            } else {
                                str = "turn_off";
                            }
                            eventMapBuilderNewBuilder.appendParam("action_type", str);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_profile_visitor_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerBrowserRecordAndProfileVisitorFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerBrowserRecordAndProfileVisitorFragment$switchProfileVisitorSetting$1", "onNext", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                            ViewOnClickListenerC820720W1j viewOnClickListenerC820720W1j2 = viewOnClickListenerC820720W1j;
                            viewOnClickListenerC820720W1j2.e = z2;
                            viewOnClickListenerC820720W1j2.updateContentDescription(viewOnClickListenerC820720W1j2._$_findCachedViewById(R.id.mb0), ViewOnClickListenerC820720W1j.vV((CommonItemView) viewOnClickListenerC820720W1j._$_findCachedViewById(R.id.mb0), z2));
                            EventBusWrapper.post(new C0W1X(z2));
                            viewOnClickListenerC820720W1j.g = false;
                        }
                    });
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC820720W1j.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerBrowserRecordAndProfileVisitorFragment", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerBrowserRecordAndProfileVisitorFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32ba, viewGroup, false);
    }
}
