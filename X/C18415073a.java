package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18415073a implements InterfaceC18417073c, C07VH {
    public final InterfaceC18417073c a;

    @Override // X.InterfaceC18417073c
    public final void LIZ(Context context) {
        this.a.LIZ(context);
    }

    @Override // X.InterfaceC18417073c
    public final boolean LIZIZ(Context context) {
        return this.a.LIZIZ(context);
    }

    @Override // X.InterfaceC18417073c
    public final boolean LIZJ(Context context) {
        return this.a.LIZJ(context);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C18415073a(InterfaceC18417073c replayPermissionService) {
        Intrinsics.checkNotNullParameter(replayPermissionService, "replayPermissionService");
        this.a = replayPermissionService;
    }
}
