package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/* renamed from: X.1A5I, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A5I {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public List<String> LIZJ;
    public List<String> LIZLLL;
    public List<Pattern> LJ;
    public Set<Integer> LJFF;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public volatile long LJIIJ = SystemClock.uptimeMillis();
    public volatile int LJIIIZ = 0;
    public int LJII = UserPublishActiveness.INVALID_VALUE;
    public int LJI = 0;
    public volatile boolean LJIIJJI = false;
    public final String LJIIIIZZ = UUID.randomUUID().toString();
    public boolean LJIILIIL = false;
    public int LJIIL = ReportExperiment.REPORT_RANDOM_MAX;
    public boolean LJIILJJIL = true;
    public String LJIILL = null;

    public C1A5I(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
