package X;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ezh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387020Ezh extends AbstractC387060Ezl implements C0F08 {
    public final AndroidEdgeEffectOverscrollEffect LIZJ;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    public final int hashCode() {
        return this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawOverscrollModifier(overscrollEffect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C387020Ezh)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZJ, ((C387020Ezh) obj).LIZJ);
    }

    @Override // X.C0F08
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        boolean zLJI;
        interfaceC370990EZq.LJJJJIZL();
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.LIZJ;
        if (!C387000Ezf.LJ(androidEdgeEffectOverscrollEffect.LJIILL)) {
            InterfaceC372460EcD canvas = interfaceC370990EZq.LJJIJ().getCanvas();
            androidEdgeEffectOverscrollEffect.LJIIJJI = androidEdgeEffectOverscrollEffect.LJIIL.LJFF();
            Canvas canvasLIZ = C0FB8.LIZ(canvas);
            boolean z = true;
            if (C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LJIIIZ) != 0.0f) {
                androidEdgeEffectOverscrollEffect.LJII(interfaceC370990EZq, androidEdgeEffectOverscrollEffect.LJIIIZ, canvasLIZ);
                androidEdgeEffectOverscrollEffect.LJIIIZ.finish();
            }
            if (!androidEdgeEffectOverscrollEffect.LJ.isFinished()) {
                zLJI = androidEdgeEffectOverscrollEffect.LJI(interfaceC370990EZq, androidEdgeEffectOverscrollEffect.LJ, canvasLIZ);
                C387200Ezz.LIZLLL(androidEdgeEffectOverscrollEffect.LJIIIZ, C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LJ), 0.0f);
            } else {
                zLJI = false;
            }
            if (C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LJII) != 0.0f) {
                androidEdgeEffectOverscrollEffect.LJFF(interfaceC370990EZq, androidEdgeEffectOverscrollEffect.LJII, canvasLIZ);
                androidEdgeEffectOverscrollEffect.LJII.finish();
            }
            if (!androidEdgeEffectOverscrollEffect.LIZJ.isFinished()) {
                EdgeEffect edgeEffect = androidEdgeEffectOverscrollEffect.LIZJ;
                int iSave = canvasLIZ.save();
                canvasLIZ.translate(0.0f, interfaceC370990EZq.LJJLIIIJJIZ(androidEdgeEffectOverscrollEffect.LIZ.LIZIZ.LIZLLL()));
                boolean zDraw = edgeEffect.draw(canvasLIZ);
                canvasLIZ.restoreToCount(iSave);
                if (!zDraw && !zLJI) {
                    zLJI = false;
                } else {
                    zLJI = true;
                }
                C387200Ezz.LIZLLL(androidEdgeEffectOverscrollEffect.LJII, C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LIZJ), 0.0f);
            }
            if (C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LJIIJ) != 0.0f) {
                androidEdgeEffectOverscrollEffect.LJI(interfaceC370990EZq, androidEdgeEffectOverscrollEffect.LJIIJ, canvasLIZ);
                androidEdgeEffectOverscrollEffect.LJIIJ.finish();
            }
            if (!androidEdgeEffectOverscrollEffect.LJFF.isFinished()) {
                if (!androidEdgeEffectOverscrollEffect.LJII(interfaceC370990EZq, androidEdgeEffectOverscrollEffect.LJFF, canvasLIZ) && !zLJI) {
                    zLJI = false;
                } else {
                    zLJI = true;
                }
                C387200Ezz.LIZLLL(androidEdgeEffectOverscrollEffect.LJIIJ, C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LJFF), 0.0f);
            }
            if (C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LJIIIIZZ) != 0.0f) {
                EdgeEffect edgeEffect2 = androidEdgeEffectOverscrollEffect.LJIIIIZZ;
                int iSave2 = canvasLIZ.save();
                canvasLIZ.translate(0.0f, interfaceC370990EZq.LJJLIIIJJIZ(androidEdgeEffectOverscrollEffect.LIZ.LIZIZ.LIZLLL()));
                edgeEffect2.draw(canvasLIZ);
                canvasLIZ.restoreToCount(iSave2);
                androidEdgeEffectOverscrollEffect.LJIIIIZZ.finish();
            }
            if (!androidEdgeEffectOverscrollEffect.LIZLLL.isFinished()) {
                if (!androidEdgeEffectOverscrollEffect.LJFF(interfaceC370990EZq, androidEdgeEffectOverscrollEffect.LIZLLL, canvasLIZ) && !zLJI) {
                    z = false;
                }
                C387200Ezz.LIZLLL(androidEdgeEffectOverscrollEffect.LJIIIIZZ, C387200Ezz.LIZIZ(androidEdgeEffectOverscrollEffect.LIZLLL), 0.0f);
                zLJI = z;
            }
            if (zLJI) {
                androidEdgeEffectOverscrollEffect.LJIIIIZZ();
            }
        }
    }

    public C387020Ezh(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Function1<? super C387140Ezt, Unit> function1) {
        super(function1);
        this.LIZJ = androidEdgeEffectOverscrollEffect;
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
