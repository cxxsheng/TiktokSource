package androidx.compose.foundation;

import X.C0EYM;
import X.C0F07;
import X.C0F47;
import X.C0FB9;
import X.C371100Ea1;
import X.C373230EdS;
import X.C373510Edu;
import X.C387000Ezf;
import X.C387020Ezh;
import X.C387120Ezr;
import X.C387160Ezv;
import X.C387180Ezx;
import X.C387200Ezz;
import X.InterfaceC371310EaM;
import X.InterfaceC387190Ezy;
import X.InterfaceC388360F4l;
import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.InspectableValueKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class AndroidEdgeEffectOverscrollEffect implements InterfaceC371310EaM {
    public final C387160Ezv LIZ;
    public C0EYM LIZIZ;
    public final EdgeEffect LIZJ;
    public final EdgeEffect LIZLLL;
    public final EdgeEffect LJ;
    public final EdgeEffect LJFF;
    public final List<EdgeEffect> LJI;
    public final EdgeEffect LJII;
    public final EdgeEffect LJIIIIZZ;
    public final EdgeEffect LJIIIZ;
    public final EdgeEffect LJIIJ;
    public int LJIIJJI;
    public final ParcelableSnapshotMutableIntState LJIIL;
    public final boolean LJIILIIL;
    public boolean LJIILJJIL;
    public long LJIILL;
    public final Function1<C0F47, Unit> LJIILLIIL;
    public C371100Ea1 LJIIZILJ;
    public final InterfaceC387190Ezy LJIJ;

    @Override // X.InterfaceC371310EaM
    public final InterfaceC387190Ezy LIZLLL() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC371310EaM
    public final boolean LIZJ() {
        List<EdgeEffect> list = this.LJI;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (C387200Ezz.LIZIZ(list.get(i)) != 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ() {
        if (this.LJIILIIL && this.LJIIJJI == this.LJIIL.LJFF()) {
            this.LJIIL.LJ(this.LJIIL.LJFF() + 1);
        }
    }

    public final void LJ() {
        List<EdgeEffect> list = this.LJI;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            EdgeEffect edgeEffect = list.get(i);
            edgeEffect.onRelease();
            if (!edgeEffect.isFinished() && !z) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z) {
            LJIIIIZZ();
        }
    }

    public final float LJIIIZ(long j, long j2) {
        float fLIZIZ = (-C387200Ezz.LIZLLL(this.LIZLLL, -(C0EYM.LJ(j) / C387000Ezf.LIZIZ(this.LJIILL)), 1 - (C0EYM.LIZLLL(j2) / C387000Ezf.LIZLLL(this.LJIILL)))) * C387000Ezf.LIZIZ(this.LJIILL);
        if (C387200Ezz.LIZIZ(this.LIZLLL) != 0.0f) {
            return C0EYM.LJ(j);
        }
        return fLIZIZ;
    }

    public final float LJIIJ(long j, long j2) {
        float fLIZLLL = C387200Ezz.LIZLLL(this.LJ, C0EYM.LIZLLL(j) / C387000Ezf.LIZLLL(this.LJIILL), 1 - (C0EYM.LJ(j2) / C387000Ezf.LIZIZ(this.LJIILL))) * C387000Ezf.LIZLLL(this.LJIILL);
        if (C387200Ezz.LIZIZ(this.LJ) != 0.0f) {
            return C0EYM.LIZLLL(j);
        }
        return fLIZLLL;
    }

    public final float LJIIJJI(long j, long j2) {
        float fLIZLLL = (-C387200Ezz.LIZLLL(this.LJFF, -(C0EYM.LIZLLL(j) / C387000Ezf.LIZLLL(this.LJIILL)), C0EYM.LJ(j2) / C387000Ezf.LIZIZ(this.LJIILL))) * C387000Ezf.LIZLLL(this.LJIILL);
        if (C387200Ezz.LIZIZ(this.LJFF) != 0.0f) {
            return C0EYM.LIZLLL(j);
        }
        return fLIZLLL;
    }

    public final float LJIIL(long j, long j2) {
        float fLIZLLL = C0EYM.LIZLLL(j2) / C387000Ezf.LIZLLL(this.LJIILL);
        float fLIZLLL2 = C387200Ezz.LIZLLL(this.LIZJ, C0EYM.LJ(j) / C387000Ezf.LIZIZ(this.LJIILL), fLIZLLL) * C387000Ezf.LIZIZ(this.LJIILL);
        if (C387200Ezz.LIZIZ(this.LIZJ) != 0.0f) {
            return C0EYM.LJ(j);
        }
        return fLIZLLL2;
    }

    public AndroidEdgeEffectOverscrollEffect(Context context, C387160Ezv c387160Ezv) {
        this.LIZ = c387160Ezv;
        EdgeEffect edgeEffectLIZ = C387200Ezz.LIZ(context);
        this.LIZJ = edgeEffectLIZ;
        EdgeEffect edgeEffectLIZ2 = C387200Ezz.LIZ(context);
        this.LIZLLL = edgeEffectLIZ2;
        EdgeEffect edgeEffectLIZ3 = C387200Ezz.LIZ(context);
        this.LJ = edgeEffectLIZ3;
        EdgeEffect edgeEffectLIZ4 = C387200Ezz.LIZ(context);
        this.LJFF = edgeEffectLIZ4;
        List<EdgeEffect> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new EdgeEffect[]{edgeEffectLIZ3, edgeEffectLIZ, edgeEffectLIZ4, edgeEffectLIZ2});
        this.LJI = listListOf;
        this.LJII = C387200Ezz.LIZ(context);
        this.LJIIIIZZ = C387200Ezz.LIZ(context);
        this.LJIIIZ = C387200Ezz.LIZ(context);
        this.LJIIJ = C387200Ezz.LIZ(context);
        int size = listListOf.size();
        for (int i = 0; i < size; i++) {
            listListOf.get(i).setColor(C0FB9.LJII(this.LIZ.LIZ));
        }
        this.LJIIJJI = -1;
        this.LJIIL = C0F07.LIZ(0);
        this.LJIILIIL = true;
        this.LJIILL = C387000Ezf.LIZIZ;
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 8);
        this.LJIILLIIL = aLambdaS892S0100000_8;
        C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
        InterfaceC387190Ezy interfaceC387190Ezy = AndroidOverscroll_androidKt.LIZ;
        c387180Ezx.getClass();
        Unit unit = Unit.INSTANCE;
        AndroidEdgeEffectOverscrollEffect$effectModifier$1 androidEdgeEffectOverscrollEffect$effectModifier$1 = new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null);
        C373510Edu c373510Edu = C373230EdS.LIZ;
        this.LJIJ = C387120Ezr.LIZ(interfaceC387190Ezy.LJIIIZ(new SuspendPointerInputElement(unit, null, androidEdgeEffectOverscrollEffect$effectModifier$1, 6)), aLambdaS892S0100000_8).LJIIIZ(new C387020Ezh(this, InspectableValueKt.LIZ));
    }

    public final boolean LJFF(InterfaceC388360F4l interfaceC388360F4l, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-C387000Ezf.LIZLLL(this.LJIILL), (-C387000Ezf.LIZIZ(this.LJIILL)) + interfaceC388360F4l.LJJLIIIJJIZ(this.LIZ.LIZIZ.LIZJ()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean LJI(InterfaceC388360F4l interfaceC388360F4l, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-C387000Ezf.LIZIZ(this.LJIILL), interfaceC388360F4l.LJJLIIIJJIZ(this.LIZ.LIZIZ.LIZ(interfaceC388360F4l.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean LJII(InterfaceC388360F4l interfaceC388360F4l, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(this.LJIILL));
        float fLIZIZ = this.LIZ.LIZIZ.LIZIZ(interfaceC388360F4l.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-iRoundToInt) + interfaceC388360F4l.LJJLIIIJJIZ(fLIZIZ));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0173  */
    @Override // X.InterfaceC371310EaM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r11, kotlin.jvm.functions.Function2<? super X.C371510Eag, ? super kotlin.coroutines.Continuation<? super X.C371510Eag>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.LIZIZ(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ae  */
    @Override // X.InterfaceC371310EaM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZ(kotlin.jvm.functions.Function1 r16, int r17, long r18) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.LIZ(kotlin.jvm.functions.Function1, int, long):long");
    }
}
