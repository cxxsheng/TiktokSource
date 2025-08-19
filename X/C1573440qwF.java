package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573440qwF {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC944310aZW LIZ;
    public final C146D LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZIZ() {
        this.LJFF = true;
        if (this.LIZJ == null && !this.LJI) {
            this.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public final void LIZJ() {
        Long l = this.LIZJ;
        if (l != null) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - l.longValue()) - this.LJ;
            Aweme aweme = this.LIZIZ.getAweme();
            if (aweme != null) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow_over", null);
                c19818112ZcLJ.LIZJ(Long.valueOf(jElapsedRealtime), "component_real_duration");
                c19818112ZcLJ.LIZJ(this.LIZ.toString(), "component_enum");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = 0L;
        this.LJFF = false;
        this.LJI = false;
    }

    public final void LIZ(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        boolean z = command.LIZ;
        this.LJI = z;
        if (!z) {
            if (this.LJFF && this.LIZJ == null) {
                this.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
                return;
            }
            Long l = this.LIZLLL;
            if (l != null) {
                this.LJ += SystemClock.elapsedRealtime() - l.longValue();
                this.LIZLLL = null;
                return;
            }
            return;
        }
        this.LIZLLL = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public C1573440qwF(InterfaceC944310aZW interfaceC944310aZW, C146D c146d) {
        this.LIZ = interfaceC944310aZW;
        this.LIZIZ = c146d;
    }
}
