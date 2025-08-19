package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mobile.EditProfileActivityV3;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819370VyO extends AbstractC819390VyQ {
    public Map<Integer, View> j = new LinkedHashMap();

    @Override // X.AbstractC819390VyQ
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2aa7;
    }

    @Override // X.AbstractC819390VyQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mobile/v3/ui/EditProfileFragment";
    }

    @Override // X.AbstractC819390VyQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EditProfileFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    @Override // X.AbstractC819390VyQ
    public final void uV() {
        super.uV();
        FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarMedium(), (RemoteImageView) _$_findCachedViewById(R.id.iv_avatar));
        ((TextView) _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6)).setText(R.string.__res_0x7f11082f);
        CV();
    }

    public final void CV() {
        boolean z;
        TextView textView = (TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e);
        boolean z2 = true;
        if (!this.d && StringsKt__StringsKt.trim((CharSequence) String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hym)).getText())).toString().length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        textView.setEnabled(z);
        if (String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hym)).getText()).length() != 0) {
            z2 = false;
        }
        if (z2) {
            ((ImageView) _$_findCachedViewById(R.id.m68)).setVisibility(8);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.m68)).setVisibility(0);
        }
    }

    @Override // X.AbstractC819390VyQ
    public final void saveNickname() {
        String strValueOf = String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hym)).getText());
        String str = C819330VyK.LIZ(getActivity()).LIZ;
        if (str == null) {
            str = "";
        }
        if (StringsKt__StringsKt.isBlank(strValueOf)) {
            if (!StringsKt__StringsKt.isBlank(str)) {
                C819330VyK.LIZ(getActivity()).LIZ = null;
            }
        } else if (!Intrinsics.areEqual(strValueOf, AccountProxyService.userService().getCurUser().getNickname())) {
            C819330VyK.LIZ(getActivity()).LIZ = strValueOf;
        }
    }

    public static void EV(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
        eventMapBuilderNewBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
        eventMapBuilderNewBuilder.appendParam("bio_type", "pic_username");
        eventMapBuilderNewBuilder.appendParam("status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_bio_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileFragment", "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileFragment", "setBioResponse", "(I)V", "0");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC819390VyQ
    public final void vV(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.bindImage((RemoteImageView) _$_findCachedViewById(R.id.iv_avatar), uri.toString());
        ((TextView) _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6)).setText(R.string.__res_0x7f11082f);
        CV();
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    @Override // X.AbstractC819390VyQ
    public final void AV(Bundle bundle) {
        FragmentActivity activity;
        Intent intent;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        ((GenericDraweeHierarchy) ((DraweeView) _$_findCachedViewById(R.id.iv_avatar)).getHierarchy()).setPlaceholderImage(R.drawable.__res_0x7f085011);
        ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 429);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_avatar), aCListenerS42S0100000_4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2_q_res_0x7f0abdd6), aCListenerS42S0100000_4);
        ((TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e)).setEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2h3_res_0x7f0ab94e), new ACListenerS40S0100000_2(this, 3195));
        if (!C19343610fH.LIZIZ.LIZIZ().LIZ() && (activity = getActivity()) != null && (intent = activity.getIntent()) != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "login_action_bundle")) != null && bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("login_notify_popup")) {
            ((TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e)).setText(getString(R.string.__res_0x7f11635e));
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = getString(R.string.__res_0x7f112b6f);
            }
            textView.setText((CharSequence) callScope.getCallResult().value);
        }
        ((TextView) _$_findCachedViewById(R.id.hym)).addTextChangedListener(new TextWatcher() { // from class: X.0VyP
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.CV();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.m68), new ACListenerS40S0100000_2(this, 3196));
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null) {
            editProfileActivityV3ZV.X3(_$_findCachedViewById(R.id.hym), true);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
        eventMapBuilderNewBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
        eventMapBuilderNewBuilder.appendParam("bio_type", "pic_username");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_bio_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileFragment", "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileFragment", "init", "(Landroid/os/Bundle;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hym), new View.OnClickListener() { // from class: X.08PY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08PY.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08PY c08py, View view) {
                String simpleName;
                c08py.getClass();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
                eventMapBuilderNewBuilder2.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
                eventMapBuilderNewBuilder2.appendParam("bio_type", "username");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_bio", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileFragment", "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileFragment$init$4", "com_ss_android_ugc_aweme_mobile_v3_ui_EditProfileFragment$init$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08py.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mob4.v3.ui.EditProfileFragment$init$4", "com_ss_android_ugc_aweme_mobile_v3_ui_EditProfileFragment$init$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1362860lSb.LIZIZ(0.75f, _$_findCachedViewById(R.id.iv_avatar));
    }

    @Override // X.AbstractC819390VyQ, X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        super.onUserUpdateFailed(exc, i);
        EV(0);
    }

    @Override // X.AbstractC819390VyQ, X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        super.onUserInfoReviewResult(i, user, toast, z, i2);
        EV(1);
    }
}
