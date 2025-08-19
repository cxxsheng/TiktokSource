package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0oCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1468140oCP implements InterfaceC1468150oCQ {
    public final Context LIZ;
    public final float LIZIZ;

    public abstract int LIZIZ();

    public abstract C1467120oAl LIZJ();

    public final float LIZLLL(int i) {
        return C06SV.LIZ(this.LIZ, i);
    }

    public AbstractC1468140oCP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LIZLLL(375);
    }

    @Override // X.InterfaceC1468150oCQ
    public final Rect LIZ(int i, int i2, Rect safeArea, LittleWindowPos position, C958930ax6 c958930ax6) {
        C1467120oAl c1467120oAl;
        Intrinsics.checkNotNullParameter(safeArea, "safeArea");
        Intrinsics.checkNotNullParameter(position, "position");
        float f = i / this.LIZIZ;
        if (position == LittleWindowPos.CUSTOM) {
            c1467120oAl = new C1467120oAl(LIZJ().LIZ, LIZJ().LIZIZ);
        } else {
            c1467120oAl = new C1467120oAl(MathKt__MathJVMKt.roundToInt(LIZLLL(LIZJ().LIZ) * f), MathKt__MathJVMKt.roundToInt(LIZLLL(LIZJ().LIZIZ) * f));
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(LIZLLL(LIZIZ()) * f);
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(LIZLLL(safeArea.left) * f);
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(LIZLLL(safeArea.right) * f);
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(LIZLLL(safeArea.bottom) * f);
        int i3 = C0UL1.LIZ[position.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 == 5) {
                            Rect rect = new Rect();
                            int i4 = c958930ax6.LIZIZ;
                            double d = (i2 - i4) / 2.0d;
                            double d2 = (i - c958930ax6.LIZ) / 2.0d;
                            rect.top = MathKt__MathJVMKt.roundToInt((i4 * c958930ax6.LIZLLL) + d);
                            rect.left = MathKt__MathJVMKt.roundToInt((c958930ax6.LIZ * c958930ax6.LIZJ) + d2);
                            rect.right = MathKt__MathJVMKt.roundToInt(d2 + (c958930ax6.LIZ * c958930ax6.LIZJ) + c1467120oAl.LIZ);
                            rect.bottom = MathKt__MathJVMKt.roundToInt(d + (c958930ax6.LIZIZ * c958930ax6.LIZLLL) + c1467120oAl.LIZIZ);
                            return rect;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return C1467110oAk.LIZ(c1467120oAl, i - iRoundToInt3, i2 - iRoundToInt4, 12);
                }
                return C1467110oAk.LIZ(c1467120oAl, i - iRoundToInt3, iRoundToInt, 6);
            }
            return C1467110oAk.LIZ(c1467120oAl, iRoundToInt2, iRoundToInt, 3);
        }
        return C1467110oAk.LIZ(c1467120oAl, i / 2, 0, 7);
    }
}
