package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ai2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949590ai2 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public C949590ai2(Function0<Unit> onEnterForeground, Function0<Unit> onEnterBackground, Function0<Unit> onDestroy) {
        Intrinsics.checkNotNullParameter(onEnterForeground, "onEnterForeground");
        Intrinsics.checkNotNullParameter(onEnterBackground, "onEnterBackground");
        Intrinsics.checkNotNullParameter(onDestroy, "onDestroy");
        this.LIZ = onEnterForeground;
        this.LIZIZ = onEnterBackground;
        this.LIZJ = onDestroy;
    }
}
