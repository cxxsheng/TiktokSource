package X;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762130ToG {
    public final Function2<Rect, Boolean, Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public C762130ToG(Function0 onAnimStart, Function2 updateLocationInfo) {
        Intrinsics.checkNotNullParameter(updateLocationInfo, "updateLocationInfo");
        Intrinsics.checkNotNullParameter(onAnimStart, "onAnimStart");
        this.LIZ = updateLocationInfo;
        this.LIZIZ = onAnimStart;
    }
}
