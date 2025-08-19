package X;

import android.view.View;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS142S0201000_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723480SJj implements C0SK3 {
    public final /* synthetic */ C723440SJf a;

    public C723480SJj(C723440SJf c723440SJf) {
        this.a = c723440SJf;
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Effect effectLLLLJI;
        Intrinsics.checkNotNullParameter(view, "view");
        if (-1 == i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C723440SJf c723440SJf = this.a;
        if (jCurrentTimeMillis - c723440SJf.j < 1000) {
            return;
        }
        c723440SJf.j = System.currentTimeMillis();
        C723440SJf c723440SJf2 = this.a;
        c723440SJf2.e = true;
        if (i <= 0) {
            if (c723440SJf2.g != i && c723440SJf2.f != i) {
                c723440SJf2.LLLLL();
                c723440SJf2.LLLLLIL(i);
                c723440SJf2.d.LJ.invoke();
                return;
            }
            return;
        }
        if (c723440SJf2.g == i || i == c723440SJf2.f || (effectLLLLJI = c723440SJf2.LLLLJI(i)) == null) {
            return;
        }
        c723440SJf2.d.LIZIZ.invoke(effectLLLLJI, "", "");
        c723440SJf2.LLLLL();
        c723440SJf2.d.LIZJ.invoke(effectLLLLJI, new ALambdaS121S0101000_17(c723440SJf2, i, 20), null, new ALambdaS142S0201000_17(effectLLLLJI, c723440SJf2, i, 1), new ALambdaS68S0201000_17(effectLLLLJI, c723440SJf2, i, 5));
    }
}
