package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback;

import X.C0PH8;
import X.C1621630sBy;
import X.C291390BNm;
import X.C291400BNn;
import X.InterfaceC291430BNq;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import X.InterfaceC652040Pb5;
import X.InterfaceC652080Pb9;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.media.AudioManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS85S0110000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KSongTuningButtonOuterCallback implements InterfaceC652040Pb5 {
    public final InterfaceC650530PWu LIZ;
    public final InterfaceC652080Pb9 LIZIZ;
    public InterfaceC291430BNq LIZLLL;
    public LifecycleOwner LJFF;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(168));
    public final CompositeDisposable LJ = new CompositeDisposable();

    @Override // X.InterfaceC652040Pb5
    public final int LIZIZ() {
        return 2;
    }

    public final InterfaceC651310PZu LJFF() {
        return (InterfaceC651310PZu) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC652040Pb5
    public final void clearData() {
        this.LJ.clear();
        this.LIZLLL = null;
    }

    public final void LJI() {
        Boolean boolValueOf;
        InterfaceC651310PZu interfaceC651310PZuLJFF = LJFF();
        Boolean boolValueOf2 = null;
        if (interfaceC651310PZuLJFF != null) {
            boolValueOf = Boolean.valueOf(interfaceC651310PZuLJFF.LIZ());
        } else {
            boolValueOf = null;
        }
        InterfaceC651310PZu interfaceC651310PZuLJFF2 = LJFF();
        if (interfaceC651310PZuLJFF2 != null) {
            boolValueOf2 = Boolean.valueOf(interfaceC651310PZuLJFF2.LJIIL());
        }
        InterfaceC291430BNq interfaceC291430BNq = this.LIZLLL;
        if (interfaceC291430BNq != null) {
            interfaceC291430BNq.LLIIJLIL(new ALambdaS479S0200000_6(boolValueOf, boolValueOf2, 63), TuningButtonType.SCORE_ITEM, false);
        }
    }

    public final void LJII() {
        InterfaceC291430BNq interfaceC291430BNq;
        boolean z;
        float f;
        Boolean value;
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
        if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ() && !this.LIZ.LJJIII() && (interfaceC291430BNq = this.LIZLLL) != null) {
            TuningButtonType tuningButtonType = TuningButtonType.ECHO_ITEM;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e31);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            MutableLiveData<Boolean> mutableLiveDataLJIILLIIL = this.LIZ.LJIILLIIL();
            if (mutableLiveDataLJIILLIIL != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue() && Intrinsics.areEqual(this.LIZ.LJIIZILJ(), Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            if (Intrinsics.areEqual(this.LIZ.LJIIZILJ(), Boolean.TRUE)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            interfaceC291430BNq.LJJLIIJ(new C291400BNn(tuningButtonType, strLJJIII, z, false, f, 40));
        }
    }

    @Override // X.InterfaceC652040Pb5
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LJFF = lifecycleOwner;
    }

    public final void LJ(Boolean bool) {
        InterfaceC291430BNq interfaceC291430BNq;
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
        if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ() && (interfaceC291430BNq = this.LIZLLL) != null) {
            interfaceC291430BNq.LLIIJLIL(new ALambdaS488S0200000_15(bool, this, 91), TuningButtonType.ECHO_ITEM, false);
        }
    }

    @Override // X.InterfaceC652040Pb5
    public final void LIZLLL(C291390BNm tuningButtonUIAbility) {
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        this.LIZLLL = tuningButtonUIAbility;
        ArrayList arrayList = new ArrayList();
        TuningButtonType tuningButtonType = TuningButtonType.ORIGIN_ITEM;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f11);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        arrayList.add(new C291400BNn(tuningButtonType, strLJJIII, false, false, 0.0f, 60));
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
        if (interfaceC650530PWu != null && !interfaceC650530PWu.isInRealTimeChorus()) {
            TuningButtonType tuningButtonType2 = TuningButtonType.SCORE_ITEM;
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119e04);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            arrayList.add(new C291400BNn(tuningButtonType2, strLJJIII2, false, false, 0.0f, 60));
        }
        tuningButtonUIAbility.LLLLIL(arrayList);
    }

    public KSongTuningButtonOuterCallback(InterfaceC650530PWu interfaceC650530PWu, KSongTuningPanelOuterCallback kSongTuningPanelOuterCallback) {
        this.LIZ = interfaceC650530PWu;
        this.LIZIZ = kSongTuningPanelOuterCallback;
    }

    @Override // X.InterfaceC652040Pb5
    public final void LIZ(C291390BNm tuningButtonUIAbility, C291400BNn tuningButtonData, boolean z) {
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        Intrinsics.checkNotNullParameter(tuningButtonData, "tuningButtonData");
        InterfaceC291430BNq interfaceC291430BNq = this.LIZLLL;
        if (interfaceC291430BNq != null) {
            interfaceC291430BNq.LLIIJLIL(new ALambdaS85S0110000_15(this, z, 5), tuningButtonData.LIZ, false);
        }
        InterfaceC652080Pb9 interfaceC652080Pb9 = this.LIZIZ;
        if (interfaceC652080Pb9 != null) {
            interfaceC652080Pb9.LIZLLL(tuningButtonData, z);
        }
    }

    @Override // X.InterfaceC652040Pb5
    public final void LIZJ(C291390BNm tuningButtonUIAbility, WeakReference context, LifecycleOwner owner) {
        boolean z;
        AudioManager audioManager;
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Context context2 = (Context) context.get();
        if (context2 != null) {
            InterfaceC650530PWu interfaceC650530PWu = this.LIZ;
            boolean z2 = true;
            if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJ()) {
                z = true;
            } else {
                z = false;
            }
            LifecycleOwner lifecycleOwner = null;
            if (z) {
                Object systemService = context2.getSystemService("audio");
                if (systemService instanceof AudioManager) {
                    audioManager = (AudioManager) systemService;
                } else {
                    audioManager = null;
                }
                InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ;
                if (audioManager == null || !audioManager.isWiredHeadsetOn()) {
                    z2 = false;
                }
                interfaceC650530PWu2.LJJJJLL(z2);
                InterfaceC650530PWu interfaceC650530PWu3 = this.LIZ;
                LifecycleOwner lifecycleOwner2 = this.LJFF;
                if (lifecycleOwner2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
                    lifecycleOwner2 = null;
                }
                interfaceC650530PWu3.LJJIZ(lifecycleOwner2, new AObjectS153S0100000_15(this, 126));
                InterfaceC650530PWu interfaceC650530PWu4 = this.LIZ;
                LifecycleOwner lifecycleOwner3 = this.LJFF;
                if (lifecycleOwner3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
                    lifecycleOwner3 = null;
                }
                interfaceC650530PWu4.LJJII(lifecycleOwner3, new AObjectS153S0100000_15(this, NitaOptAB.OPEN_ALL));
                MutableLiveData<Boolean> mutableLiveDataLJIILLIIL = this.LIZ.LJIILLIIL();
                if (mutableLiveDataLJIILLIIL != null) {
                    LifecycleOwner lifecycleOwner4 = this.LJFF;
                    if (lifecycleOwner4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
                        lifecycleOwner4 = null;
                    }
                    mutableLiveDataLJIILLIIL.observe(lifecycleOwner4, new AObjectS153S0100000_15(this, 128));
                }
                LJII();
                Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C0PH8.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 491), 206));
                if (disposableSubscribe != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
                }
            }
            InterfaceC291430BNq interfaceC291430BNq = this.LIZLLL;
            if (interfaceC291430BNq != null) {
                interfaceC291430BNq.LLIIJLIL(new ALambdaS899S0100000_15(this, 490), TuningButtonType.ORIGIN_ITEM, false);
            }
            InterfaceC651310PZu interfaceC651310PZuLJFF = LJFF();
            if (interfaceC651310PZuLJFF != null) {
                LifecycleOwner lifecycleOwner5 = this.LJFF;
                if (lifecycleOwner5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
                    lifecycleOwner5 = null;
                }
                interfaceC651310PZuLJFF.LIZLLL(lifecycleOwner5, new AObjectS153S0100000_15(this, 129));
            }
            LJI();
            InterfaceC651310PZu interfaceC651310PZuLJFF2 = LJFF();
            if (interfaceC651310PZuLJFF2 != null) {
                LifecycleOwner lifecycleOwner6 = this.LJFF;
                if (lifecycleOwner6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
                } else {
                    lifecycleOwner = lifecycleOwner6;
                }
                interfaceC651310PZuLJFF2.LJIIZILJ(lifecycleOwner, new AObjectS153S0100000_15(this, 130));
            }
        }
    }
}
