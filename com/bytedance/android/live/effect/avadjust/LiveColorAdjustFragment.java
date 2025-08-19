package com.bytedance.android.live.effect.avadjust;

import X.C04YA;
import X.C07IB;
import X.C1434470nK6;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435400nLb;
import X.C1436580nNV;
import X.C1437300nOf;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433380nIL;
import X.InterfaceC1434860nKj;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS67S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustAdapter;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustFragment;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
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
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class LiveColorAdjustFragment extends C04YA {
    public static final int o = UtilityKotlinExtentionsKt.LJIIJ(15);
    public final LiveEffectContextFactoryDelegate$Type c;
    public final String d;
    public Map<Integer, View> e;
    public Sticker f;
    public final int g;
    public final C1437300nOf h;
    public final Lazy j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public int f5754m;
    public final C1436580nNV n;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/avadjust/LiveColorAdjustFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveColorAdjustFragment";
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

    public final LiveColorAdjustAdapter uV() {
        return (LiveColorAdjustAdapter) this.j.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        LiveColorAdjustAdapter liveColorAdjustAdapterUV = uV();
        liveColorAdjustAdapterUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveColorAdjustAdapterUV.b).LIZIZ().LIZIZ().LJ(liveColorAdjustAdapterUV.h);
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LiveColorAdjustAdapter liveColorAdjustAdapterUV = uV();
        liveColorAdjustAdapterUV.getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveColorAdjustAdapterUV.b).LIZIZ().LIZIZ().LIZ(liveColorAdjustAdapterUV.h);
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

    public final void vV(String str) {
        String name;
        String effectId;
        C1434790nKc smallItemConfig;
        C1434790nKc smallItemConfig2;
        C1434790nKc smallItemConfig3;
        String strLJFF;
        if (isDestroyed() || _$_findCachedViewById(R.id.d78) == null) {
            return;
        }
        if (!InterfaceC1432320nGd.LJ.LIZ(this.c).booleanValue()) {
            _$_findCachedViewById(R.id.d78).setVisibility(8);
            if (_$_findCachedViewById(R.id.yl0) != null) {
                _$_findCachedViewById(R.id.yl0).setAlpha(0.75f);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.c).LIZ().refresh(false, str);
            return;
        }
        if (_$_findCachedViewById(R.id.yl0) != null) {
            _$_findCachedViewById(R.id.yl0).setAlpha(1.0f);
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.c).LIZ().refresh(false, str);
        Sticker sticker = this.f;
        Integer numValueOf = null;
        if (sticker != null && sticker.getSmallItemConfig() != null) {
            _$_findCachedViewById(R.id.d78).setVisibility(0);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.d78);
            Sticker sticker2 = this.f;
            if (sticker2 != null) {
                name = sticker2.getName();
            } else {
                name = null;
            }
            view_$_findCachedViewById.setTag(name);
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.c).LIZ();
            Sticker sticker3 = this.f;
            String str2 = "";
            if (sticker3 == null || (effectId = sticker3.getEffectId()) == null) {
                effectId = "";
            }
            Sticker sticker4 = this.f;
            if (sticker4 != null && (smallItemConfig3 = sticker4.getSmallItemConfig()) != null && (strLJFF = smallItemConfig3.LJFF()) != null) {
                str2 = strLJFF;
            }
            Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(effectId, str2);
            if (fLLLZLL == null) {
                Sticker sticker5 = this.f;
                Intrinsics.checkNotNull(sticker5);
                Sticker sticker6 = this.f;
                if (sticker6 != null && (smallItemConfig2 = sticker6.getSmallItemConfig()) != null) {
                    numValueOf = Integer.valueOf(smallItemConfig2.LIZ());
                }
                Intrinsics.checkNotNull(numValueOf);
                fLLLZLL = Float.valueOf(C1434810nKe.LIZJ(numValueOf.intValue(), sticker5));
            }
            Sticker sticker7 = this.f;
            Intrinsics.checkNotNull(sticker7);
            int iLIZIZ = C1434810nKe.LIZIZ(sticker7, fLLLZLL.floatValue());
            ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).setPercent(iLIZIZ);
            this.f5754m = iLIZIZ;
            Sticker sticker8 = this.f;
            if (sticker8 != null && (smallItemConfig = sticker8.getSmallItemConfig()) != null && smallItemConfig.LIZIZ()) {
                ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).LIZLLL(50, -50, 0, false);
            } else {
                ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).LIZLLL(100, 0, 0, true);
            }
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = C1435400nLb.LIZ(this.c).LIZ();
            Sticker sticker9 = this.f;
            Intrinsics.checkNotNull(sticker9);
            iLiveEffectComposerManagerLIZ2.addCurrentSticker("live_adjustment", sticker9, "LiveColorAdjustFragment_refreshView");
            return;
        }
        _$_findCachedViewById(R.id.d78).setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nNV] */
    public LiveColorAdjustFragment(LiveEffectContextFactoryDelegate$Type type, String eventPage) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.c = type;
        this.d = eventPage;
        this.e = new LinkedHashMap();
        this.g = R.layout.__res_0x7f0d3b15;
        this.h = new C1437300nOf("live_adjustment");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 468));
        this.n = new InterfaceC1434860nKj() { // from class: X.0nNV
            @Override // X.InterfaceC1434860nKj
            public final void onError() throws JSONException {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ylz);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
                if (C1434330nJs.LIZ.getValue().booleanValue()) {
                    this.LIZ.h.LJIJ();
                }
            }

            @Override // X.InterfaceC1434860nKj
            public final void onSuccess(List<Sticker> stickerList) {
                Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                if (stickerList.isEmpty()) {
                    C1436050nMe.LIZLLL(1000, "live_adjustment", "empty list");
                }
                LiveColorAdjustAdapter liveColorAdjustAdapterUV = this.LIZ.uV();
                liveColorAdjustAdapterUV.getClass();
                ((ArrayList) liveColorAdjustAdapterUV.c).clear();
                ((ArrayList) liveColorAdjustAdapterUV.c).addAll(stickerList);
                liveColorAdjustAdapterUV.notifyDataSetChanged();
                if (InterfaceC1432320nGd.LJ.LIZ(this.LIZ.c).booleanValue()) {
                    this.LIZ.f = stickerList.get(0);
                }
                if (this.LIZ._$_findCachedViewById(R.id.ylz) != null) {
                    this.LIZ._$_findCachedViewById(R.id.ylz).setVisibility(8);
                }
                this.LIZ.vV("LiveColorAdjustFragment_colorAdjustLoadCallback_onSuccess");
            }
        };
    }

    public static void wV(LiveColorAdjustFragment liveColorAdjustFragment, String str) {
        String name;
        HashMap<String, String> map = new HashMap<>();
        liveColorAdjustFragment.getClass();
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(liveColorAdjustFragment.c).LJII();
        map.put("event_page", liveColorAdjustFragment.d);
        Sticker sticker = liveColorAdjustFragment.f;
        if (sticker == null || (name = sticker.getName()) == null) {
            name = "";
        }
        map.put("icon_title", name);
        interfaceC1433380nILLJII.sendLog(str, map);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS67S0100000_30(this, 16));
        Context context = getContext();
        if (context != null) {
            liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
            int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.ylz);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
        loadingStatusView.setBuilder(c07ibLIZ);
        ((LoadingStatusView) _$_findCachedViewById(R.id.ylz)).LIZLLL();
        ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061ee7), C1621630sBy.LJ(R.color.__res_0x7f061ee8), C1621630sBy.LJ(R.color.__res_0x7f061eee));
        ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).setDefaultCircleConfig(R.color.white);
        ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).setDefaultCircleRadius(C1621630sBy.LIZJ(3.0f));
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(_$_findCachedViewById(R.id.d77), R.id.icon);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(_$_findCachedViewById(R.id.d77), R.id.v49);
        ((AdjustPercentBar) _$_findCachedViewById(R.id.d78)).setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nNW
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
                LiveColorAdjustFragment liveColorAdjustFragment = this.LIZ;
                if (liveColorAdjustFragment.f == null) {
                    return;
                }
                List<String> list = LiveEffectContext.LJII;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveColorAdjustFragment.c).LIZ();
                Sticker sticker = this.LIZ.f;
                Intrinsics.checkNotNull(sticker);
                Sticker sticker2 = this.LIZ.f;
                if (sticker2 == null || (smallItemConfig = sticker2.getSmallItemConfig()) == null || (strLJFF = smallItemConfig.LJFF()) == null) {
                    strLJFF = "";
                }
                Sticker sticker3 = this.LIZ.f;
                Intrinsics.checkNotNull(sticker3);
                iLiveEffectComposerManagerLIZ.LLLZIL("live_adjustment", sticker, strLJFF, C1434810nKe.LIZJ(i, sticker3), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                LiveColorAdjustFragment liveColorAdjustFragment2 = this.LIZ;
                if (liveColorAdjustFragment2.f5754m != 0 ? i == 0 : i != 0) {
                    LiveColorAdjustAdapter liveColorAdjustAdapterUV = liveColorAdjustFragment2.uV();
                    int i2 = liveColorAdjustAdapterUV.d;
                    if (i2 >= 0 && i2 < ((ArrayList) liveColorAdjustAdapterUV.c).size()) {
                        liveColorAdjustAdapterUV.notifyItemChanged(liveColorAdjustAdapterUV.d);
                    }
                }
                this.LIZ.f5754m = i;
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).setAdapter(uV());
        ((RecyclerView) _$_findCachedViewById(R.id.yl0)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0nic
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                if (parent.getChildAdapterPosition(view2) == 0) {
                    outRect.set(LiveColorAdjustFragment.o, 0, 0, 0);
                } else {
                    outRect.set(0, 0, 0, 0);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.d77), new ACListenerS41S0100000_3(this, 37));
        vV("LiveColorAdjustFragment_colorAdjustInitView");
        List<String> list = LiveEffectContext.LJII;
        C1434470nK6.LIZIZ(C1435400nLb.LIZ(this.c).LIZIZ().LJIIZILJ(), this.n, 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b0a, viewGroup, false);
    }
}
