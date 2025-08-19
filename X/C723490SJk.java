package X;

import android.view.View;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS142S0201000_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723490SJk implements C0SK3 {
    public final /* synthetic */ C723430SJe a;

    public C723490SJk(C723430SJe c723430SJe) {
        this.a = c723430SJe;
    }

    @Override // X.C0SK3
    public final void LIZ(int i, View view) {
        Effect effectLLLLJI;
        Intrinsics.checkNotNullParameter(view, "view");
        if (-1 == i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C723430SJe c723430SJe = this.a;
        if (jCurrentTimeMillis - c723430SJe.k < 1000) {
            return;
        }
        c723430SJe.k = System.currentTimeMillis();
        this.a.getClass();
        C723430SJe c723430SJe2 = this.a;
        if (i <= 0) {
            if (c723430SJe2.g != i) {
                c723430SJe2.LLLLL();
                c723430SJe2.LLLLLIL(i);
                c723430SJe2.f.LLZLLLL();
                return;
            }
            return;
        }
        if (c723430SJe2.h == i || i == c723430SJe2.g || (effectLLLLJI = c723430SJe2.LLLLJI(i)) == null) {
            return;
        }
        c723430SJe2.f.Zb(effectLLLLJI, "", "");
        c723430SJe2.LLLLL();
        c723430SJe2.f.Mb(c723430SJe2.c, effectLLLLJI, new ALambdaS121S0101000_17(c723430SJe2, i, 7), null, new ALambdaS142S0201000_17(effectLLLLJI, c723430SJe2, i, 0), new ALambdaS68S0201000_17(effectLLLLJI, c723430SJe2, i, 2));
    }
}
