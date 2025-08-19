package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import X.AbstractC1432490nGu;
import X.C0XNL;
import X.C1303904wk;
import X.C1432390nGk;
import X.C1432400nGl;
import X.C1432560nH1;
import X.InterfaceC1423760n2p;
import X.InterfaceC1616790s4A;
import X.InterfaceC415360GAh;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.AObserverS260S0100000_30;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes25.dex */
public final class StickerNormalTabView extends AbstractC1432490nGu {
    public final WeakReference<LifecycleOwner> d;
    public final String e;
    public final StickerNormalTabDataSourceType f;
    public final String g;
    public final boolean h;
    public final String i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public LiveStickerDialogListAdapter f5784m;

    private final TextView getEmptyTextView() {
        return (TextView) this.l.getValue();
    }

    private final RecyclerView getStickerList() {
        return (RecyclerView) this.k.getValue();
    }

    public final LoadingStatusView getLoading() {
        return (LoadingStatusView) this.j.getValue();
    }

    @Override // X.AbstractC1432490nGu
    public final void E1() {
        D1(getLoading(), new ACListenerS40S0100000_2(this, 338));
        this.f5784m = new LiveStickerDialogListAdapter(getType(), getScene(), this.e, this.i, new WeakReference(getStickerList()));
        RecyclerView stickerList = getStickerList();
        if (stickerList != null) {
            stickerList.setLayoutManager(new SSGridLayoutManager(getContext(), 5, 1));
        }
        RecyclerView stickerList2 = getStickerList();
        if (stickerList2 != null) {
            stickerList2.setAdapter(this.f5784m);
        }
        TextView emptyTextView = getEmptyTextView();
        if (emptyTextView != null) {
            emptyTextView.setVisibility(4);
        }
        P1();
    }

    @Override // X.AbstractC1432490nGu
    public final void I1() {
        MutableLiveData<List<Sticker>> mutableLiveData;
        MutableLiveData<List<Sticker>> mutableLiveData2;
        C1432560nH1<String, List<Sticker>> c1432560nH1;
        C1432560nH1<String, StickerLoadingStatus> c1432560nH12;
        MutableLiveData<Sticker> mutableLiveData3;
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ADl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        super.I1();
        StickerDialogUIViewModel uiViewModel = getUiViewModel();
        if (uiViewModel != null && (interfaceC1616790s4ACl1 = uiViewModel.cl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 826), 365))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, getCompositeDisposable());
        }
        StickerDialogUIViewModel uiViewModel2 = getUiViewModel();
        if (uiViewModel2 != null && (interfaceC1616790s4ADl1 = uiViewModel2.dl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ADl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 827), 365))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        LifecycleOwner lifecycleOwner = this.d.get();
        if (lifecycleOwner != null) {
            StickerDialogUIViewModel uiViewModel3 = getUiViewModel();
            if (uiViewModel3 != null && (mutableLiveData3 = uiViewModel3.n) != null) {
                mutableLiveData3.observe(lifecycleOwner, new C1303904wk(new ALambdaS914S0100000_30(this, 828)));
            }
            StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
            if (stickerDataViewModel != null && (c1432560nH12 = stickerDataViewModel.r) != null) {
                c1432560nH12.LIZIZ(this.e, lifecycleOwner, new AObserverS260S0100000_30(this, 6));
            }
            int i = C1432390nGk.LIZ[this.f.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    StickerDataViewModel stickerDataViewModel2 = getStickerDataViewModel();
                    if (stickerDataViewModel2 != null && (c1432560nH1 = stickerDataViewModel2.q) != null) {
                        c1432560nH1.LIZIZ(this.e, lifecycleOwner, new AObserverS260S0100000_30(this, 7));
                        return;
                    }
                    return;
                }
                StickerDataViewModel stickerDataViewModel3 = getStickerDataViewModel();
                if (stickerDataViewModel3 == null || (mutableLiveData2 = stickerDataViewModel3.o) == null) {
                    return;
                }
                mutableLiveData2.observe(lifecycleOwner, new C1303904wk(new ALambdaS914S0100000_30(this, 830)));
                return;
            }
            StickerDataViewModel stickerDataViewModel4 = getStickerDataViewModel();
            if (stickerDataViewModel4 == null || (mutableLiveData = stickerDataViewModel4.n) == null) {
                return;
            }
            mutableLiveData.observe(lifecycleOwner, new C1303904wk(new ALambdaS914S0100000_30(this, 829)));
        }
    }

    public final void P1() {
        C1432400nGl c1432400nGl;
        StickerDialogUIViewModel uiViewModel = getUiViewModel();
        if (uiViewModel != null && (c1432400nGl = uiViewModel.h) != null && Intrinsics.areEqual(c1432400nGl.LIZJ, this.e)) {
            c1432400nGl.LJIIJ = System.currentTimeMillis();
        }
        int i = C1432390nGk.LIZ[this.f.ordinal()];
        if (i != 1) {
            if (i != 2) {
                final StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
                if (stickerDataViewModel != null) {
                    final String tabKey = this.e;
                    Intrinsics.checkNotNullParameter(tabKey, "tabKey");
                    stickerDataViewModel.r.LIZJ(tabKey, StickerLoadingStatus.Loading);
                    stickerDataViewModel.fl1().LJIJI(stickerDataViewModel.e, tabKey, stickerDataViewModel.f.LIZ(), new InterfaceC1423760n2p() { // from class: com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchCategoryStickerList$1
                        @Override // X.InterfaceC1423760n2p
                        public final void LIZ() {
                            stickerDataViewModel.r.LIZJ(tabKey, StickerLoadingStatus.Error);
                        }

                        @Override // X.InterfaceC1423760n2p
                        public final void LIZIZ(List<Effect> effectList, EffectDataFetchCacheType cacheType) {
                            Intrinsics.checkNotNullParameter(effectList, "effectList");
                            Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(stickerDataViewModel), null, null, new StickerDataViewModel$fetchCategoryStickerList$1$onFetchSuccess$1(stickerDataViewModel, tabKey, effectList, null), 3, null);
                        }
                    });
                    return;
                }
                return;
            }
            StickerDataViewModel stickerDataViewModel2 = getStickerDataViewModel();
            if (stickerDataViewModel2 == null) {
                return;
            }
            stickerDataViewModel2.bl1();
            return;
        }
        final StickerDataViewModel stickerDataViewModel3 = getStickerDataViewModel();
        if (stickerDataViewModel3 == null) {
            return;
        }
        stickerDataViewModel3.r.LIZJ(LiveStickerDialog.Companion.SpecialTabType.FAVORITE.getTabKey(), StickerLoadingStatus.Loading);
        stickerDataViewModel3.gl1().A4(stickerDataViewModel3.e, new InterfaceC415360GAh() { // from class: com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel$fetchFavoriteStickerList$1
            @Override // X.InterfaceC415360GAh
            public final void LIZ(EffectCategoryResponse effectCategoryResponse) {
                stickerDataViewModel3.gl1().C4(stickerDataViewModel3.e);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(stickerDataViewModel3), null, null, new StickerDataViewModel$fetchFavoriteStickerList$1$onSyncSuccess$1(stickerDataViewModel3, effectCategoryResponse, null), 3, null);
            }
        });
        stickerDataViewModel3.gl1().L4(stickerDataViewModel3.e);
    }

    @Override // X.AbstractC1432490nGu, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerNormalTabView", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_StickerNormalTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0180 A[EDGE_INSN: B:158:0x0180->B:115:0x0180 BREAK  A[LOOP:1: B:108:0x0161->B:128:0x01b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L1(java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r14) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerNormalTabView.L1(java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerNormalTabView(Context mContext, LiveEffectContextFactoryDelegate$Type mType, LiveEffectScene mScene, WeakReference<LifecycleOwner> lifecycleOwner, String tabKey, StickerNormalTabDataSourceType dataSourceType, String emptyText, boolean z, String parentTabKey) {
        super(mContext, R.layout.__res_0x7f0d3b33, mType, mScene);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mType, "mType");
        Intrinsics.checkNotNullParameter(mScene, "mScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(dataSourceType, "dataSourceType");
        Intrinsics.checkNotNullParameter(emptyText, "emptyText");
        Intrinsics.checkNotNullParameter(parentTabKey, "parentTabKey");
        this.d = lifecycleOwner;
        this.e = tabKey;
        this.f = dataSourceType;
        this.g = emptyText;
        this.h = z;
        this.i = parentTabKey;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 539));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 540));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 538));
    }
}
