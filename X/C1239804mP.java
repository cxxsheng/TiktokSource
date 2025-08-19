package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1239804mP {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public C1239804mP(Function0<Unit> onSelectCoverClick, Function0<Unit> onPublishClick) {
        Intrinsics.checkNotNullParameter(onSelectCoverClick, "onSelectCoverClick");
        Intrinsics.checkNotNullParameter(onPublishClick, "onPublishClick");
        this.LIZ = onSelectCoverClick;
        this.LIZIZ = onPublishClick;
    }
}
