package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.beauty.LiveBeautyTemplateDetailFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435290nLQ extends C04YA {
    public static final /* synthetic */ int h = 0;
    public C1434120nJX d;
    public LiveBeautyTemplateDetailFragment f;
    public Map<Integer, View> c = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type e = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public String g = "";

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/LiveBeautyTemplateFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBeautyTemplateFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!isViewValid()) {
            return;
        }
        LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment = this.f;
        if (liveBeautyTemplateDetailFragment != null) {
            liveBeautyTemplateDetailFragment.onHiddenChanged(z);
        }
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.e).LIZ().LLZL(C1431860nFt.LJIIIIZZ) <= 0 && C1435400nLb.LIZ(this.e).LIZ().LLZL(C1431860nFt.LJIIJ) <= 0) {
            _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(8);
            _$_findCachedViewById(R.id.bva).setAlpha(1.0f);
            _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(1.0f);
        } else {
            _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(0);
            _$_findCachedViewById(R.id.bva).setAlpha(0.5f);
            _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(0.5f);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AdjustPercentBar adjustPercentBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LiveEffectContextFactoryDelegate$Type type = this.e;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.v4__res_0x7f0a90b8);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.yl2);
        new C1437150nOQ(view_$_findCachedViewById, view_$_findCachedViewById2, R.layout.__res_0x7f0d3b27, R.layout.__res_0x7f0d3b25);
        String eventPage = this.g;
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(type, "type");
        LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment = new LiveBeautyTemplateDetailFragment();
        liveBeautyTemplateDetailFragment.h = eventPage;
        liveBeautyTemplateDetailFragment.e = view_$_findCachedViewById;
        if (view_$_findCachedViewById2 instanceof AdjustPercentBar) {
            adjustPercentBar = (AdjustPercentBar) view_$_findCachedViewById2;
        } else {
            adjustPercentBar = null;
        }
        liveBeautyTemplateDetailFragment.f = adjustPercentBar;
        liveBeautyTemplateDetailFragment.g = type;
        this.f = liveBeautyTemplateDetailFragment;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        LiveBeautyTemplateDetailFragment liveBeautyTemplateDetailFragment2 = this.f;
        Intrinsics.checkNotNull(liveBeautyTemplateDetailFragment2);
        fragmentTransactionBeginTransaction.add(R.id.bva, liveBeautyTemplateDetailFragment2);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.e).LIZ().LLZL(C1431860nFt.LJIIIIZZ) <= 0 && C1435400nLb.LIZ(this.e).LIZ().LLZL(C1431860nFt.LJIIJ) <= 0) {
            _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(8);
            _$_findCachedViewById(R.id.bva).setAlpha(1.0f);
            _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(1.0f);
        } else {
            _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(0);
            _$_findCachedViewById(R.id.bva).setAlpha(0.5f);
            _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(0.5f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0st_res_0x7f0aae6c), new View.OnClickListener() { // from class: X.04e5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1188204e5.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1188204e5 viewOnClickListenerC1188204e5, View view2) {
                String simpleName;
                viewOnClickListenerC1188204e5.getClass();
                ToastUtil.centerToast(R.string.__res_0x7f11961c);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1188204e5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.LiveBeautyTemplateFragment$initView$1", "com_bytedance_android_live_effect_beauty_LiveBeautyTemplateFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.bva), C1621630sBy.LIZJ(140.0f));
        LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.yl2), C1621630sBy.LIZJ(180.0f));
        LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.bva), 0);
        LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), 0);
        String eventPage2 = this.g;
        Intrinsics.checkNotNullParameter(eventPage2, "eventPage");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        C1425000n4p.LIZIZ("livesdk_beauty_model_tab_show", eventPage2, map);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b14, viewGroup, false);
    }
}
