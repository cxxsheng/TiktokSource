package X;

import android.graphics.Point;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.CutPageMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677150QaU {
    public final Function3<Point, SurfaceView, Boolean, INLEMediaRuntime> LIZ;
    public final CutPageMode LIZIZ;
    public final Function4<? super Boolean, ? super Float, ? super Float, ? super Float, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function2<? super Boolean, ? super Boolean, Unit> LJ;
    public final Function2<? super Boolean, ? super ItemCrop, Unit> LJFF;
    public final Function1<? super Boolean, Unit> LJI;
    public final Function1<? super Integer, Unit> LJII;
    public final Function2<? super Integer, ? super Boolean, Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function1<Boolean, Unit> LJIIJ;
    public final Function0<Boolean> LJIIJJI;
    public final Function0<ChangeLiveModeResult> LJIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C677150QaU) {
            return CheckNpe.checkEqual(((C677150QaU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateCutAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C677150QaU(Function3<? super Point, ? super SurfaceView, ? super Boolean, ? extends INLEMediaRuntime> initNleSession, CutPageMode cutPageMode, Function4<? super Boolean, ? super Float, ? super Float, ? super Float, Unit> onMove, Function0<Unit> onDown, Function2<? super Boolean, ? super Boolean, Unit> onUp, Function2<? super Boolean, ? super ItemCrop, Unit> onClickSave, Function1<? super Boolean, Unit> onClickClose, Function1<? super Integer, Unit> onScroll, Function2<? super Integer, ? super Boolean, Unit> onScrollIdle, Function0<Unit> onClickPlayIcon, Function1<? super Boolean, Unit> onClickLivePhotoTag, Function0<Boolean> isLivePhoto, Function0<ChangeLiveModeResult> changeLivePhotoMode) {
        Intrinsics.checkNotNullParameter(initNleSession, "initNleSession");
        Intrinsics.checkNotNullParameter(cutPageMode, "cutPageMode");
        Intrinsics.checkNotNullParameter(onMove, "onMove");
        Intrinsics.checkNotNullParameter(onDown, "onDown");
        Intrinsics.checkNotNullParameter(onUp, "onUp");
        Intrinsics.checkNotNullParameter(onClickSave, "onClickSave");
        Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        Intrinsics.checkNotNullParameter(onScrollIdle, "onScrollIdle");
        Intrinsics.checkNotNullParameter(onClickPlayIcon, "onClickPlayIcon");
        Intrinsics.checkNotNullParameter(onClickLivePhotoTag, "onClickLivePhotoTag");
        Intrinsics.checkNotNullParameter(isLivePhoto, "isLivePhoto");
        Intrinsics.checkNotNullParameter(changeLivePhotoMode, "changeLivePhotoMode");
        this.LIZ = initNleSession;
        this.LIZIZ = cutPageMode;
        this.LIZJ = onMove;
        this.LIZLLL = onDown;
        this.LJ = onUp;
        this.LJFF = onClickSave;
        this.LJI = onClickClose;
        this.LJII = onScroll;
        this.LJIIIIZZ = onScrollIdle;
        this.LJIIIZ = onClickPlayIcon;
        this.LJIIJ = onClickLivePhotoTag;
        this.LJIIJJI = isLivePhoto;
        this.LJIIL = changeLivePhotoMode;
    }
}
