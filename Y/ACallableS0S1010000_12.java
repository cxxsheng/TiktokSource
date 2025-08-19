package Y;

import X.C1267310iyU;
import android.net.Uri;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes5.dex */
public class ACallableS0S1010000_12 implements Callable {
    public final int $t;
    public String s0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1010000_12 aCallableS0S1010000_12) {
        Uri uriLIZJ;
        File file = new File(aCallableS0S1010000_12.s0);
        if (aCallableS0S1010000_12.z1) {
            uriLIZJ = BdMediaFileSystem.createImageUri(AppContextManager.INSTANCE.getApplicationContext(), file.getName());
        } else {
            uriLIZJ = BdMediaFileSystem.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), file.getName());
        }
        if (uriLIZJ == null) {
            return null;
        }
        String str = aCallableS0S1010000_12.s0;
        try {
            BdFileSystem.LJFF(new C1267310iyU(str), AppContextManager.INSTANCE.getApplicationContext().getContentResolver().openOutputStream(uriLIZJ));
            Result.m1866constructorimpl(Boolean.valueOf(FileHelper.LJIJJ(str)));
            return uriLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fe.met.DownloadFileMethod$copyFileToGallery$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uriLIZJ;
        }
    }

    public static final Object call$1(ACallableS0S1010000_12 aCallableS0S1010000_12) {
        Uri uriLIZJ;
        File file = new File(aCallableS0S1010000_12.s0);
        if (aCallableS0S1010000_12.z1) {
            uriLIZJ = BdMediaFileSystem.createImageUri(AppContextManager.INSTANCE.getApplicationContext(), file.getName());
        } else {
            uriLIZJ = BdMediaFileSystem.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), file.getName());
        }
        if (uriLIZJ == null) {
            return null;
        }
        String str = aCallableS0S1010000_12.s0;
        try {
            BdFileSystem.LJFF(new C1267310iyU(str), AppContextManager.INSTANCE.getApplicationContext().getContentResolver().openOutputStream(uriLIZJ));
            Result.m1866constructorimpl(Boolean.valueOf(FileHelper.LJIJJ(str)));
            return uriLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fe.met.DownloadFileMethodV3$copyFileToGallery$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uriLIZJ;
        }
    }

    public ACallableS0S1010000_12(String str, boolean z, int i) {
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
