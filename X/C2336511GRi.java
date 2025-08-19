package X;

import android.system.ErrnoException;
import android.system.Os;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.1GRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2336511GRi {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;

    public C2336511GRi(int i) throws ErrnoException {
        this.LIZ = i;
        File file = new File("/proc", Integer.toString(i));
        try {
            Os.stat(file.toString());
        } catch (ErrnoException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.col.ProcessCpuTracer$Stats", "getUid", "android/system/ErrnoException", ProfileManager.VERSION);
        }
        this.LIZIZ = new File(file, "stat").toString();
    }
}
