package Y;

import X.C1771850w6G;
import X.C1795780wir;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import java.text.SimpleDateFormat;
import java.util.concurrent.Callable;

/* loaded from: classes19.dex */
public class ACallableS3S1010000_25 implements Callable {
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

    public static final Object call$0(ACallableS3S1010000_25 aCallableS3S1010000_25) {
        String strLIZJ;
        if (aCallableS3S1010000_25.z1) {
            SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
            strLIZJ = CloseSaveLocalUtils.LIZJ(".mp4");
        } else {
            SimpleDateFormat simpleDateFormat2 = CloseSaveLocalUtils.LIZ;
            strLIZJ = CloseSaveLocalUtils.LIZJ(".jpg");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save async: localFile = ");
        sb.append(aCallableS3S1010000_25.s0);
        sb.append(", descPath = ");
        sb.append(strLIZJ);
        C1771850w6G.LJI("CloseFriends.download", StringBuilderCache.release(sb));
        return C1795780wir.LIZ().LIZJ().saveToSystemAlbumFile(aCallableS3S1010000_25.s0, strLIZJ, aCallableS3S1010000_25.z1);
    }

    public static final Object call$1(ACallableS3S1010000_25 aCallableS3S1010000_25) {
        if (aCallableS3S1010000_25.z1) {
            String strLIZIZ = CloseUtils.LIZIZ(".mp4");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save video: localFile = ");
            sb.append(aCallableS3S1010000_25.s0);
            sb.append(", descPath = ");
            sb.append(strLIZIZ);
            C1771850w6G.LJI("CloseFriends.download", StringBuilderCache.release(sb));
            return C1795780wir.LIZ().LIZJ().saveToSystemAlbumFile(aCallableS3S1010000_25.s0, strLIZIZ, aCallableS3S1010000_25.z1);
        }
        String strLIZIZ2 = CloseUtils.LIZIZ(".png");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("save photo: localFile = ");
        sb2.append(aCallableS3S1010000_25.s0);
        sb2.append(", descPath = ");
        sb2.append(strLIZIZ2);
        C1771850w6G.LJI("CloseFriends.download", StringBuilderCache.release(sb2));
        return C1795780wir.LIZ().LIZJ().saveToSystemAlbumFile(aCallableS3S1010000_25.s0, strLIZIZ2, aCallableS3S1010000_25.z1);
    }

    public ACallableS3S1010000_25(boolean z, String str, int i) {
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }
}
