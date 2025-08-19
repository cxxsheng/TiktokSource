package X;

import com.google.ar.core.ArCoreApk;
import com.google.ar.core.InstallActivity;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.google.ar.core.u;

/* renamed from: X.19vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21739319vo {
    public boolean LIZ;
    public final /* synthetic */ InstallActivity LIZIZ;

    public C21739319vo(InstallActivity installActivity) {
        this.LIZIZ = installActivity;
    }

    public final void LIZIZ(FatalException fatalException) {
        synchronized (this.LIZIZ) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            this.LIZIZ.lastEvent = u.CANCELLED;
            this.LIZIZ.finishWithFailure(fatalException);
        }
    }

    public final void LIZ(u uVar) {
        synchronized (this.LIZIZ) {
            if (this.LIZ) {
                return;
            }
            this.LIZIZ.lastEvent = uVar;
            ArCoreApk.Availability availability = ArCoreApk.Availability.UNKNOWN_ERROR;
            int iOrdinal = uVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        InstallActivity installActivity = this.LIZIZ;
                        if (!installActivity.waitingForCompletion && C21739419vp.LJIIJJI.LIZJ) {
                            installActivity.closeInstaller();
                        }
                        this.LIZIZ.finishWithFailure(null);
                    }
                } else {
                    this.LIZIZ.finishWithFailure(new UnavailableUserDeclinedInstallationException());
                }
                this.LIZ = true;
            }
        }
    }
}
