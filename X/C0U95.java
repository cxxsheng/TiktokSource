package X;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U95, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U95 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<C0U87, Unit> LIZJ;
    public final Function1<MotionEvent, Boolean> LIZLLL;
    public final Function2<Integer, C0U9G, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Boolean> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function1<C0U9H, Unit> LJIIIZ;
    public final Function3<Integer, Integer, Integer, Unit> LJIIJ;
    public final Function1<C0U9G, Unit> LJIIJJI;
    public final Function2<Integer, Integer, Unit> LJIIL;
    public final Function0<Unit> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U95)) {
            return false;
        }
        C0U95 c0u95 = (C0U95) obj;
        return Intrinsics.areEqual(this.LIZ, c0u95.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0u95.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0u95.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0u95.LIZLLL) && Intrinsics.areEqual(this.LJ, c0u95.LJ) && Intrinsics.areEqual(this.LJFF, c0u95.LJFF) && Intrinsics.areEqual(this.LJI, c0u95.LJI) && Intrinsics.areEqual(this.LJII, c0u95.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0u95.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0u95.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0u95.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0u95.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0u95.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0u95.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
        Function0<Unit> function0 = this.LJIILIIL;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        return "TemplateListActions(cancel=" + this.LIZ + ", save=" + this.LIZIZ + ", changePack=" + this.LIZJ + ", handeTouchEvent=" + this.LIZLLL + ", templateItemClick=" + this.LJ + ", cleanTemplate=" + this.LJFF + ", useAllPack=" + this.LJI + ", hasUseTemplate=" + this.LJII + ", retry=" + this.LJIIIIZZ + ", requestTemplateListWithKey=" + this.LJIIIZ + ", setVisiblePosition=" + this.LJIIJ + ", moItemShow=" + this.LJIIJJI + ", preload=" + this.LJIIL + ", onShowAnimDone=" + this.LJIILIIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0U95(Function0<Unit> cancel, Function0<Unit> save, Function1<? super C0U87, Unit> changePack, Function1<? super MotionEvent, Boolean> handeTouchEvent, Function2<? super Integer, ? super C0U9G, Unit> templateItemClick, Function0<Unit> cleanTemplate, Function0<Unit> useAllPack, Function0<Boolean> hasUseTemplate, Function0<Unit> retry, Function1<? super C0U9H, Unit> requestTemplateListWithKey, Function3<? super Integer, ? super Integer, ? super Integer, Unit> setVisiblePosition, Function1<? super C0U9G, Unit> moItemShow, Function2<? super Integer, ? super Integer, Unit> preload, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(changePack, "changePack");
        Intrinsics.checkNotNullParameter(handeTouchEvent, "handeTouchEvent");
        Intrinsics.checkNotNullParameter(templateItemClick, "templateItemClick");
        Intrinsics.checkNotNullParameter(cleanTemplate, "cleanTemplate");
        Intrinsics.checkNotNullParameter(useAllPack, "useAllPack");
        Intrinsics.checkNotNullParameter(hasUseTemplate, "hasUseTemplate");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(requestTemplateListWithKey, "requestTemplateListWithKey");
        Intrinsics.checkNotNullParameter(setVisiblePosition, "setVisiblePosition");
        Intrinsics.checkNotNullParameter(moItemShow, "moItemShow");
        Intrinsics.checkNotNullParameter(preload, "preload");
        this.LIZ = cancel;
        this.LIZIZ = save;
        this.LIZJ = changePack;
        this.LIZLLL = handeTouchEvent;
        this.LJ = templateItemClick;
        this.LJFF = cleanTemplate;
        this.LJI = useAllPack;
        this.LJII = hasUseTemplate;
        this.LJIIIIZZ = retry;
        this.LJIIIZ = requestTemplateListWithKey;
        this.LJIIJ = setVisiblePosition;
        this.LJIIJJI = moItemShow;
        this.LJIIL = preload;
        this.LJIILIIL = function0;
    }
}
