package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback;

import X.C1621630sBy;
import X.C291390BNm;
import X.C291400BNn;
import X.InterfaceC291430BNq;
import X.InterfaceC650530PWu;
import X.InterfaceC652040Pb5;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS85S0110000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class KSongViceSingerTuningButtonOuterCallback implements InterfaceC652040Pb5 {
    public InterfaceC291430BNq LIZIZ;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(170));

    @Override // X.InterfaceC652040Pb5
    public final int LIZIZ() {
        return 1;
    }

    public InterfaceC650530PWu LJ() {
        return (InterfaceC650530PWu) this.LIZJ.getValue();
    }

    public boolean LJFF() {
        InterfaceC650530PWu interfaceC650530PWuLJ = LJ();
        if (interfaceC650530PWuLJ == null || !interfaceC650530PWuLJ.LJIIJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC652040Pb5
    public final void clearData() {
        this.LIZ.clear();
        this.LIZIZ = null;
    }

    public final void LJI() {
        InterfaceC650530PWu interfaceC650530PWuLJ;
        InterfaceC291430BNq interfaceC291430BNq;
        boolean z;
        float f;
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Boolean value;
        InterfaceC650530PWu interfaceC650530PWuLJ2;
        if (LJFF() && (interfaceC650530PWuLJ = LJ()) != null && !interfaceC650530PWuLJ.LJJIII() && (interfaceC291430BNq = this.LIZIZ) != null) {
            TuningButtonType tuningButtonType = TuningButtonType.ECHO_ITEM;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e31);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            InterfaceC650530PWu interfaceC650530PWuLJ3 = LJ();
            if (interfaceC650530PWuLJ3 != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWuLJ3.LJIILLIIL()) != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue() && (interfaceC650530PWuLJ2 = LJ()) != null && Intrinsics.areEqual(interfaceC650530PWuLJ2.LJIIZILJ(), Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC650530PWu interfaceC650530PWuLJ4 = LJ();
            if (interfaceC650530PWuLJ4 != null && Intrinsics.areEqual(interfaceC650530PWuLJ4.LJIIZILJ(), Boolean.TRUE)) {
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

    @Override // X.InterfaceC652040Pb5
    public final void LIZLLL(C291390BNm tuningButtonUIAbility) {
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        if (!LJFF()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TuningButtonType tuningButtonType = TuningButtonType.ECHO_ITEM;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e31);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        arrayList.add(new C291400BNn(tuningButtonType, strLJJIII, false, false, 0.0f, 60));
        tuningButtonUIAbility.LLLLIL(arrayList);
    }

    @Override // X.InterfaceC652040Pb5
    public final void LIZ(C291390BNm tuningButtonUIAbility, C291400BNn tuningButtonData, boolean z) {
        Intrinsics.checkNotNullParameter(tuningButtonUIAbility, "tuningButtonUIAbility");
        Intrinsics.checkNotNullParameter(tuningButtonData, "tuningButtonData");
        tuningButtonUIAbility.LLIIJLIL(new ALambdaS85S0110000_15(this, z, 6), tuningButtonData.LIZ, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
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
            boolean r0 = r4.LJFF()
            if (r0 != 0) goto L18
            return
        L18:
            java.lang.Object r1 = r6.get()
            android.content.Context r1 = (android.content.Context) r1
            r3 = 0
            if (r1 == 0) goto L9e
            java.lang.String r0 = "audio"
            java.lang.Object r1 = r1.getSystemService(r0)
        L27:
            boolean r0 = r1 instanceof android.media.AudioManager
            if (r0 == 0) goto L2e
            r3 = r1
            android.media.AudioManager r3 = (android.media.AudioManager) r3
        L2e:
            X.0PWu r2 = r4.LJ()
            if (r2 == 0) goto L40
            if (r3 == 0) goto L9c
            boolean r1 = r3.isWiredHeadsetOn()
            r0 = 1
            if (r1 != r0) goto L9c
        L3d:
            r2.LJJJJLL(r0)
        L40:
            X.0PWu r2 = r4.LJ()
            if (r2 == 0) goto L50
            Y.AObjectS153S0100000_15 r1 = new Y.AObjectS153S0100000_15
            r0 = 132(0x84, float:1.85E-43)
            r1.<init>(r4, r0)
            r2.LJJIZ(r7, r1)
        L50:
            X.0PWu r2 = r4.LJ()
            if (r2 == 0) goto L60
            Y.AObjectS153S0100000_15 r1 = new Y.AObjectS153S0100000_15
            r0 = 133(0x85, float:1.86E-43)
            r1.<init>(r4, r0)
            r2.LJJII(r7, r1)
        L60:
            X.0PWu r0 = r4.LJ()
            if (r0 == 0) goto L75
            androidx.lifecycle.MutableLiveData r2 = r0.LJIILLIIL()
            if (r2 == 0) goto L75
            Y.AObjectS72S0200000_15 r1 = new Y.AObjectS72S0200000_15
            r0 = 7
            r1.<init>(r5, r4, r0)
            r2.observe(r7, r1)
        L75:
            r4.LJI()
            com.bytedance.android.livesdk.rxbus.RxBus r1 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            java.lang.Class<X.0PH8> r0 = X.C0PH8.class
            io.reactivex.Observable r3 = r1.LIZIZ(r0)
            kotlin.jvm.internal.ALambdaS899S0100000_15 r2 = new kotlin.jvm.internal.ALambdaS899S0100000_15
            r0 = 494(0x1ee, float:6.92E-43)
            r2.<init>(r4, r0)
            Y.AConsumerS102S0100000_15 r1 = new Y.AConsumerS102S0100000_15
            r0 = 208(0xd0, float:2.91E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            if (r1 == 0) goto L9b
            io.reactivex.disposables.CompositeDisposable r0 = r4.LIZ
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L9b:
            return
        L9c:
            r0 = 0
            goto L3d
        L9e:
            r1 = r3
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback.LIZJ(X.0BNm, java.lang.ref.WeakReference, androidx.lifecycle.LifecycleOwner):void");
    }
}
