package X;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;

/* renamed from: X.0idS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254270idS {
    public final Instrumentation LIZ;
    public final IBinder LIZIZ;
    public final IBinder LIZJ;
    public final Activity LIZLLL;
    public final Bundle LJ;

    public final void LIZ(Context context, Intent[] intentArr) {
        Instrumentation instrumentation = this.LIZ;
        if (instrumentation != null) {
            instrumentation.execStartActivities(context, this.LIZIZ, this.LIZJ, this.LIZLLL, intentArr, this.LJ);
        }
    }

    public C1254270idS(Instrumentation instrumentation, IBinder iBinder, IBinder iBinder2, Activity activity, Bundle bundle) {
        this.LIZ = instrumentation;
        this.LIZIZ = iBinder;
        this.LIZJ = iBinder2;
        this.LIZLLL = activity;
        this.LJ = bundle;
    }
}
