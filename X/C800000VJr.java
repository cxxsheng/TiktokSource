package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0VJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800000VJr extends BaseAccountFlowFragment implements C0V2S {
    public static final /* synthetic */ KProperty<Object>[] Q;
    public DIContainer L;
    public final C799980VJp M = new C799980VJp(this);
    public final C799990VJq N = new C799990VJq(this);

    /* renamed from: O, reason: collision with root package name */
    public final C799960VJn f2332O = new C799960VJn(this);
    public final C799970VJo P = new C799970VJo(this);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return "ModifyMobileStatusFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "ModifyMobileStatusFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03df;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/modifymobile/ModifyMobileStatusFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ModifyMobileStatusFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.L;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        mobClick("back");
        return this instanceof PushVerifyLoginPadFragment;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DIContainer dIContainer = this.L;
        if (dIContainer != null) {
            dIContainer.LIZJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C800000VJr.class, "vacantBtn", "getVacantBtn()Lcom/bytedance/dux/vacant/DuxVacantView;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C800000VJr.class, "titleBar", "getTitleBar()Lcom/bytedance/dux/titlebar/DuxNormalTitleBar;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C800000VJr.class, "closeBtn", "getCloseBtn()Lcom/bytedance/dux/button/DuxButton;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C800000VJr.class, "revokeBtn", "getRevokeBtn()Lcom/bytedance/dux/button/DuxButton;", 0);
        Reflection.property1(propertyReference1Impl4);
        Q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void mobClick(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("from_type", getEnterFrom());
        eventMapBuilder.appendParam("button", str);
        eventMapBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_kinship_review_submit", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStatusFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStatusFragment", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.L = new DIContainer(view);
        C799990VJq c799990VJq = this.N;
        KProperty<Object>[] kPropertyArr = Q;
        DuxNormalTitleBar duxNormalTitleBar = (DuxNormalTitleBar) c799990VJq.getValue(this, kPropertyArr[1]);
        if (duxNormalTitleBar != null) {
            duxNormalTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0VJs
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view2) {
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                }
            });
        }
        DuxVacantView duxVacantView = (DuxVacantView) this.M.getValue(this, kPropertyArr[0]);
        if (duxVacantView != null) {
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f083484));
            duxVacantView.setTitle("审核中");
            duxVacantView.setDesc("正在人工审核您提交的资料，预计7个工作日内审核完成，请耐心等待");
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse));
            duxVacantView.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse3));
            duxVacantView.getDescView().setTextAlignment(4);
            duxVacantView.getDescView().setGravity(17);
        }
        DuxButton duxButton = (DuxButton) this.f2332O.getValue(this, kPropertyArr[2]);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 262));
        }
        DuxButton duxButton2 = (DuxButton) this.P.getValue(this, kPropertyArr[3]);
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS32S0200000_19(duxButton2, this, 4));
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("from_type", getEnterFrom());
        eventMapBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_kinship_review_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStatusFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStatusFragment", "mobNotify", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LayoutInflater layoutInflaterCloneInContext = inflater.cloneInContext(C12ZW.LIZ(16, contextRequireContext));
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }
}
