package X;

import Y.ARunnableS41S0201000_27;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* renamed from: X.0j9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274320j9n {
    public final AssetManager LIZ;
    public final Executor LIZIZ;
    public final InterfaceC1274350j9q LIZJ;
    public final byte[] LIZLLL;
    public final File LJ;
    public final String LJFF;
    public boolean LJI;
    public C1274370j9s[] LJII;
    public byte[] LJIIIIZZ;

    public final void LIZIZ(int i, Object obj) {
        this.LIZIZ.execute(new ARunnableS41S0201000_27(this, i, obj, 1));
    }

    public final InputStream LIZ(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.profileinstall.pr.DeviceProfileWriter", "openStreamFromAssets", "java/io/FileNotFoundException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.LIZJ.LIZIZ();
                return null;
            }
            return null;
        }
    }

    public C1274320j9n(AssetManager assetManager, Executor executor, C1274330j9o c1274330j9o, String str, File file) {
        byte[] bArr;
        this.LIZ = assetManager;
        this.LIZIZ = executor;
        this.LIZJ = c1274330j9o;
        this.LJFF = str;
        this.LJ = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            bArr = null;
        } else if (i >= 31) {
            bArr = C1274340j9p.LIZ;
        } else {
            switch (i) {
                case 24:
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    bArr = C1274340j9p.LJ;
                    break;
                case 26:
                    bArr = C1274340j9p.LIZLLL;
                    break;
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    bArr = C1274340j9p.LIZJ;
                    break;
                default:
                    bArr = C1274340j9p.LIZIZ;
                    break;
            }
        }
        this.LIZLLL = bArr;
    }
}
