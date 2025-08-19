package com.bytedance.android.livesdk.ktvapi.config;

import X.AbstractC654000PeF;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ScrollLyricConfigV2 extends AbstractC654000PeF {
    public static final int LJIJI = (int) UtilityKotlinExtentionsKt.LJIIIZ(350);
    public Integer LJFF;
    public Integer LJI;
    public Integer LJII;
    public int LJIIIIZZ;
    public int LJIIL;
    public boolean LJIILJJIL;
    public boolean LJIILLIIL;
    public final NextLiveData<Float> LJIIIZ = new NextLiveData<>();
    public final ArrayList<WeakReference<Function1<Integer, Unit>>> LJIIJ = new ArrayList<>();
    public int LJIIJJI = 7;
    public final NextLiveData<Integer> LJIILIIL = new NextLiveData<>();
    public boolean LJIILL = true;
    public boolean LJIIZILJ = true;
    public boolean LJIJ = true;

    public final void LIZ() {
        float f = 23;
        this.LIZIZ.setTextSize(UtilityKotlinExtentionsKt.getSp(f));
        this.LIZJ.setTextSize(UtilityKotlinExtentionsKt.getSp(f));
        this.LIZLLL.setTextSize(UtilityKotlinExtentionsKt.getSp(17));
    }

    public ScrollLyricConfigV2() {
        AFLambdaS369S0000000_15 func = AFLambdaS369S0000000_15.get$arr$(140);
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(this.LIZJ);
        this.LIZ = LJIJI / this.LJIIJJI;
        AFLambdaS369S0000000_15 func2 = AFLambdaS369S0000000_15.get$arr$(141);
        Intrinsics.checkNotNullParameter(func2, "func");
        func2.invoke(this.LIZIZ);
        Paint paint = this.LIZLLL;
        paint.setTextSize(UtilityKotlinExtentionsKt.LJIIIZ(17));
        paint.setStrokeWidth(1.0f);
        paint.setAntiAlias(true);
        paint.setLetterSpacing(0.05f);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C9ffffff"));
    }

    public final void LIZIZ(int i) {
        this.LJIIIIZZ = i;
        Iterator<WeakReference<Function1<Integer, Unit>>> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            Function1<Integer, Unit> function1 = it.next().get();
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }
    }
}
