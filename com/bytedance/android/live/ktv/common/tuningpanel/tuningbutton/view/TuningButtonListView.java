package com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view;

import X.C0B90;
import X.C0PH8;
import X.C0XNL;
import X.C1621630sBy;
import X.C291390BNm;
import X.C291400BNn;
import X.C652020Pb3;
import X.InterfaceC1429805bx;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import X.InterfaceC652040Pb5;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.media.AudioManager;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TuningButtonListView extends RecyclerView implements InterfaceC1429805bx {
    public final C652020Pb3 a;
    public final Lazy b;
    public final InterfaceC650530PWu c;
    public final InterfaceC651310PZu d;
    public final CompositeDisposable e;
    public final Lazy f;
    public final Lazy g;

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return getLifecycleRegistry();
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.b.getValue();
    }

    public final C0B90 getTuningButtonInnerCallback() {
        return (C0B90) this.f.getValue();
    }

    public final C291390BNm getTuningButtonListAdapter() {
        return (C291390BNm) this.g.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getLifecycleRegistry().setCurrentState(Lifecycle.State.DESTROYED);
        InterfaceC652040Pb5 interfaceC652040Pb5 = this.a.LJFF;
        if (interfaceC652040Pb5 != null) {
            interfaceC652040Pb5.clearData();
        }
        this.e.clear();
    }

    public final void LJJ() {
        Boolean boolValueOf;
        InterfaceC651310PZu interfaceC651310PZu = this.d;
        Boolean boolValueOf2 = null;
        if (interfaceC651310PZu != null) {
            boolValueOf = Boolean.valueOf(interfaceC651310PZu.LIZ());
        } else {
            boolValueOf = null;
        }
        InterfaceC651310PZu interfaceC651310PZu2 = this.d;
        if (interfaceC651310PZu2 != null) {
            boolValueOf2 = Boolean.valueOf(interfaceC651310PZu2.LJIIL());
        }
        getTuningButtonListAdapter().LLIIJLIL(new ALambdaS479S0200000_6(boolValueOf, boolValueOf2, 14), TuningButtonType.SCORE_ITEM, false);
    }

    public final void LJJI() {
        boolean z;
        float f;
        Boolean value;
        InterfaceC650530PWu interfaceC650530PWu = this.c;
        if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ() && !this.c.LJJIII()) {
            C291390BNm tuningButtonListAdapter = getTuningButtonListAdapter();
            TuningButtonType tuningButtonType = TuningButtonType.ECHO_ITEM;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e31);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            MutableLiveData<Boolean> mutableLiveDataLJIILLIIL = this.c.LJIILLIIL();
            if (mutableLiveDataLJIILLIIL != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue() && Intrinsics.areEqual(this.c.LJIIZILJ(), Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            if (Intrinsics.areEqual(this.c.LJIIZILJ(), Boolean.TRUE)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            tuningButtonListAdapter.LJJLIIJ(new C291400BNn(tuningButtonType, strLJJIII, z, false, f, 40));
        }
    }

    public final void LJIJJLI(Boolean bool) {
        InterfaceC650530PWu interfaceC650530PWu = this.c;
        if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ()) {
            getTuningButtonListAdapter().LLIIJLIL(new ALambdaS488S0200000_15(bool, this, 22), TuningButtonType.ECHO_ITEM, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningbutton.v.TuningButtonListView", "com_bytedance_android_live_ktv_common_tuningpanel_tuningbutton_view_TuningButtonListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TuningButtonListView(C652020Pb3 config, Context context) {
        int iLIZIZ;
        Object systemService;
        boolean z;
        super(context);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 112));
        InterfaceC650530PWu interfaceC650530PWu = config.LJIIJ;
        this.c = interfaceC650530PWu;
        InterfaceC651310PZu interfaceC651310PZu = config.LJIIJJI;
        this.d = interfaceC651310PZu;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 113));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 114));
        getLifecycleRegistry().setCurrentState(Lifecycle.State.CREATED);
        InterfaceC652040Pb5 interfaceC652040Pb5 = config.LJFF;
        if (interfaceC652040Pb5 != null) {
            interfaceC652040Pb5.setLifecycleOwner(this);
        }
        setAdapter(getTuningButtonListAdapter());
        InterfaceC652040Pb5 interfaceC652040Pb52 = config.LJFF;
        if (interfaceC652040Pb52 != null) {
            iLIZIZ = interfaceC652040Pb52.LIZIZ();
        } else {
            iLIZIZ = 2;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, iLIZIZ, 1, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0Pb4
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                C291400BNn c291400BNn = (C291400BNn) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.getTuningButtonListAdapter().c, i);
                if (c291400BNn == null || c291400BNn.LJFF != 2) {
                    return 1;
                }
                InterfaceC652040Pb5 interfaceC652040Pb53 = this.LIZ.a.LJFF;
                if (interfaceC652040Pb53 != null) {
                    return interfaceC652040Pb53.LIZIZ();
                }
                return 2;
            }
        });
        setLayoutManager(gridLayoutManager);
        InterfaceC652040Pb5 interfaceC652040Pb53 = config.LJFF;
        if (interfaceC652040Pb53 != null) {
            interfaceC652040Pb53.LIZLLL(getTuningButtonListAdapter());
        } else {
            C291390BNm tuningButtonListAdapter = getTuningButtonListAdapter();
            ArrayList arrayList = new ArrayList();
            TuningButtonType tuningButtonType = TuningButtonType.ORIGIN_ITEM;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f11);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            arrayList.add(new C291400BNn(tuningButtonType, strLJJIII, false, false, 0.0f, 60));
            TuningButtonType tuningButtonType2 = TuningButtonType.SCORE_ITEM;
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119e04);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            arrayList.add(new C291400BNn(tuningButtonType2, strLJJIII2, false, false, 0.0f, 60));
            if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ()) {
                TuningButtonType tuningButtonType3 = TuningButtonType.ECHO_ITEM;
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119e31);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                arrayList.add(new C291400BNn(tuningButtonType3, strLJJIII3, false, false, 0.0f, 60));
            }
            tuningButtonListAdapter.LLLLIL(arrayList);
        }
        InterfaceC652040Pb5 interfaceC652040Pb54 = config.LJFF;
        if (interfaceC652040Pb54 != null) {
            interfaceC652040Pb54.LIZJ(getTuningButtonListAdapter(), new WeakReference(context), this);
            return;
        }
        if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ()) {
            Context context2 = getContext();
            if (context2 != null) {
                systemService = context2.getSystemService("audio");
            } else {
                systemService = null;
            }
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (interfaceC650530PWu != null) {
                if (audioManager != null && audioManager.isWiredHeadsetOn()) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC650530PWu.LJJJJLL(z);
                interfaceC650530PWu.LJJIZ(this, new AObjectS153S0100000_15(this, 24));
                interfaceC650530PWu.LJJII(this, new AObjectS153S0100000_15(this, 25));
                MutableLiveData<Boolean> mutableLiveDataLJIILLIIL = interfaceC650530PWu.LJIILLIIL();
                if (mutableLiveDataLJIILLIIL != null) {
                    mutableLiveDataLJIILLIIL.observe(this, new AObjectS153S0100000_15(this, 26));
                }
            }
            LJJI();
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C0PH8.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 100), 60));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            }
        }
        getTuningButtonListAdapter().LLIIJLIL(new ALambdaS899S0100000_15(this, 99), TuningButtonType.ORIGIN_ITEM, false);
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.LIZLLL(this, new AObjectS153S0100000_15(this, 27));
        }
        LJJ();
        if (interfaceC651310PZu == null) {
            return;
        }
        interfaceC651310PZu.LJIIZILJ(this, new AObjectS153S0100000_15(this, 28));
    }
}
