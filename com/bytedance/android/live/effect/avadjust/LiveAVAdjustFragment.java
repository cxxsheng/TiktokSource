package com.bytedance.android.live.effect.avadjust;

import X.C071K;
import X.C1435400nLb;
import X.C1437490nOy;
import X.C1437500nOz;
import X.C1437510nP0;
import X.C1621630sBy;
import X.C1917107Wc;
import X.C2276308pC;
import X.C629400Off;
import X.InterfaceC1433380nIL;
import X.InterfaceC1461790o2A;
import Y.ACListenerS18S0200000_4;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.AvAdjustTemplate;
import com.bytedance.android.live.effect.avadjust.lens.LiveLensFragment;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveAVAdjustFragment extends LiveDialogFragment {
    public static final C1437510nP0 Companion = new Object() { // from class: X.0nP0
    };
    public Map<Integer, View> _$_findViewCache;
    public final Lazy avAdjustContext$delegate;
    public final Lazy avAdjustViewModel$delegate;
    public final Lazy colorAdjustFragment$delegate;
    public AvAdjustTemplate.AvAdjustContentType currentContentType;
    public final String eventPage;
    public final Lazy lensFragment$delegate;
    public final Map<AvAdjustTemplate.AvAdjustContentType, Pair<C1917107Wc, Fragment>> tabMap;
    public final LiveEffectContextFactoryDelegate$Type type;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/effect/avadjust/LiveAVAdjustFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveAVAdjustFragment";
    }

    public final String getEventPage() {
        return this.eventPage;
    }

    public final LiveEffectContextFactoryDelegate$Type getType() {
        return this.type;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C1437490nOy getAvAdjustContext() {
        return (C1437490nOy) this.avAdjustContext$delegate.getValue();
    }

    private final LiveColorAdjustFragment getColorAdjustFragment() {
        return (LiveColorAdjustFragment) this.colorAdjustFragment$delegate.getValue();
    }

    private final LiveLensFragment getLensFragment() {
        return (LiveLensFragment) this.lensFragment$delegate.getValue();
    }

    public final AvAdjustViewModel getAvAdjustViewModel() {
        return (AvAdjustViewModel) this.avAdjustViewModel$delegate.getValue();
    }

    private final void initView() {
        boolean z;
        getAvAdjustViewModel().a.observe(this, new C2276308pC(new ALambdaS914S0100000_30(this, 791)));
        C1437490nOy avAdjustContext = getAvAdjustContext();
        avAdjustContext.getClass();
        Integer value = C629400Off.LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            if (!C1437490nOy.LIZLLL) {
                if (VEConfigCenter.getInstance().getValue("ve_camera_stablization", -1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                C1437490nOy.LJ = z;
                C1437490nOy.LIZLLL = true;
            }
            avAdjustContext.LIZ(null);
            avAdjustContext.LIZIZ();
            return;
        }
        avAdjustContext.LIZIZ();
    }

    public final void changeView() {
        boolean z;
        int i;
        for (AvAdjustTemplate.AvAdjustContentType avAdjustContentType : this.tabMap.keySet()) {
            C1917107Wc tabView = getTabView(avAdjustContentType);
            if (tabView != null) {
                if (this.currentContentType == avAdjustContentType) {
                    z = true;
                } else {
                    z = false;
                }
                TextView textView = tabView.a;
                if (textView != null) {
                    if (z) {
                        i = R.color.__res_0x7f061ee2;
                    } else {
                        i = R.color.__res_0x7f061ee3;
                    }
                    textView.setTextColor(C1621630sBy.LJ(i));
                }
                View view = tabView.c;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJJII(view, z);
                }
                tabView.d = z;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bcf);
        setCancelable(true);
    }

    private final Fragment getTabFragment(AvAdjustTemplate.AvAdjustContentType avAdjustContentType) {
        Pair<C1917107Wc, Fragment> pair = this.tabMap.get(avAdjustContentType);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    private final C1917107Wc getTabView(AvAdjustTemplate.AvAdjustContentType avAdjustContentType) {
        Pair<C1917107Wc, Fragment> pair = this.tabMap.get(avAdjustContentType);
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    private final void reportEvent(String str) {
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(this.type).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", this.eventPage);
        AvAdjustTemplate.AvAdjustContentType avAdjustContentType = this.currentContentType;
        if (avAdjustContentType != null) {
            String str2 = AvAdjustTemplate.LIZIZ.get(avAdjustContentType);
            if (str2 == null) {
                str2 = "";
            }
            map.put("tab_title", str2);
        }
        interfaceC1433380nILLJII.sendLog(str, map);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
        }
        return dialogOnCreateDialog;
    }

    public final void changeFragment(AvAdjustTemplate.AvAdjustContentType avAdjustContentType) {
        Fragment tabFragment;
        if (this.currentContentType == avAdjustContentType) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        for (AvAdjustTemplate.AvAdjustContentType avAdjustContentType2 : this.tabMap.keySet()) {
            if (avAdjustContentType != avAdjustContentType2 && (tabFragment = getTabFragment(avAdjustContentType2)) != null) {
                fragmentTransactionBeginTransaction.hide(tabFragment);
            }
        }
        Fragment tabFragment2 = getTabFragment(avAdjustContentType);
        if (tabFragment2 != null) {
            if (tabFragment2.isAdded()) {
                fragmentTransactionBeginTransaction.show(tabFragment2);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.content_layout, tabFragment2);
                fragmentTransactionBeginTransaction.show(tabFragment2);
            }
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.currentContentType = avAdjustContentType;
        reportEvent("livesdk_sound_image_set_tab_show");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            window4.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public final void initTabMap(AvAdjustTemplate avAdjustTemplate) {
        Object colorAdjustFragment;
        C1917107Wc first;
        for (AvAdjustTemplate.AvAdjustContentType avAdjustContentType : avAdjustTemplate.LIZ) {
            C1917107Wc c1917107Wc = null;
            if (this.tabMap.containsKey(avAdjustContentType)) {
                Pair<C1917107Wc, Fragment> pair = this.tabMap.get(avAdjustContentType);
                if (pair != null && (first = pair.getFirst()) != null) {
                    ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(first);
                    if (viewGroupLJIILLIIL != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, first);
                    }
                    c1917107Wc = first;
                }
            } else {
                Context context = getContext();
                if (context != null) {
                    C1917107Wc c1917107Wc2 = new C1917107Wc(context, null, 0);
                    String str = AvAdjustTemplate.LIZIZ.get(avAdjustContentType);
                    if (str == null) {
                        str = "调节";
                    }
                    c1917107Wc2.setTabName(str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1917107Wc2, new ACListenerS18S0200000_4(this, avAdjustContentType, 7));
                    c1917107Wc = c1917107Wc2;
                }
            }
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.u3y);
            if (viewGroup != null) {
                viewGroup.addView(c1917107Wc);
            }
            Map<AvAdjustTemplate.AvAdjustContentType, Pair<C1917107Wc, Fragment>> map = this.tabMap;
            int i = C1437500nOz.LIZ[avAdjustContentType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    getLensFragment().g = (List) ((LiveData) getAvAdjustViewModel().b.getValue()).getValue();
                    colorAdjustFragment = getLensFragment();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                colorAdjustFragment = getColorAdjustFragment();
            }
            map.put(avAdjustContentType, new Pair<>(c1917107Wc, colorAdjustFragment));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nP3
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    public LiveAVAdjustFragment(LiveEffectContextFactoryDelegate$Type type, String eventPage) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.type = type;
        this.eventPage = eventPage;
        this._$_findViewCache = new LinkedHashMap();
        this.colorAdjustFragment$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 466));
        this.lensFragment$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 467));
        this.avAdjustViewModel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(19));
        this.avAdjustContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 465));
        this.tabMap = new LinkedHashMap();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aef, viewGroup, false);
    }
}
