package Y;

import X.C212748187j;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;

/* loaded from: classes5.dex */
public class ACallableS1S2000000_12 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S2000000_12 aCallableS1S2000000_12) {
        return Api.LJFF(aCallableS1S2000000_12.s0, 4194304, aCallableS1S2000000_12.s1, AvatarUri.class, "data", null);
    }

    public static final Object call$1(ACallableS1S2000000_12 aCallableS1S2000000_12) {
        FileUtils.LJFF(aCallableS1S2000000_12.s0, aCallableS1S2000000_12.s1);
        return null;
    }

    public static final Object call$3(ACallableS1S2000000_12 aCallableS1S2000000_12) {
        UGFileUtilsKt.copyFile(FrescoHelper.getImageFilePath(aCallableS1S2000000_12.s0), aCallableS1S2000000_12.s1, UGPermissionsCert.LIZ.getProviderQrcodeCert());
        return null;
    }

    public static final Object call$2(ACallableS1S2000000_12 aCallableS1S2000000_12) throws Throwable {
        try {
            C212748187j.LIZ(new File(aCallableS1S2000000_12.s0), new File(aCallableS1S2000000_12.s1));
            return null;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.loc1.loc13", "lam7uselocvid6", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Task.forError(e);
            return null;
        }
    }

    public ACallableS1S2000000_12(String str, String str2, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 1:
            case 3:
                this.s0 = str;
                this.s1 = str2;
                break;
            case 2:
            default:
                this.s0 = str;
                this.s1 = str2;
                break;
        }
    }
}
