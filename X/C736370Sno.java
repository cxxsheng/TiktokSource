package X;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736370Sno {
    public final List<InterfaceC734820SlJ> LIZ;
    public final Function1<View, Pair<Integer, Integer>> LIZIZ;
    public final Function1<BaseSticker, Unit> LIZJ;
    public final FrameLayout LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Function0<Integer> LJI;
    public final Function1<String, Integer> LJII;
    public final Function2<BaseSticker, Integer, RectF> LJIIIIZZ;
    public final Function0<RectF> LJIIIZ;
    public final Float LJIIJ;
    public final Float LJIIJJI;
    public final Float LJIIL;
    public final Float LJIILIIL;
    public final boolean LJIILJJIL;
    public final C2363431HWw LJIILL;
    public final Function0<Float> LJIILLIIL;
    public final boolean LJIIZILJ;
    public final InterfaceC734850SlM LJIJ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C736370Sno() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 524287);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736370Sno)) {
            return false;
        }
        C736370Sno c736370Sno = (C736370Sno) obj;
        return Intrinsics.areEqual(this.LIZ, c736370Sno.LIZ) && Intrinsics.areEqual(this.LIZIZ, c736370Sno.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c736370Sno.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c736370Sno.LIZLLL) && this.LJ == c736370Sno.LJ && this.LJFF == c736370Sno.LJFF && Intrinsics.areEqual(this.LJI, c736370Sno.LJI) && Intrinsics.areEqual(this.LJII, c736370Sno.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c736370Sno.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c736370Sno.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c736370Sno.LJIIJ) && Intrinsics.areEqual((Object) this.LJIIJJI, (Object) c736370Sno.LJIIJJI) && Intrinsics.areEqual((Object) this.LJIIL, (Object) c736370Sno.LJIIL) && Intrinsics.areEqual((Object) this.LJIILIIL, (Object) c736370Sno.LJIILIIL) && this.LJIILJJIL == c736370Sno.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c736370Sno.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c736370Sno.LJIILLIIL) && this.LJIIZILJ == c736370Sno.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c736370Sno.LJIJ);
    }

    public final int hashCode() {
        List<InterfaceC734820SlJ> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Function1<View, Pair<Integer, Integer>> function1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<BaseSticker, Unit> function12 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function12 == null ? 0 : function12.hashCode())) * 31;
        FrameLayout frameLayout = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (frameLayout == null ? 0 : frameLayout.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Function0<Integer> function0 = this.LJI;
        int iHashCode5 = (iHashCode4 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<String, Integer> function13 = this.LJII;
        int iHashCode6 = (iHashCode5 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function2<BaseSticker, Integer, RectF> function2 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0<RectF> function02 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Float f = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJIILIIL;
        int iHashCode12 = (((iHashCode11 + (f4 == null ? 0 : f4.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        C2363431HWw c2363431HWw = this.LJIILL;
        return ((((((iHashCode12 + (c2363431HWw != null ? c2363431HWw.hashCode() : 0)) * 31) + this.LJIILLIIL.hashCode()) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + this.LJIJ.hashCode();
    }

    public final String toString() {
        return "StickerContainerConfig(interceptors=" + this.LIZ + ", containerOffset=" + this.LIZIZ + ", changeIndexToTopListener=" + this.LIZJ + ", stickerLayer=" + this.LIZLLL + ", isOpenDebugSticker=" + this.LJ + ", isNewHelperBox=" + this.LJFF + ", currentTime=" + this.LJI + ", videoLength=" + this.LJII + ", realRegion=" + this.LJIIIIZZ + ", imageCanvasRect=" + this.LJIIIZ + ", leftBorderMarginDp=" + this.LJIIJ + ", topBorderMarginDp=" + this.LJIIJJI + ", rightBorderMarginDp=" + this.LJIIL + ", bottomBorderMarginDp=" + this.LJIILIIL + ", enableVideoTemplateProceedEdit=" + this.LJIILJJIL + ", auxiliaryLineShowConfig=" + this.LJIILL + ", stickerContainerScale=" + this.LJIILLIIL + ", enableBubble=" + this.LJIIZILJ + ", defaultBoundingBoxScene=" + this.LJIJ + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C736370Sno(List list, Function1 function1, Function1 function12, FrameLayout frameLayout, boolean z, Function0 function0, Function2 function2, Function0 function02, Float f, Float f2, Float f3, Float f4, boolean z2, C2363431HWw c2363431HWw, Function0 function03, int i) {
        boolean z3;
        C2363431HWw c2363431HWw2 = c2363431HWw;
        boolean z4 = z2;
        Float f5 = f4;
        Float f6 = f3;
        Float f7 = f2;
        Float f8 = f;
        Function0 function04 = function02;
        Function2 function22 = function2;
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = function03;
        Function0 function05 = function0;
        boolean z5 = z;
        FrameLayout frameLayout2 = frameLayout;
        Function1 function13 = function12;
        Function1 function14 = function1;
        List list2 = (i & 1) != 0 ? null : list;
        function14 = (i & 2) != 0 ? null : function14;
        function13 = (i & 4) != 0 ? null : function13;
        frameLayout2 = (i & 8) != 0 ? null : frameLayout2;
        z5 = (i & 16) != 0 ? false : z5;
        function05 = (i & 64) != 0 ? null : function05;
        function22 = (i & 256) != 0 ? null : function22;
        function04 = (i & 512) != 0 ? null : function04;
        f8 = (i & 1024) != 0 ? null : f8;
        f7 = (i & 2048) != 0 ? null : f7;
        f6 = (i & 4096) != 0 ? null : f6;
        f5 = (i & 8192) != 0 ? null : f5;
        z4 = (i & 16384) != 0 ? false : z4;
        c2363431HWw2 = (32768 & i) != 0 ? null : c2363431HWw2;
        aFLambdaS315S0000000_17 = (65536 & i) != 0 ? AFLambdaS315S0000000_17.get$arr$(418) : aFLambdaS315S0000000_17;
        if ((131072 & i) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this(list2, function14, function13, frameLayout2, z5, false, function05, null, function22, function04, f8, f7, f6, f5, z4, c2363431HWw2, aFLambdaS315S0000000_17, z3, (i & 262144) != 0 ? C731450Sfs.LIZ : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C736370Sno(List<? extends InterfaceC734820SlJ> list, Function1<? super View, Pair<Integer, Integer>> function1, Function1<? super BaseSticker, Unit> function12, FrameLayout frameLayout, boolean z, boolean z2, Function0<Integer> function0, Function1<? super String, Integer> function13, Function2<? super BaseSticker, ? super Integer, ? extends RectF> function2, Function0<? extends RectF> function02, Float f, Float f2, Float f3, Float f4, boolean z3, C2363431HWw c2363431HWw, Function0<Float> stickerContainerScale, boolean z4, InterfaceC734850SlM defaultBoundingBoxScene) {
        Intrinsics.checkNotNullParameter(stickerContainerScale, "stickerContainerScale");
        Intrinsics.checkNotNullParameter(defaultBoundingBoxScene, "defaultBoundingBoxScene");
        this.LIZ = list;
        this.LIZIZ = function1;
        this.LIZJ = function12;
        this.LIZLLL = frameLayout;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = function0;
        this.LJII = function13;
        this.LJIIIIZZ = function2;
        this.LJIIIZ = function02;
        this.LJIIJ = f;
        this.LJIIJJI = f2;
        this.LJIIL = f3;
        this.LJIILIIL = f4;
        this.LJIILJJIL = z3;
        this.LJIILL = c2363431HWw;
        this.LJIILLIIL = stickerContainerScale;
        this.LJIIZILJ = z4;
        this.LJIJ = defaultBoundingBoxScene;
    }
}
