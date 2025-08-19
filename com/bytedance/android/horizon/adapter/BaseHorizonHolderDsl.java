package com.bytedance.android.horizon.adapter;

import X.AbstractC1663820tI1;
import X.C1662890tGW;
import X.InterfaceC1660870tDG;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter.Holder;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.AFLambdaS489S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseHorizonHolderDsl<VH extends HorizonPagerAdapter.Holder> {
    public Function2<? super HorizonStruct, ? super HorizonParams, ? extends AbstractC1663820tI1> LIZIZ;
    public Function1<? super C1662890tGW, ? extends InterfaceC1660870tDG> LIZJ;
    public Function1<? super HorizonPagerAdapter.Holder, String> LJIIJ;
    public Function3<? super HorizonStruct, ? super Integer, ? super HorizonParams, Boolean> LIZ = AFLambdaS489S0000000_33.get$arr$(0);
    public final Function3<? super VH, ? super HorizonStruct, ? super HorizonParams, Unit> LIZLLL = AFLambdaS489S0000000_33.get$arr$(1);
    public final Function2<? super VH, ? super Boolean, Unit> LJ = AFLambdaS446S0000000_33.get$arr$(5);
    public final Function1<? super VH, Unit> LJFF = AFLambdaS391S0000000_33.get$arr$(12);
    public final Function1<? super VH, Unit> LJI = AFLambdaS391S0000000_33.get$arr$(13);
    public final Function2<? super VH, ? super Integer, Unit> LJII = AFLambdaS446S0000000_33.get$arr$(3);
    public final Function4<? super VH, ? super Integer, ? super Float, ? super Integer, Unit> LJIIIIZZ = (BaseHorizonHolderDsl$onPageScrolledDsl$1) new Function4<VH, Integer, Float, Integer, Unit>() { // from class: com.bytedance.android.horizon.adapter.BaseHorizonHolderDsl$onPageScrolledDsl$1
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Integer num, Float f, Integer num2) {
            Object holder = (HorizonPagerAdapter.Holder) obj;
            int iIntValue = num.intValue();
            float fFloatValue = f.floatValue();
            int iIntValue2 = num2.intValue();
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ViewPager.OnPageChangeListener) {
                ((ViewPager.OnPageChangeListener) holder).onPageScrolled(iIntValue, fFloatValue, iIntValue2);
            }
            return Unit.INSTANCE;
        }
    };
    public final Function2<? super VH, ? super Integer, Unit> LJIIIZ = AFLambdaS446S0000000_33.get$arr$(4);

    public abstract void LIZ();
}
