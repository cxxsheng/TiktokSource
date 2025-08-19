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
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecondLevelFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1436890nO0 extends C04YA {
    public static final /* synthetic */ int j = 0;
    public C1434120nJX d;
    public C04YA g;
    public boolean h;
    public Map<Integer, View> c = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type e = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public String f = "";

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/PreViewBeautyFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PreViewBeautyFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void uV() {
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZL(C1431860nFt.LJIIIIZZ) > 0) {
            _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(0);
            _$_findCachedViewById(R.id.bva).setAlpha(0.5f);
            _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(0.5f);
            return;
        }
        _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(8);
        _$_findCachedViewById(R.id.bva).setAlpha(1.0f);
        if (this.h) {
            C04YA c04ya = this.g;
            if (c04ya instanceof LiveBeautySecondLevelFragment) {
                LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = (LiveBeautySecondLevelFragment) c04ya;
                if (liveBeautySecondLevelFragment == null || !liveBeautySecondLevelFragment.f) {
                    return;
                }
                _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(1.0f);
                return;
            }
        }
        _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(1.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        C04YA c04ya;
        super.onHiddenChanged(z);
        if (!isViewValid()) {
            return;
        }
        if (this.h && (c04ya = this.g) != null) {
            c04ya.onHiddenChanged(z);
        }
        uV();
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View view_$_findCachedViewById;
        LiveSmallItemBeautyFragment liveSmallItemBeautyFragmentLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.h) {
            _$_findCachedViewById(R.id.yl3).setVisibility(0);
            _$_findCachedViewById(R.id.yl2).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.yl3).setVisibility(8);
            _$_findCachedViewById(R.id.yl2).setVisibility(0);
        }
        LiveEffectContextFactoryDelegate$Type type = this.e;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.v4__res_0x7f0a90b8);
        if (this.h) {
            view_$_findCachedViewById = _$_findCachedViewById(R.id.yl3);
        } else {
            view_$_findCachedViewById = _$_findCachedViewById(R.id.yl2);
        }
        C1437150nOQ c1437150nOQ = new C1437150nOQ(view_$_findCachedViewById2, view_$_findCachedViewById, R.layout.__res_0x7f0d3b27, R.layout.__res_0x7f0d3b25);
        c1437150nOQ.LJ = this.d;
        if (this.h) {
            String eventPage = this.f;
            Intrinsics.checkNotNullParameter(eventPage, "eventPage");
            Intrinsics.checkNotNullParameter(type, "type");
            LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = new LiveBeautySecondLevelFragment();
            liveBeautySecondLevelFragment.e = view_$_findCachedViewById2;
            liveBeautySecondLevelFragment.g = view_$_findCachedViewById;
            liveBeautySecondLevelFragment.n = eventPage;
            liveBeautySecondLevelFragment.k = c1437150nOQ.LJ;
            liveBeautySecondLevelFragment.l = type;
            liveSmallItemBeautyFragmentLIZ = liveBeautySecondLevelFragment;
        } else {
            liveSmallItemBeautyFragmentLIZ = C1437100nOL.LIZ(type, c1437150nOQ);
        }
        this.g = liveSmallItemBeautyFragmentLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.bva, liveSmallItemBeautyFragmentLIZ);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        uV();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0st_res_0x7f0aae6c), new View.OnClickListener() { // from class: X.04e6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1188304e6.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1188304e6 viewOnClickListenerC1188304e6, View view2) {
                String simpleName;
                viewOnClickListenerC1188304e6.getClass();
                ToastUtil.centerToast(R.string.__res_0x7f11961c);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1188304e6.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.PreViewBeautyFragment$initView$1", "com_bytedance_android_live_effect_beauty_PreViewBeautyFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (this.h) {
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.bva), C1621630sBy.LIZJ(150.0f));
            LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.bva), C1621630sBy.LIZJ(24.0f));
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), C1621630sBy.LIZJ(17.0f));
            LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), C1621630sBy.LIZJ(12.0f));
            LayoutParamExtensionsKt.LJIILIIL(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), C1621630sBy.LIZJ(16.0f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b14, viewGroup, false);
    }
}
