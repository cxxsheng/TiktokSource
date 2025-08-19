package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC737950SqM {
    public final Function0<Boolean> LIZ;
    public final Context LIZIZ;
    public final InterfaceC737490Spc LIZJ;
    public C733600SjL LIZLLL;
    public final Lazy LJ;
    public InterfaceC709600Rlj LJFF;

    public abstract void LIZ(TextTemplateStickerModel textTemplateStickerModel);

    public abstract int LIZJ();

    public abstract void LIZLLL(C734030Sk2 c734030Sk2);

    public abstract void LJ();

    public abstract void LJI(C737930SqK c737930SqK, boolean z);

    public abstract void LJII(TextStickerV2 textStickerV2);

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public abstract void LJIIJ(boolean z);

    public abstract int LJIIJJI(int i, String str);

    public abstract void LJIIL(int i, Integer num, Integer num2, Integer num3, C1371380lgL c1371380lgL);

    public final Boolean LJFF() {
        C733600SjL c733600SjL = this.LIZLLL;
        if (c733600SjL != null) {
            int size = c733600SjL.L.LIZIZ.getTextList().size();
            boolean z = true;
            if (size <= 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    public AbstractC737950SqM(Function0 canAddSticker, FragmentActivity context, InterfaceC737490Spc interfaceC737490Spc) {
        Intrinsics.checkNotNullParameter(canAddSticker, "canAddSticker");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = canAddSticker;
        this.LIZIZ = context;
        this.LIZJ = interfaceC737490Spc;
        C736350Snm.LIZ.getClass();
        C736350Snm.LJ(null);
        C736350Snm.LIZJ(null);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1026));
    }

    public static Pair LIZIZ(float f, float f2, Pair veSize, boolean z) {
        Intrinsics.checkNotNullParameter(veSize, "veSize");
        C736350Snm.LIZ.getClass();
        int iLJ = C736350Snm.LJ(null);
        int iLIZJ = C736350Snm.LIZJ(null);
        if (z) {
            iLJ = ((Number) veSize.getFirst()).intValue();
            iLIZJ = ((Number) veSize.getSecond()).intValue();
        }
        return TuplesKt.to(Float.valueOf(C733960Sjv.LJ(f, iLJ, z)), Float.valueOf(C733960Sjv.LJI(f2, iLIZJ, z)));
    }
}
