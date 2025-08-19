package Y;

import O.O;
import X.C559630LqQ;
import android.graphics.Bitmap;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.utils.ImageSaveHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class ACallableS3S2100000_13 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS3S2100000_13 aCallableS3S2100000_13) {
        try {
            return Boolean.valueOf(ImageSaveHelper.LIZLLL((Bitmap) aCallableS3S2100000_13.l2, aCallableS3S2100000_13.s0, aCallableS3S2100000_13.s1, null));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ImageSaveHelper$1", "lambda$onResult$2", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("ImageSaveHelper", O.C("saveBitmapToGallery false t = ", Log.getStackTraceString(th)));
            C559630LqQ.LIZLLL(th, false);
            return Boolean.FALSE;
        }
    }

    public static final Object call$1(ACallableS3S2100000_13 aCallableS3S2100000_13) {
        try {
            return Boolean.valueOf(ImageSaveHelper.LJII((Boolean) aCallableS3S2100000_13.l2, aCallableS3S2100000_13.s0, aCallableS3S2100000_13.s1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ImageSaveHelper$1", "lambda$onResult$0", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("ImageSaveHelper", O.C("saveImageToGallery false t = ", Log.getStackTraceString(th)));
            C559630LqQ.LIZLLL(th, false);
            return Boolean.FALSE;
        }
    }

    public ACallableS3S2100000_13(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
