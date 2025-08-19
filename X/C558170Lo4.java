package X;

import Y.ACallableS51S0101000_13;
import com.ss.android.ugc.aweme.im.thread.ImTask;

/* renamed from: X.0Lo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558170Lo4 {
    public final int LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;

    public C558170Lo4(int i) {
        this.LIZ = i;
    }

    public final void LIZ(int i) {
        ImTask.callInBackground("SetupMobReporter_report", new ACallableS51S0101000_13(this, i, 1));
    }
}
