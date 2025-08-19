package com.bytedance.android.livesdk.ktvimpl.base.frame;

import X.AbstractC650910PYg;
import X.InterfaceC650650PXg;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RecycleWidgetHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Builder {
        public final LifecycleOwner LIZ;
        public final ViewGroup LIZIZ;
        public InterfaceC650650PXg LIZJ;
        public DataCenter LIZLLL;
        public String LJ;
        public Integer LJFF;
        public Function1<? super Boolean, Unit> LJI;
        public Function0<Unit> LJII;

        public Builder(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.LIZ = null;
            this.LIZIZ = container;
        }

        public final <T extends AbstractC650910PYg<?>> T LIZ(Function3<? super LifecycleOwner, ? super ViewGroup, ? super InterfaceC650650PXg, ? extends T> newInstanceFactory) {
            DataCenter dataCenter;
            T t2;
            Intrinsics.checkNotNullParameter(newInstanceFactory, "newInstanceFactory");
            String str = this.LJ;
            ALambdaS43S0100100_15 aLambdaS43S0100100_15 = new ALambdaS43S0100100_15(this, System.currentTimeMillis(), 15);
            if (str != null && str.length() > 0 && (dataCenter = this.LIZLLL) != null && (t2 = (T) dataCenter.get(str, (String) null)) != null && !t2.LJIIIZ()) {
                t2.LJIIJJI(this.LIZ, this.LIZIZ, this.LIZJ, new ALambdaS488S0200000_15(aLambdaS43S0100100_15, (Function1<? super int, Unit>) t2, 68));
                t2.g = this.LJFF;
                Function1<? super Boolean, Unit> function1 = this.LJI;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                return t2;
            }
            T tInvoke = newInstanceFactory.invoke(this.LIZ, this.LIZIZ, this.LIZJ);
            tInvoke.LJI(null);
            tInvoke.g = this.LJFF;
            Function1<? super Boolean, Unit> function12 = this.LJI;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
            return tInvoke;
        }
    }
}
