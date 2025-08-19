package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.api.UsedPhoneApi;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.05lI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1487705lI extends AmeBaseFragment {
    public Map<Integer, View> c = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/UsedPhoneConfirmFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UsedPhoneConfirmFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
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

    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.back_btn) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        if (id == R.id.d5y) {
            ((UsedPhoneApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(UsedPhoneApi.class)).usedPhoneConfirm(true).subscribeOn(Schedulers.io()).subscribe();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.onBackPressed();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "secondhand_confirm_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("secondhand_keep_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.UsedPhoneConfirmFragment", "com.ss.android.ugc.aweme.profile.ui.UsedPhoneConfirmFragment", "onClick", "(Landroid/view/View;)V", "0");
            return;
        }
        if (id != R.id.b5b) {
            return;
        }
        ((UsedPhoneApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(UsedPhoneApi.class)).usedPhoneConfirm(false).subscribeOn(Schedulers.io()).subscribe();
        ((C0VMG) AccountProxyService.get().bindService()).LJIIIZ(getActivity(), "", null, null);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            activity3.onBackPressed();
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "secondhand_confirm_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("secondhand_change_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.UsedPhoneConfirmFragment", "com.ss.android.ugc.aweme.profile.ui.UsedPhoneConfirmFragment", "onClick", "(Landroid/view/View;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String bindPhone = AccountProxyService.userService().getCurUser().getBindPhone();
        if (bindPhone == null) {
            bindPhone = "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(bindPhone, "+", false, 2, null)) {
            _$_findCachedViewById(R.id.e_o_res_0x7f0a262d).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.e_o_res_0x7f0a262d).setVisibility(0);
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.e_o_res_0x7f0a262d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f116cfb));
            sb.append('/');
            sb.append(getString(R.string.__res_0x7f116cf6));
            commonItemView.setLeftText(StringBuilderCache.release(sb));
        }
        ((CommonItemView) _$_findCachedViewById(R.id.s_n_res_0x7f0a7f10)).setRightText(bindPhone);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3571));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.d5y), new ACListenerS40S0100000_2(this, 3572));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 3573));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2acb, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
