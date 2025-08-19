package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC820940W2f extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo, C0W6B {
    public static final String[] k = {"my_music_songs", "my_playlist", "video_sync_to_luna"};
    public static final String[] l = {"myself_only", "friends_only", "public"};

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f2361m = {"", "not_allow", "allow"};
    public Map<Integer, View> c = new LinkedHashMap();
    public int d;
    public int e;
    public int f;
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6B> g;
    public final InterfaceC820910W2c h;
    public Pair<Integer, Integer> j;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerMusicFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerMusicFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public ViewOnClickListenerC820940W2f() {
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        this.g = c2397761Imx.providePushSettingChangePresenter();
        this.h = c2397761Imx.getLoadingController();
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        if (isViewValid()) {
            this.h.LIZ();
            if (this.j != null && getContext() != null) {
                DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f117d7e).show();
            }
        }
        this.j = null;
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        this.h.LJ();
        Pair<Integer, Integer> pair = this.j;
        if (pair != null) {
            int iIntValue = pair.getFirst().intValue();
            int iIntValue2 = pair.getSecond().intValue();
            MusicPluginGlueService.LJ().LIZLLL();
            C821560W4p c821560W4p = C821560W4p.LIZ;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        c821560W4p.LJIIIIZZ(iIntValue2);
                    }
                } else {
                    c821560W4p.LJII(iIntValue2);
                }
            } else {
                c821560W4p.LJI(iIntValue2);
            }
            if (isViewValid()) {
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            wV(iIntValue2);
                        }
                    } else {
                        ((CommonItemView) _$_findCachedViewById(R.id.l_w_res_0x7f0a529e)).setRightText(vV(iIntValue2));
                        this.e = iIntValue2;
                    }
                } else {
                    ((CommonItemView) _$_findCachedViewById(R.id.l_v_res_0x7f0a529d)).setRightText(vV(iIntValue2));
                    this.d = iIntValue2;
                }
            }
        }
        this.j = null;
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
            OperateMonitor.onClick(view, ViewOnClickListenerC820940W2f.class.getName());
            uV(this, view);
        }
    }

    public final void wV(int i) {
        boolean z;
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.meu);
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        commonItemView.setChecked(z);
        this.f = i;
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

    public final String vV(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                String string = getString(R.string.__res_0x7f117e7a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = getString(R.string.__res_0x7f117e75);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = getString(R.string.__res_0x7f117e78);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.h.LIZIZ(getContext());
        this.g.LJJ(this);
        MusicPluginGlueService.LJ().LIZLLL();
        C821560W4p c821560W4p = C821560W4p.LIZ;
        int iLIZ = c821560W4p.LIZ();
        ((CommonItemView) _$_findCachedViewById(R.id.l_v_res_0x7f0a529d)).setRightText(vV(iLIZ));
        this.d = iLIZ;
        int iLJ = c821560W4p.LJ();
        ((CommonItemView) _$_findCachedViewById(R.id.l_w_res_0x7f0a529e)).setRightText(vV(iLJ));
        this.e = iLJ;
        wV(c821560W4p.LJFF());
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f111594);
        }
        if (this.f == 0) {
            _$_findCachedViewById(R.id.meu).setVisibility(8);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_v_res_0x7f0a529d);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, this);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.l_w_res_0x7f0a529e);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, this);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.meu);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void uV(final X.ViewOnClickListenerC820940W2f r21, android.view.View r22) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC820940W2f.uV(X.0W2f, android.view.View):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32df, viewGroup, false);
    }
}
