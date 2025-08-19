package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04rJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1270204rJ {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<View, Unit> LJ;
    public final Function1<View, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function2<View, View, Unit> LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C1270204rJ(Function0<Unit> nextClick, Function0<Unit> quickPublishClick, Function0<Unit> settingClick, Function0<Unit> bottomEffectClick, Function1<? super View, Unit> bottomBackClick, Function1<? super View, Unit> backViewReady, Function0<Unit> bottomSaveLocalClick, Function2<? super View, ? super View, Unit> bottomPermissionViewReady) {
        Intrinsics.checkNotNullParameter(nextClick, "nextClick");
        Intrinsics.checkNotNullParameter(quickPublishClick, "quickPublishClick");
        Intrinsics.checkNotNullParameter(settingClick, "settingClick");
        Intrinsics.checkNotNullParameter(bottomEffectClick, "bottomEffectClick");
        Intrinsics.checkNotNullParameter(bottomBackClick, "bottomBackClick");
        Intrinsics.checkNotNullParameter(backViewReady, "backViewReady");
        Intrinsics.checkNotNullParameter(bottomSaveLocalClick, "bottomSaveLocalClick");
        Intrinsics.checkNotNullParameter(bottomPermissionViewReady, "bottomPermissionViewReady");
        this.LIZ = nextClick;
        this.LIZIZ = quickPublishClick;
        this.LIZJ = settingClick;
        this.LIZLLL = bottomEffectClick;
        this.LJ = bottomBackClick;
        this.LJFF = backViewReady;
        this.LJI = bottomSaveLocalClick;
        this.LJII = bottomPermissionViewReady;
    }
}
