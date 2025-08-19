package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyListFragment;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435280nLP extends C04YA {
    public static final /* synthetic */ int h = 0;
    public C1434120nJX d;
    public LiveBodyBeautyListFragment f;
    public boolean g;
    public Map<Integer, View> c = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type e = LiveEffectContextFactoryDelegate$Type.DEFAULT;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/body/LiveBodyBeautyFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBodyBeautyFragment";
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
        boolean z2;
        super.onHiddenChanged(z);
        if (!isViewValid()) {
            return;
        }
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZL("livebody") > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        uV(z2);
    }

    public final void uV(boolean z) {
        if (z) {
            List<String> list = LiveEffectContext.LJII;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0st_res_0x7f0aae6c), new ACListenerS40S0100000_2(C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZIL("livebody"), 320));
            _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(0);
            _$_findCachedViewById(R.id.b2b).setAlpha(0.5f);
            _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(0.5f);
            return;
        }
        _$_findCachedViewById(R.id._0st_res_0x7f0aae6c).setVisibility(8);
        _$_findCachedViewById(R.id.b2b).setAlpha(1.0f);
        LiveBodyBeautyListFragment liveBodyBeautyListFragment = this.f;
        if (liveBodyBeautyListFragment == null || !liveBodyBeautyListFragment.e) {
            return;
        }
        _$_findCachedViewById(R.id.v4__res_0x7f0a90b8).setAlpha(1.0f);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        View view_$_findCachedViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        boolean z = false;
        if (this.g) {
            _$_findCachedViewById(R.id.b2d).setVisibility(0);
            _$_findCachedViewById(R.id.b2c).setVisibility(8);
            i = R.layout.__res_0x7f0d3b1a;
            i2 = R.layout.__res_0x7f0d3b1b;
        } else {
            _$_findCachedViewById(R.id.b2d).setVisibility(8);
            _$_findCachedViewById(R.id.b2c).setVisibility(0);
            i = R.layout.__res_0x7f0d3b27;
            i2 = R.layout.__res_0x7f0d3b25;
        }
        LiveEffectContextFactoryDelegate$Type type = this.e;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.v4__res_0x7f0a90b8);
        if (this.g) {
            view_$_findCachedViewById = _$_findCachedViewById(R.id.b2d);
        } else {
            view_$_findCachedViewById = _$_findCachedViewById(R.id.b2c);
        }
        new C1437150nOQ(view_$_findCachedViewById2, view_$_findCachedViewById, i, i2);
        boolean z2 = this.g;
        Intrinsics.checkNotNullParameter(type, "type");
        LiveBodyBeautyListFragment liveBodyBeautyListFragment = new LiveBodyBeautyListFragment();
        liveBodyBeautyListFragment.f = view_$_findCachedViewById2;
        liveBodyBeautyListFragment.g = view_$_findCachedViewById;
        liveBodyBeautyListFragment.h = i;
        liveBodyBeautyListFragment.j = i2;
        liveBodyBeautyListFragment.k = type;
        liveBodyBeautyListFragment.l = z2;
        this.f = liveBodyBeautyListFragment;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.b2b, liveBodyBeautyListFragment);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZL("livebody") > 0) {
            z = true;
        }
        uV(z);
        if (this.g) {
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.b2b), C1621630sBy.LIZJ(102.0f));
            LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.b2b), C1621630sBy.LIZJ(32.0f));
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), C1621630sBy.LIZJ(17.0f));
            LayoutParamExtensionsKt.LJIIJJI(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), C1621630sBy.LIZJ(52.0f));
            LayoutParamExtensionsKt.LJIILIIL(_$_findCachedViewById(R.id.v4__res_0x7f0a90b8), C1621630sBy.LIZJ(16.0f));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b10, viewGroup, false);
    }
}
