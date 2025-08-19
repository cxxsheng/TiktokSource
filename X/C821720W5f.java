package X;

import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821720W5f extends AmeBaseFragment implements C0W5M, C0W6B {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2366m = 0;
    public View c;
    public ButtonTitleBar d;
    public ScrollView e;
    public CommonItemView f;
    public boolean g;
    public C0W5K h;
    public C0W6I j;
    public final Map<String, Integer> k = new LinkedHashMap();
    public String l;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/serverpush/ui/NoticeSettingManagerFragmentDS";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NoticeSettingManagerFragmentDS";
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        C0W5K c0w5k = this.h;
        if (c0w5k != null) {
            c0w5k.sendRequest(new Object[0]);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C0W5K c0w5k = this.h;
        if (c0w5k != null) {
            c0w5k.unBindView();
        }
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f116154), null, null, 0, false, null, false, 252, null);
    }

    public final String getScene() {
        IMModuleTag iMModuleTag = IMModuleTag.MAYA_NOTICE_PUSH_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get scene from:[");
        String str = this.l;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(']');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String str2 = this.l;
        if (str2 == null) {
            return "click";
        }
        return str2;
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f116154), null, null, 0, false, null, false, 252, null);
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        CommonItemView commonItemView = this.f;
        ScrollView scrollView = null;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemOuterPush");
            commonItemView = null;
        }
        vV(commonItemView, pushSettings.LLFF());
        if (!this.g) {
            this.g = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ScrollView scrollView2 = this.e;
                if (scrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                } else {
                    scrollView = scrollView2;
                }
                C2251331CxM.LJ(this, scrollView, activity.getIntent());
            }
        }
        C437401gH.LIZJ(pushSettings);
        DefaultIMOpenPushService.LJIILIIL().LIZIZ(getScene());
    }

    public final void uV(int i) {
        if (this.j == null) {
            this.j = new C0W6I(true, false);
        }
        C0W6I c0w6i = this.j;
        if (c0w6i != null) {
            c0w6i.LJJ(this);
        }
        C0W6I c0w6i2 = this.j;
        if (c0w6i2 != null) {
            c0w6i2.sendRequest("duoshan25_push", Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vV(CommonItemView commonItemView, int i) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        commonItemView.setChecked(z);
        Map<String, Integer> map = this.k;
        Object tag = commonItemView.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        map.put(tag, Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        int iLLFF;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        CommonItemView commonItemView = null;
        if (arguments != null) {
            string = arguments.getString("previous_page");
        } else {
            string = null;
        }
        this.l = string;
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBar");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        layoutParams.height = StatusBarUtil.getStatusBarHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        ButtonTitleBar buttonTitleBar = this.d;
        if (buttonTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            buttonTitleBar = null;
        }
        buttonTitleBar.setTitle(R.string.__res_0x7f117d8e);
        buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0W5g
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view3) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view3) {
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
        CommonItemView commonItemView2 = this.f;
        if (commonItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemOuterPush");
            commonItemView2 = null;
        }
        commonItemView2.setTag("duoshan25_push");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, new ACListenerS32S0200000_19(this, commonItemView2, 44));
        PushSettings pushSettingsLIZ = C437401gH.LIZ();
        CommonItemView commonItemView3 = this.f;
        if (commonItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemOuterPush");
        } else {
            commonItemView = commonItemView3;
        }
        if (pushSettingsLIZ != null) {
            iLLFF = pushSettingsLIZ.LLFF();
        } else {
            iLLFF = 0;
        }
        vV(commonItemView, iLLFF);
        C0W5K c0w5k = new C0W5K(0);
        this.h = c0w5k;
        c0w5k.LJJ(this);
        C0W5K c0w5k2 = this.h;
        if (c0w5k2 != null) {
            c0w5k2.sendRequest("settings_page");
        }
        String scene = getScene();
        IIMOpenPushService iIMOpenPushServiceLJIILIIL = DefaultIMOpenPushService.LJIILIIL();
        Intrinsics.areEqual(scene, "click");
        iIMOpenPushServiceLJIILIIL.LJIIL(scene);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32d4, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ButtonTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sr_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mat);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
