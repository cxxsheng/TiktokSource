package X;

import android.graphics.Matrix;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182831AOg {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<C2182821AOf, Unit> LIZJ;
    public final Function4<Matrix, Pair<Float, Float>, Pair<Float, Float>, Integer, Unit> LIZLLL;
    public final Function2<String, Boolean, Unit> LJ;
    public final Function2<String, String, Unit> LJFF;
    public final Function1<String, Unit> LJI;
    public final Function4<Integer, String, String, Integer, Unit> LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C2182831AOg(Function0<Unit> showPanel, Function0<Unit> closePanel, Function1<? super C2182821AOf, Unit> changeDisplayParams, Function4<? super Matrix, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Integer, Unit> save, Function2<? super String, ? super Boolean, Unit> clickCutRatioMob, Function2<? super String, ? super String, Unit> pinchPhotoCutMob, Function1<? super String, Unit> closePhotoCutPanelMob, Function4<? super Integer, ? super String, ? super String, ? super Integer, Unit> savePhotoCutMob) {
        Intrinsics.checkNotNullParameter(showPanel, "showPanel");
        Intrinsics.checkNotNullParameter(closePanel, "closePanel");
        Intrinsics.checkNotNullParameter(changeDisplayParams, "changeDisplayParams");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(clickCutRatioMob, "clickCutRatioMob");
        Intrinsics.checkNotNullParameter(pinchPhotoCutMob, "pinchPhotoCutMob");
        Intrinsics.checkNotNullParameter(closePhotoCutPanelMob, "closePhotoCutPanelMob");
        Intrinsics.checkNotNullParameter(savePhotoCutMob, "savePhotoCutMob");
        this.LIZ = showPanel;
        this.LIZIZ = closePanel;
        this.LIZJ = changeDisplayParams;
        this.LIZLLL = save;
        this.LJ = clickCutRatioMob;
        this.LJFF = pinchPhotoCutMob;
        this.LJI = closePhotoCutPanelMob;
        this.LJII = savePhotoCutMob;
    }
}
