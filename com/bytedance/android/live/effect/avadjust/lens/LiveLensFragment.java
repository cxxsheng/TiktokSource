package com.bytedance.android.live.effect.avadjust.lens;

import X.C04AZ;
import X.C04YA;
import X.C1435400nLb;
import X.C1437410nOq;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.InterfaceC1433380nIL;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.lens.LiveLensFragment;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveLensFragment extends C04YA {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final String d;
    public Map<Integer, View> e;
    public Sticker f;
    public List<C1437410nOq> g;
    public final int h;
    public final Lazy j;
    public final List<C04AZ> k;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/avadjust/lens/LiveLensFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveLensFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        LiveLensAdapter liveLensAdapter = (LiveLensAdapter) this.j.getValue();
        liveLensAdapter.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveLensAdapter.b).LIZIZ().LIZIZ().LJ(liveLensAdapter.h);
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LiveLensAdapter liveLensAdapter = (LiveLensAdapter) this.j.getValue();
        liveLensAdapter.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveLensAdapter.b).LIZIZ().LIZIZ().LIZ(liveLensAdapter.h);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public LiveLensFragment(LiveEffectContextFactoryDelegate$Type type, String eventPage) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.c = type;
        this.d = eventPage;
        this.e = new LinkedHashMap();
        this.h = R.layout.__res_0x7f0d3b15;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 469));
        this.k = new ArrayList();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061ef2), C1621630sBy.LJ(R.color.__res_0x7f061eef), C1621630sBy.LJ(R.color.__res_0x7f061eee));
        ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nOG
            @Override // X.InterfaceC1394760mI3
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZLLL(int i) {
                String strLJFF;
                C1434790nKc smallItemConfig;
                LiveLensFragment liveLensFragment = this.LIZ;
                if (liveLensFragment.f == null) {
                    return;
                }
                List<String> list = LiveEffectContext.LJII;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveLensFragment.c).LIZ();
                Sticker sticker = this.LIZ.f;
                Intrinsics.checkNotNull(sticker);
                Sticker sticker2 = this.LIZ.f;
                if (sticker2 == null || (smallItemConfig = sticker2.getSmallItemConfig()) == null || (strLJFF = smallItemConfig.LJFF()) == null) {
                    strLJFF = "";
                }
                Sticker sticker3 = this.LIZ.f;
                Intrinsics.checkNotNull(sticker3);
                iLiveEffectComposerManagerLIZ.LLLZIL("live_adjustment", sticker, strLJFF, C1434810nKe.LIZJ(i, sticker3), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setAdapter((RecyclerView.Adapter) this.j.getValue());
        List<C1437410nOq> list = this.g;
        if (list != null) {
            LiveLensAdapter liveLensAdapter = (LiveLensAdapter) this.j.getValue();
            liveLensAdapter.getClass();
            ((ArrayList) liveLensAdapter.c).clear();
            ((ArrayList) liveLensAdapter.c).addAll(list);
            liveLensAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b12, viewGroup, false);
    }

    public final void uV(String str, String str2, HashMap<String, String> map) {
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(this.c).LJII();
        map.put("event_page", this.d);
        map.put("effect_name", str2);
        interfaceC1433380nILLJII.sendLog(str, map);
    }
}
