package com.bytedance.android.livesdk.dsl.recyclerview;

import X.AbstractC956220asj;
import X.C0PBC;
import X.C956040asR;
import X.C956180asf;
import X.C956230ask;
import X.C956310ass;
import X.InterfaceC2323641Fqh;
import X.InterfaceC956240asl;
import Y.AConsumerS109S0100000_22;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LIVE_DSL_NEW_LYNX_AIR_NO_JS;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.dsl.recyclerview.SingleDSLViewHolder;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS48S0210000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SingleDSLViewHolder extends AbstractC956220asj {
    public final C956040asR b;
    public final PropertyOwner<Integer> c;
    public final CompositeDisposable d;
    public final InterfaceC956240asl e;

    @Override // X.AbstractC956220asj
    public final void onRecycleViewHolder() {
        this.d.clear();
    }

    @Override // X.AbstractC956220asj
    public final void h2(C956180asf item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.c).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS48S0210000_22(item, z, this, 3), 73)), this.d);
    }

    public SingleDSLViewHolder(C956230ask templateData, C956040asR c956040asR) {
        FrameLayout frameLayout = new FrameLayout(c956040asR.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RecyclerView.LayoutParams(-1, -2));
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        super(frameLayout);
        this.b = c956040asR;
        this.c = new PropertyOwner<>(0);
        this.d = new CompositeDisposable();
        InterfaceC956240asl interfaceC956240aslLJ = c956040asR.LIZIZ.LJ(templateData, "", frameLayout, null, new InterfaceC2323641Fqh() { // from class: X.0ash
            @Override // X.InterfaceC2323641Fqh
            public final void LIZ() {
            }

            @Override // X.InterfaceC2323641Fqh
            public final void LIZJ(String str, String str2, Throwable th) {
                C1636806Mh.LIZ(str, str2);
            }

            @Override // X.InterfaceC2323641Fqh
            public final void LIZIZ(AbstractC2323761Fqt abstractC2323761Fqt, boolean z, String loadFrom) {
                Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
                this.LIZ.c.LIZJ(1);
                SingleDSLViewHolder singleDSLViewHolder = this.LIZ;
                Function1<? super Function0<Unit>, Unit> function1 = singleDSLViewHolder.b.LJFF;
                if (function1 != null) {
                    function1.invoke(new ALambdaS547S0200000_22(singleDSLViewHolder, abstractC2323761Fqt, 94));
                }
            }
        });
        this.e = interfaceC956240aslLJ;
        if (LIVE_DSL_NEW_LYNX_AIR_NO_JS.INSTANCE.getValue().booleanValue() && interfaceC956240aslLJ != null) {
            c956040asR.LJI.add(interfaceC956240aslLJ);
        }
        C956310ass c956310ass = templateData.LIZLLL;
        if (c956310ass != null) {
            int i = (int) c956310ass.LIZ;
            LayoutParamExtensionsKt.LJIIJ(frameLayout, i >= 0 ? UtilityKotlinExtentionsKt.LJIIJ(i) : i);
            int i2 = (int) c956310ass.LIZIZ;
            LayoutParamExtensionsKt.LJIILL(frameLayout, i2 >= 0 ? UtilityKotlinExtentionsKt.LJIIJ(i2) : i2);
        }
    }
}
