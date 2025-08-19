package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.util.Size;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.CornerState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376130lo0 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function4<Integer, String, Function1<? super Size, Bitmap>, Function1<? super Size, C1376100lnx>, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function1<Integer, Unit> LJIIIZ;
    public final Function2<Boolean, CornerState, Unit> LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public final Function0<Unit> LJIIL;
    public final Function1<String, String> LJIILIIL;
    public final Function3<List<C1376270loE>, List<C1376270loE>, Path, Pair<Boolean, Boolean>> LJIILJJIL;
    public final Function3<C1375960lnj, C1375960lnj, Path, Unit> LJIILL;
    public final Function2<Path, C1375960lnj, Unit> LJIILLIIL;
    public final Function2<Path, C1375960lnj, Unit> LJIIZILJ;
    public final Function1<Context, Boolean> LJIJ;
    public final Function0<Unit> LJIJI;
    public final Function1<Bitmap, Unit> LJIJJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376130lo0) {
            return CheckNpe.checkEqual(((C1376130lo0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditEraseActions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1376130lo0(Function0<Unit> cancel, Function0<Unit> confirm, Function0<Unit> autoEraseMode, Function0<Unit> manualEraseMode, Function0<Unit> mosaicEraseMode, Function4<? super Integer, ? super String, ? super Function1<? super Size, Bitmap>, ? super Function1<? super Size, C1376100lnx>, Unit> doErase, Function0<Unit> undo, Function0<Unit> redo, Function0<Unit> compare, Function1<? super Integer, Unit> changePenSizeFreeze, Function2<? super Boolean, ? super CornerState, Unit> onPenPositionChanged, Function0<Unit> onPenDown, Function0<Unit> onPenUp, Function1<? super String, String> getMaskPath, Function3<? super List<C1376270loE>, ? super List<C1376270loE>, ? super Path, Pair<Boolean, Boolean>> onPreCheckAutoSelect, Function3<? super C1375960lnj, ? super C1375960lnj, ? super Path, Unit> onAutoSelectChanged, Function2<? super Path, ? super C1375960lnj, Unit> onManualSelectChanged, Function2<? super Path, ? super C1375960lnj, Unit> onMosaicSelectChanged, Function1<? super Context, Boolean> checkLoginState, Function0<Unit> cancelEraseReq, Function1<? super Bitmap, Unit> onCreateMosaicInfo) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(autoEraseMode, "autoEraseMode");
        Intrinsics.checkNotNullParameter(manualEraseMode, "manualEraseMode");
        Intrinsics.checkNotNullParameter(mosaicEraseMode, "mosaicEraseMode");
        Intrinsics.checkNotNullParameter(doErase, "doErase");
        Intrinsics.checkNotNullParameter(undo, "undo");
        Intrinsics.checkNotNullParameter(redo, "redo");
        Intrinsics.checkNotNullParameter(compare, "compare");
        Intrinsics.checkNotNullParameter(changePenSizeFreeze, "changePenSizeFreeze");
        Intrinsics.checkNotNullParameter(onPenPositionChanged, "onPenPositionChanged");
        Intrinsics.checkNotNullParameter(onPenDown, "onPenDown");
        Intrinsics.checkNotNullParameter(onPenUp, "onPenUp");
        Intrinsics.checkNotNullParameter(getMaskPath, "getMaskPath");
        Intrinsics.checkNotNullParameter(onPreCheckAutoSelect, "onPreCheckAutoSelect");
        Intrinsics.checkNotNullParameter(onAutoSelectChanged, "onAutoSelectChanged");
        Intrinsics.checkNotNullParameter(onManualSelectChanged, "onManualSelectChanged");
        Intrinsics.checkNotNullParameter(onMosaicSelectChanged, "onMosaicSelectChanged");
        Intrinsics.checkNotNullParameter(checkLoginState, "checkLoginState");
        Intrinsics.checkNotNullParameter(cancelEraseReq, "cancelEraseReq");
        Intrinsics.checkNotNullParameter(onCreateMosaicInfo, "onCreateMosaicInfo");
        this.LIZ = cancel;
        this.LIZIZ = confirm;
        this.LIZJ = autoEraseMode;
        this.LIZLLL = manualEraseMode;
        this.LJ = mosaicEraseMode;
        this.LJFF = doErase;
        this.LJI = undo;
        this.LJII = redo;
        this.LJIIIIZZ = compare;
        this.LJIIIZ = changePenSizeFreeze;
        this.LJIIJ = onPenPositionChanged;
        this.LJIIJJI = onPenDown;
        this.LJIIL = onPenUp;
        this.LJIILIIL = getMaskPath;
        this.LJIILJJIL = onPreCheckAutoSelect;
        this.LJIILL = onAutoSelectChanged;
        this.LJIILLIIL = onManualSelectChanged;
        this.LJIIZILJ = onMosaicSelectChanged;
        this.LJIJ = checkLoginState;
        this.LJIJI = cancelEraseReq;
        this.LJIJJ = onCreateMosaicInfo;
    }
}
