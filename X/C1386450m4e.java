package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386450m4e {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public C1386450m4e(Function0<Unit> saveDraftClick, Function0<Unit> publishClick, Function0<Unit> publishFriendsDailyClick, Function0<Unit> reeditClick) {
        Intrinsics.checkNotNullParameter(saveDraftClick, "saveDraftClick");
        Intrinsics.checkNotNullParameter(publishClick, "publishClick");
        Intrinsics.checkNotNullParameter(publishFriendsDailyClick, "publishFriendsDailyClick");
        Intrinsics.checkNotNullParameter(reeditClick, "reeditClick");
        this.LIZ = saveDraftClick;
        this.LIZIZ = publishClick;
        this.LIZJ = publishFriendsDailyClick;
        this.LIZLLL = reeditClick;
    }
}
