package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1258004pL {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<Function0<Unit>, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1258004pL(Function0<Unit> backRecordViewClick, Function0<Unit> publishViewClick, Function0<Unit> downloadViewClick, Function1<? super Function0<Unit>, Unit> permissionViewClick) {
        Intrinsics.checkNotNullParameter(backRecordViewClick, "backRecordViewClick");
        Intrinsics.checkNotNullParameter(publishViewClick, "publishViewClick");
        Intrinsics.checkNotNullParameter(downloadViewClick, "downloadViewClick");
        Intrinsics.checkNotNullParameter(permissionViewClick, "permissionViewClick");
        this.LIZ = backRecordViewClick;
        this.LIZIZ = publishViewClick;
        this.LIZJ = downloadViewClick;
        this.LIZLLL = permissionViewClick;
    }
}
