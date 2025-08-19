package X;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128980fNN implements InterfaceC1128610fMm {
    public final Context LIZ;
    public final WeakReference<Activity> LIZIZ;
    public final String LIZJ;
    public final C1127460fKv LIZLLL;
    public final C1127460fKv LJ;
    public final C1127740fLN LJFF;

    @Override // X.InterfaceC1128610fMm
    public final C1127740fLN LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1128610fMm
    public final C1127460fKv LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1128610fMm
    public final C1127460fKv LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1128610fMm
    public final WeakReference<Activity> getActivity() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1128610fMm
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1128610fMm
    public final String getScheduleType() {
        return this.LIZJ;
    }

    public C1128980fNN(Context context, WeakReference<Activity> activity, String scheduleType, C1127460fKv c1127460fKv, C1127460fKv c1127460fKv2, C1127740fLN c1127740fLN) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
        this.LIZ = context;
        this.LIZIZ = activity;
        this.LIZJ = scheduleType;
        this.LIZLLL = c1127460fKv;
        this.LJ = c1127460fKv2;
        this.LJFF = c1127740fLN;
    }
}
