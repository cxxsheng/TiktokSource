package com.bytedance.android.live.soloktv.tuningpanel.callback;

import X.C0C07;
import X.C1621630sBy;
import X.C291390BNm;
import X.C291400BNn;
import X.C652510Pbq;
import X.C653560PdX;
import X.C653580PdZ;
import X.InterfaceC1162704Zy;
import X.InterfaceC291430BNq;
import X.InterfaceC650530PWu;
import X.InterfaceC652040Pb5;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS85S0110000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvTuningButtonOuterCallback implements InterfaceC652040Pb5 {
    public InterfaceC291430BNq LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(118));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(119));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(120));

    @Override // X.InterfaceC652040Pb5
    public final int LIZIZ() {
        return 2;
    }

    public final InterfaceC650530PWu LJFF() {
        return (InterfaceC650530PWu) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC652040Pb5
    public final void clearData() {
        ((CompositeDisposable) this.LIZ.getValue()).clear();
    }

    public final void LJI() {
        InterfaceC650530PWu interfaceC650530PWuLJFF;
        InterfaceC291430BNq interfaceC291430BNq;
        boolean z;
        float f;
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Boolean value;
        InterfaceC650530PWu interfaceC650530PWuLJFF2;
        InterfaceC650530PWu interfaceC650530PWuLJFF3 = LJFF();
        if (interfaceC650530PWuLJFF3 != null && interfaceC650530PWuLJFF3.LJIIJ() && (interfaceC650530PWuLJFF = LJFF()) != null && !interfaceC650530PWuLJFF.LJJIII() && (interfaceC291430BNq = this.LIZIZ) != null) {
            TuningButtonType tuningButtonType = TuningButtonType.ECHO_ITEM;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e31);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            InterfaceC650530PWu interfaceC650530PWuLJFF4 = LJFF();
            if (interfaceC650530PWuLJFF4 != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWuLJFF4.LJIILLIIL()) != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue() && (interfaceC650530PWuLJFF2 = LJFF()) != null && Intrinsics.areEqual(interfaceC650530PWuLJFF2.LJIIZILJ(), Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC650530PWu interfaceC650530PWuLJFF5 = LJFF();
            if (interfaceC650530PWuLJFF5 != null && Intrinsics.areEqual(interfaceC650530PWuLJFF5.LJIIZILJ(), Boolean.TRUE)) {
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
    }

    public final void LJ(Boolean bool) {
        InterfaceC291430BNq interfaceC291430BNq;
        InterfaceC650530PWu interfaceC650530PWuLJFF = LJFF();
        if (interfaceC650530PWuLJFF != null && interfaceC650530PWuLJFF.LJIIJ() && (interfaceC291430BNq = this.LIZIZ) != null) {
            interfaceC291430BNq.LLIIJLIL(new ALambdaS488S0200000_15(bool, this, 56), TuningButtonType.ECHO_ITEM, false);
        }
    }

    @Override // X.InterfaceC652040Pb5
    public final void LIZLLL(C291390BNm tuningButtonUIAbility) {
        float f;
        float f2;
        MusicPanel value;
        String midiLocalPath;
        MusicPanel value2;
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        ArrayList arrayList = new ArrayList();
        TuningButtonType tuningButtonType = TuningButtonType.ORIGIN_ITEM;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f11);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        C653560PdX c653560PdX = C653560PdX.LIZ;
        MusicPanel musicPanel = (MusicPanel) this.LIZJ.getValue();
        c653560PdX.getClass();
        boolean zLIZ = C653560PdX.LIZ(musicPanel);
        boolean z = false;
        MusicPanel musicPanel2 = (MusicPanel) this.LIZJ.getValue();
        if (musicPanel2 != null && KtvUtilsKt.LJJIIZI(musicPanel2)) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        arrayList.add(new C291400BNn(tuningButtonType, strLJJIII, zLIZ, false, f, 40));
        if (!C653560PdX.LJIIIZ()) {
            TuningButtonType tuningButtonType2 = TuningButtonType.SCORE_ITEM;
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119eec);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            if (C0C07.LJJJLL.LIZ().booleanValue()) {
                C653580PdZ.G.getClass();
                InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                if (interfaceC1162704ZyAl1 != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
                    midiLocalPath = value2.getMidiLocalPath();
                } else {
                    midiLocalPath = null;
                }
                if (!TextUtils.isEmpty(midiLocalPath)) {
                    z = true;
                }
            }
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl12 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl12 != null && (value = interfaceC1162704ZyAl12.getValue()) != null && KtvUtilsKt.LJJIIJZLJL(value)) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            arrayList.add(new C291400BNn(tuningButtonType2, strLJJIII2, z, false, f2, 40));
        }
        tuningButtonUIAbility.LLLLIL(arrayList);
    }

    @Override // X.InterfaceC652040Pb5
    public final void LIZ(C291390BNm tuningButtonUIAbility, C291400BNn tuningButtonData, boolean z) {
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        Intrinsics.checkNotNullParameter(tuningButtonData, "tuningButtonData");
        tuningButtonUIAbility.LLIIJLIL(new ALambdaS85S0110000_15(this, z, 3), tuningButtonData.LIZ, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    @Override // X.InterfaceC652040Pb5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C291390BNm r5, java.lang.ref.WeakReference r6, androidx.lifecycle.LifecycleOwner r7) {
        /*
            r4 = this;
            java.lang.String r0 = "tuningButtonUIAbility"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4.LIZIZ = r5
            java.lang.Object r1 = r6.get()
            android.content.Context r1 = (android.content.Context) r1
            r3 = 0
            if (r1 == 0) goto L9d
            java.lang.String r0 = "audio"
            java.lang.Object r1 = r1.getSystemService(r0)
        L20:
            boolean r0 = r1 instanceof android.media.AudioManager
            if (r0 == 0) goto L27
            r3 = r1
            android.media.AudioManager r3 = (android.media.AudioManager) r3
        L27:
            X.0PWu r2 = r4.LJFF()
            if (r2 == 0) goto L39
            if (r3 == 0) goto L9b
            boolean r1 = r3.isWiredHeadsetOn()
            r0 = 1
            if (r1 != r0) goto L9b
        L36:
            r2.LJJJJLL(r0)
        L39:
            X.0PWu r2 = r4.LJFF()
            if (r2 == 0) goto L49
            Y.AObjectS153S0100000_15 r1 = new Y.AObjectS153S0100000_15
            r0 = 82
            r1.<init>(r4, r0)
            r2.LJJIZ(r7, r1)
        L49:
            X.0PWu r2 = r4.LJFF()
            if (r2 == 0) goto L59
            Y.AObjectS153S0100000_15 r1 = new Y.AObjectS153S0100000_15
            r0 = 83
            r1.<init>(r4, r0)
            r2.LJJII(r7, r1)
        L59:
            X.0PWu r0 = r4.LJFF()
            if (r0 == 0) goto L6e
            androidx.lifecycle.MutableLiveData r2 = r0.LJIILLIIL()
            if (r2 == 0) goto L6e
            Y.AObjectS72S0200000_15 r1 = new Y.AObjectS72S0200000_15
            r0 = 4
            r1.<init>(r5, r4, r0)
            r2.observe(r7, r1)
        L6e:
            r4.LJI()
            com.bytedance.android.livesdk.rxbus.RxBus r1 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            java.lang.Class<X.0PH8> r0 = X.C0PH8.class
            io.reactivex.Observable r3 = r1.LIZIZ(r0)
            kotlin.jvm.internal.ALambdaS899S0100000_15 r2 = new kotlin.jvm.internal.ALambdaS899S0100000_15
            r0 = 362(0x16a, float:5.07E-43)
            r2.<init>(r4, r0)
            Y.AConsumerS102S0100000_15 r1 = new Y.AConsumerS102S0100000_15
            r0 = 161(0xa1, float:2.26E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            if (r1 == 0) goto L9a
            kotlin.Lazy r0 = r4.LIZ
            java.lang.Object r0 = r0.getValue()
            io.reactivex.disposables.CompositeDisposable r0 = (io.reactivex.disposables.CompositeDisposable) r0
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L9a:
            return
        L9b:
            r0 = 0
            goto L36
        L9d:
            r1 = r3
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback.LIZJ(X.0BNm, java.lang.ref.WeakReference, androidx.lifecycle.LifecycleOwner):void");
    }
}
