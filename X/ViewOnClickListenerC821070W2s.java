package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ShareSettingSp;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC821070W2s extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public Map<Integer, View> c = new LinkedHashMap();
    public boolean d;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerPermissionFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerPermissionFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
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
            OperateMonitor.onClick(view, ViewOnClickListenerC821070W2s.class.getName());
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
        Intent intent = null;
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f117e4f);
        }
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        if (c2397761Imx.canReadClipBoard()) {
            if (c2397761Imx.clipboardNoDisplay()) {
                _$_findCachedViewById(R.id.l_t_res_0x7f0a529b).setVisibility(8);
            }
            if (c2397761Imx.clipboardCloseDisplay()) {
                CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_t_res_0x7f0a529b);
                Boolean bool = ShareSettingSp.getBoolean("key_clipboard", Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(bool, "getBoolean(...)");
                commonItemView.setCheckedWithoutAnimator(bool.booleanValue());
                _$_findCachedViewById(R.id.l_t_res_0x7f0a529b).setVisibility(0);
            } else if (c2397761Imx.clipboardOpenDisplay()) {
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_t_res_0x7f0a529b);
                Boolean bool2 = ShareSettingSp.getBoolean("key_clipboard", Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(bool2, "getBoolean(...)");
                commonItemView2.setCheckedWithoutAnimator(bool2.booleanValue());
                _$_findCachedViewById(R.id.l_t_res_0x7f0a529b).setVisibility(0);
            }
        } else {
            _$_findCachedViewById(R.id.l_t_res_0x7f0a529b).setVisibility(8);
        }
        if (!C0HAM.LIZLLL()) {
            _$_findCachedViewById(R.id.l_y_res_0x7f0a52a0).setVisibility(8);
        }
        if (!C0HAM.LIZLLL()) {
            _$_findCachedViewById(R.id.l_u_res_0x7f0a5326).setVisibility(8);
        }
        if (!C0HAM.LIZLLL() || !C776802tv.LIZ()) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.l9n);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_i_res_0x7f0a5290);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(8);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.l_2_res_0x7f0a532e);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(8);
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.mao);
            if (view_$_findCachedViewById5 != null) {
                view_$_findCachedViewById5.setVisibility(8);
            }
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById6 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById6) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.l_t_res_0x7f0a529b);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, this);
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.l_y_res_0x7f0a52a0);
        if (view_$_findCachedViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById8, this);
        }
        View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.l_u_res_0x7f0a5326);
        if (view_$_findCachedViewById9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById9, this);
        }
        View view_$_findCachedViewById10 = _$_findCachedViewById(R.id.l9n);
        if (view_$_findCachedViewById10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById10, this);
        }
        View view_$_findCachedViewById11 = _$_findCachedViewById(R.id.l_i_res_0x7f0a5290);
        if (view_$_findCachedViewById11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById11, this);
        }
        View view_$_findCachedViewById12 = _$_findCachedViewById(R.id.l_2_res_0x7f0a532e);
        if (view_$_findCachedViewById12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById12, this);
        }
        View view_$_findCachedViewById13 = _$_findCachedViewById(R.id.mao);
        if (view_$_findCachedViewById13 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById13, this);
        }
        CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l9y);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        new C05MJ(fragmentActivityRequireActivity, commonItemView3);
        if (!this.d) {
            this.d = true;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy0);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void uV(X.ViewOnClickListenerC821070W2s r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC821070W2s.uV(X.0W2s, android.view.View):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32e0, viewGroup, false);
    }

    public final void vV(int i, int i2, String str, String str2) {
        Context context;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if ((activity != null && activity.isFinishing()) || (context = getContext()) == null) {
                return;
            }
            C0W2K c0w2k = new C0W2K(context);
            String string = getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0w2k.LIZIZ(string);
            c0w2k.LIZJ = str;
            String string2 = getString(R.string.__res_0x7f117efd);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0w2k.LIZLLL = string2;
            c0w2k.LJI = i2;
            c0w2k.LJFF = new ALambdaS144S1100000_19(str2, this, 27);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
        }
    }
}
