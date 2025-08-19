package Y;

import X.C0SH1;
import X.C20437514rK;
import X.C964080b5P;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cache.LocalImageCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ACallableS4S1000000_12 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS4S1000000_12 aCallableS4S1000000_12) {
        LocalImageCache.LJIIIIZZ.LJIJ(aCallableS4S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS4S1000000_12 aCallableS4S1000000_12) {
        LocalVideoPlayerManager.LIZLLL().notifyUserClearCache(aCallableS4S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS4S1000000_12 aCallableS4S1000000_12) {
        return Boolean.valueOf(FileHelper.LJIJJ(aCallableS4S1000000_12.s0));
    }

    public static final Object call$4(ACallableS4S1000000_12 aCallableS4S1000000_12) {
        TextUtils.isEmpty(aCallableS4S1000000_12.s0);
        String str = aCallableS4S1000000_12.s0;
        Intrinsics.checkNotNull(str);
        return C0SH1.LIZIZ(str);
    }

    public static final Object call$0(ACallableS4S1000000_12 aCallableS4S1000000_12) {
        boolean z;
        String strLJFF;
        Integer numLJ;
        try {
            C964080b5P c964080b5P = (C964080b5P) C20437514rK.LIZ(C964080b5P.class, aCallableS4S1000000_12.s0);
            if (c964080b5P != null && (numLJ = c964080b5P.LJ()) != null && numLJ.intValue() == 5) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                StringBuilder sb = new StringBuilder("toast is ");
                if (c964080b5P == null) {
                    strLJFF = null;
                } else {
                    strLJFF = c964080b5P.LJFF();
                }
                sb.append(strLJFF);
                sb.append(' ');
                IMLog.i(sb.toString());
                if (c964080b5P != null) {
                    String strLJFF2 = c964080b5P.LJFF();
                    if (strLJFF2 != null) {
                        return strLJFF2;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.vie1.UserLabelInfoViewModel$getLabelInfo2Title$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("the exception info is " + e);
        }
        return "";
    }

    public ACallableS4S1000000_12(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
