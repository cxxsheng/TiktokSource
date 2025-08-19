package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9Y, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V9Y extends BaseAccountFlowFragment {
    public DuxAvatar L;
    public DuxTextView M;
    public DuxAccountActionButton N;

    /* renamed from: O, reason: collision with root package name */
    public DuxAccountActionButton f2326O;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "HotsoonBindPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0387;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/authorize/HotsoonBindPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotsoonBindPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return TuplesKt.to(LeftAreaType.CLOSE, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.HOTSOON_BIND_PHONE.getValue());
    }

    public final void YV(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("click_type", clickType);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_window_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.authorize.HotsoonBindPhoneFragment", "com.ss.android.ugc.aweme.account.business.authorize.HotsoonBindPhoneFragment", "mobBindButtonClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.L = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        this.M = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_5_res_0x7f0a7879);
        this.N = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bzp);
        this.f2326O = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f___res_0x7f0a2d09);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("avatar_url");
        } else {
            string = null;
        }
        Lighten.load((Object) string).loadBitmap(new DummyImageLoadListener() { // from class: X.0V9Z
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                DuxAvatar duxAvatar;
                if (bitmap != null && (duxAvatar = this.a.L) != null) {
                    duxAvatar.setAvatar(bitmap);
                }
            }
        });
        DuxTextView duxTextView = this.M;
        if (duxTextView != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("name");
            }
            duxTextView.setText(string2);
        }
        DuxAccountActionButton duxAccountActionButton = this.N;
        if (duxAccountActionButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new ACListenerS40S0100000_2(this, 1255));
        }
        DuxAccountActionButton duxAccountActionButton2 = this.f2326O;
        if (duxAccountActionButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton2, new ACListenerS40S0100000_2(this, 1256));
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_window_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.authorize.HotsoonBindPhoneFragment", "com.ss.android.ugc.aweme.account.business.authorize.HotsoonBindPhoneFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}
