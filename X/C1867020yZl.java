package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867020yZl implements InterfaceC834820WiD {
    public final InterfaceC834820WiD LIZ;
    public final C19527011Ld LIZIZ;

    public C1867020yZl(InterfaceC834820WiD delegate, C19527011Ld ripsTimeStatistics) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(ripsTimeStatistics, "ripsTimeStatistics");
        this.LIZ = delegate;
        this.LIZIZ = ripsTimeStatistics;
    }

    @Override // X.InterfaceC834820WiD
    public final View LIZ(Context context, int i, ViewGroup viewGroup, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C19527011Ld c19527011Ld = this.LIZIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        View viewLIZ = this.LIZ.LIZ(context, i, viewGroup, scene);
        c19527011Ld.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_create_ui_view_duration_detail", scene);
        return viewLIZ;
    }
}
