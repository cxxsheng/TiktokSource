package com.bytedance.android.live.effect;

import X.C071K;
import X.C07IB;
import X.C1437730nPM;
import X.C1437750nPO;
import X.C1621630sBy;
import X.InterfaceC1432320nGd;
import X.InterfaceC1437650nPE;
import X.InterfaceC1437680nPH;
import X.InterfaceC1437780nPR;
import Y.ACListenerS40S0100000_2;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.soundeffect.AudioWaveView;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveSoundEffectDialogFragment extends LiveDialogFragment {
    public static final C1437730nPM Companion = new Object() { // from class: X.0nPM
    };
    public static final short[] mockSoundData = {100, 1000, 18000, -18000, -1000, -100};
    public LiveSoundEffectHelper soundHelper;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public final Lazy soundAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 457));

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/effect/LiveSoundEffectDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveSoundEffectDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C1437750nPO getSoundAdapter() {
        return (C1437750nPO) this.soundAdapter$delegate.getValue();
    }

    public final C1437750nPO initAdapter() {
        return new C1437750nPO(this.soundHelper, this.type);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1437750nPO soundAdapter = getSoundAdapter();
        LiveSoundEffectHelper liveSoundEffectHelper = soundAdapter.c;
        if (liveSoundEffectHelper != null && liveSoundEffectHelper.g.contains(soundAdapter)) {
            liveSoundEffectHelper.g.remove(soundAdapter);
        }
        QmiHandler.removeCallbacksAndMessages2(soundAdapter.f, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1437750nPO soundAdapter = getSoundAdapter();
        LiveSoundEffectHelper liveSoundEffectHelper = soundAdapter.c;
        if (liveSoundEffectHelper != null && !liveSoundEffectHelper.g.contains(soundAdapter)) {
            liveSoundEffectHelper.g.add(soundAdapter);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
        }
    }

    private final void initView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 316));
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.ypw);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c));
        loadingStatusView.setBuilder(c07ibLIZ);
        ((LoadingStatusView) _$_findCachedViewById(R.id.ypw)).LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4pl_res_0x7f0ac71c), new ACListenerS40S0100000_2(this, 317));
        ((RecyclerView) _$_findCachedViewById(R.id.wqb)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.wqb)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05U9
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b5f);
                } else {
                    outRect.left = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b5e);
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.wqb)).setAdapter(getSoundAdapter());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0nP9] */
    public final void syncSoundEffectItems() {
        ArrayList<Sticker> arrayList;
        Long lLIZ;
        Integer numValueOf;
        int i;
        LiveSoundEffectHelper liveSoundEffectHelper = this.soundHelper;
        if (liveSoundEffectHelper != null) {
            if (liveSoundEffectHelper.c) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.ypw);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                LiveSoundEffectHelper liveSoundEffectHelper2 = this.soundHelper;
                AtomicBoolean atomicBoolean = null;
                if (liveSoundEffectHelper2 != null && ((lLIZ = InterfaceC1432320nGd.LJJIL.LIZ(liveSoundEffectHelper2.a)) == null || lLIZ.longValue() != 0)) {
                    Iterator<Sticker> it = liveSoundEffectHelper2.f.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Sticker next = it.next();
                        long id = next.getId();
                        if (lLIZ != null && id == lLIZ.longValue()) {
                            if (next != null && (numValueOf = Integer.valueOf(liveSoundEffectHelper2.f.indexOf(next))) != null) {
                                int iIntValue = numValueOf.intValue();
                                RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wqb);
                                if (recyclerView != null) {
                                    recyclerView.scrollToPosition(iIntValue);
                                }
                                getSoundAdapter().g = iIntValue;
                                TextView textView = (TextView) _$_findCachedViewById(R.id._2_x_res_0x7f0abe55);
                                if (textView != null) {
                                    if (iIntValue == 0) {
                                        i = R.string.__res_0x7f119606;
                                    } else {
                                        i = R.string.__res_0x7f119605;
                                    }
                                    textView.setText(i);
                                }
                            }
                        }
                    }
                }
                C1437750nPO soundAdapter = getSoundAdapter();
                LiveSoundEffectHelper liveSoundEffectHelper3 = this.soundHelper;
                if (liveSoundEffectHelper3 != null) {
                    arrayList = liveSoundEffectHelper3.f;
                    atomicBoolean = liveSoundEffectHelper3.d;
                } else {
                    arrayList = null;
                }
                soundAdapter.getClass();
                if (arrayList != null && atomicBoolean != null) {
                    soundAdapter.d = arrayList;
                    soundAdapter.notifyDataSetChanged();
                    if (atomicBoolean.get() && LiveEffectSettings.LIVE_SOUND_EFFECT_REMEMBER.getValue().booleanValue() && soundAdapter.LLLLIL() != null) {
                        Sticker stickerLLLLIL = soundAdapter.LLLLIL();
                        Intrinsics.checkNotNull(stickerLLLLIL);
                        soundAdapter.LLLLJI(stickerLLLLIL, true);
                        atomicBoolean.set(false);
                        return;
                    }
                    if (!atomicBoolean.get()) {
                        return;
                    }
                    soundAdapter.g = 0;
                    Sticker stickerLLLLIL2 = soundAdapter.LLLLIL();
                    Intrinsics.checkNotNull(stickerLLLLIL2);
                    soundAdapter.LLLLJI(stickerLLLLIL2, true);
                    atomicBoolean.set(false);
                    return;
                }
                return;
            }
            LiveSoundEffectHelper.LIZIZ(liveSoundEffectHelper, new InterfaceC1437650nPE() { // from class: X.0nP9
                @Override // X.InterfaceC1437650nPE
                public final void onError() {
                    LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.ypw);
                    if (loadingStatusView != null) {
                        loadingStatusView.LIZJ();
                    }
                }

                @Override // X.InterfaceC1437650nPE
                public final void onSuccess(List<Sticker> stickerList) {
                    Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                    if (!Lists.isEmpty(stickerList)) {
                        this.LIZ.syncSoundEffectItems();
                    } else {
                        C1436050nMe.LIZLLL(1000, "livesoundeffect", "empty list");
                    }
                }
            }, 2);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bcf);
        setCancelable(true);
        LiveSoundEffectHelper liveSoundEffectHelper = this.soundHelper;
        if (liveSoundEffectHelper != null) {
            liveSoundEffectHelper.l = new InterfaceC1437780nPR() { // from class: X.0nPL
                @Override // X.InterfaceC1437780nPR
                public final void LIZ(boolean z) {
                    this.LIZ.showAuditionArea(z);
                }
            };
            liveSoundEffectHelper.f5780m = new InterfaceC1437680nPH() { // from class: X.0nPG
                @Override // X.InterfaceC1437680nPH
                public final void LIZ(boolean z, boolean z2) {
                    TextView textView;
                    int i;
                    if (z && (textView = (TextView) this.LIZ._$_findCachedViewById(R.id._2_x_res_0x7f0abe55)) != null) {
                        if (z2) {
                            i = R.string.__res_0x7f119606;
                        } else {
                            i = R.string.__res_0x7f119605;
                        }
                        textView.setText(i);
                    }
                }
            };
        }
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setStatusBarColor(0);
        }
    }

    public final void showAuditionArea(boolean z) {
        if (!z) {
            _$_findCachedViewById(R.id.a_e_res_0x7f0a0c4e).setVisibility(8);
            ((AudioWaveView) _$_findCachedViewById(R.id.a7i)).LIZ();
            return;
        }
        int iLJIL = C1621630sBy.LJIL();
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id.ypu));
        constraintSet.connect(_$_findCachedViewById(R.id.a_e_res_0x7f0a0c4e).getId(), 4, _$_findCachedViewById(R.id.ypq).getId(), 3, ((iLJIL / 2) - _$_findCachedViewById(R.id.ypq).getHeight()) - (_$_findCachedViewById(R.id.a_e_res_0x7f0a0c4e).getHeight() / 2));
        constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.ypu));
        _$_findCachedViewById(R.id.a_e_res_0x7f0a0c4e).setVisibility(0);
        AudioWaveView audioWaveView = (AudioWaveView) _$_findCachedViewById(R.id.a7i);
        short[] data = mockSoundData;
        audioWaveView.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        audioWaveView.c = data;
        AudioWaveView audioWaveView2 = (AudioWaveView) _$_findCachedViewById(R.id.a7i);
        audioWaveView2.n = false;
        Iterator<ValueAnimator> it = audioWaveView2.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ValueAnimator next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ValueAnimator valueAnimator = next;
            int viewAnimatorHeight = audioWaveView2.getViewAnimatorHeight();
            valueAnimator.setIntValues(audioWaveView2.f, viewAnimatorHeight);
            valueAnimator.setDuration((audioWaveView2.f5779m * viewAnimatorHeight) / audioWaveView2.e);
            valueAnimator.start();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        syncSoundEffectItems();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b05, viewGroup, false);
    }
}
