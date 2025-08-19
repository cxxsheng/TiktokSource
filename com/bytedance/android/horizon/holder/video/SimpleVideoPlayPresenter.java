package com.bytedance.android.horizon.holder.video;

import X.C1662670tGA;
import X.C1662890tGW;
import X.InterfaceC20091213cZ;
import android.view.Surface;
import android.widget.FrameLayout;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.HorizonVHPresenter;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class SimpleVideoPlayPresenter extends HorizonVHPresenter implements InterfaceC20091213cZ {
    public final FrameLayout k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5538m;
    public final C1662670tGA n;
    public final C1662890tGW o;

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return this.k;
    }

    @Override // X.InterfaceC20091213cZ
    public final boolean isUseTextureViewDirectly() {
        return !this.l;
    }

    @Override // X.InterfaceC1663700tHp
    public /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LJ(i, (HorizonStruct) obj);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter
    public void LJ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(i, data);
        this.n.n = new ALambdaS864S0100000_33(this, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SimpleVideoPlayPresenter(X.C1662890tGW r5, com.bytedance.android.horizon.holder.video.VideoHolderAbility r6) {
        /*
            r4 = this;
            java.lang.String r0 = "vhContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.<init>(r5)
            r4.o = r5
            if (r6 == 0) goto L5d
            int r1 = r6.LJIIJJI()
            r0 = -1
            if (r1 == r0) goto L5d
            X.0dj1 r1 = r4.e
            int r0 = r6.LJIIJJI()
            android.view.View r0 = r1.LIZIZ(r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
        L1f:
            r4.k = r0
            if (r6 == 0) goto L5b
            boolean r2 = r6.LJIIL()
            r1 = 1
            if (r2 != r1) goto L5b
        L2a:
            r4.l = r1
            kotlin.LazyThreadSafetyMode r3 = kotlin.LazyThreadSafetyMode.NONE
            kotlin.jvm.internal.ALambdaS864S0100000_33 r2 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r1 = 12
            r2.<init>(r4, r1)
            kotlin.Lazy r1 = kotlin.LazyKt__LazyJVMKt.lazy(r3, r2)
            r4.f5538m = r1
            com.bytedance.android.horizon.vm.HorizonVHOwner r1 = r4.d
            androidx.lifecycle.ViewModelProvider r2 = new androidx.lifecycle.ViewModelProvider
            r2.<init>(r1)
            java.lang.Class<X.0tGA> r1 = X.C1662670tGA.class
            androidx.lifecycle.ViewModel r2 = r2.get(r1)
            java.lang.String r1 = "ViewModelProvider(this).get(VM::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            X.0tGA r2 = (X.C1662670tGA) r2
            r4.n = r2
            if (r0 == 0) goto L5a
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            r2.o = r0
        L5a:
            return
        L5b:
            r1 = 0
            goto L2a
        L5d:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.holder.video.SimpleVideoPlayPresenter.<init>(X.0tGW, com.bytedance.android.horizon.holder.video.VideoHolderAbility):void");
    }
}
