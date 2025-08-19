package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GOJ {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function3<List<C421110GWk>, List<String>, String, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0GOJ(Function0<Unit> clickBack, Function0<Unit> refreshKeywords, Function3<? super List<C421110GWk>, ? super List<String>, ? super String, Unit> clickFinish, Function0<Unit> clickRefImgEntry, Function0<Unit> removeRefImg) {
        Intrinsics.checkNotNullParameter(clickBack, "clickBack");
        Intrinsics.checkNotNullParameter(refreshKeywords, "refreshKeywords");
        Intrinsics.checkNotNullParameter(clickFinish, "clickFinish");
        Intrinsics.checkNotNullParameter(clickRefImgEntry, "clickRefImgEntry");
        Intrinsics.checkNotNullParameter(removeRefImg, "removeRefImg");
        this.LIZ = clickBack;
        this.LIZIZ = refreshKeywords;
        this.LIZJ = clickFinish;
        this.LIZLLL = clickRefImgEntry;
        this.LJ = removeRefImg;
    }
}
