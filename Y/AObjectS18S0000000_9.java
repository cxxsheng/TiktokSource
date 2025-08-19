package Y;

import X.C1339120kqJ;
import X.C1621630sBy;
import X.C2268221DjV;
import android.app.Application;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class AObjectS18S0000000_9 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public AObjectS18S0000000_9(int i) {
        this.$t = i;
    }

    public static final Object invoke$3(AObjectS18S0000000_9 aObjectS18S0000000_9) {
        return Integer.valueOf(C1621630sBy.LIZJ(58.0f));
    }

    public static final Object invoke$4(AObjectS18S0000000_9 aObjectS18S0000000_9) {
        return Integer.valueOf(C1621630sBy.LIZJ(58.0f));
    }

    public static final Object invoke$5(AObjectS18S0000000_9 aObjectS18S0000000_9) {
        return Integer.valueOf(C1621630sBy.LIZJ(58.0f));
    }

    public static final Object invoke$1(AObjectS18S0000000_9 aObjectS18S0000000_9) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy_camera ");
        sb.append(Log.getStackTraceString(new Throwable()));
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        return null;
    }

    public static final Object invoke$2(AObjectS18S0000000_9 aObjectS18S0000000_9) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy_camera ");
        sb.append(Log.getStackTraceString(new Throwable()));
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        return null;
    }

    public static final Object invoke$0(AObjectS18S0000000_9 aObjectS18S0000000_9) {
        StringBuilder sb = StringBuilderCache.get();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationLIZIZ, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            FileUtils.ensureDirExists(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZIZ);
        }
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append("/aweme/");
        return StringBuilderCache.release(sb);
    }
}
