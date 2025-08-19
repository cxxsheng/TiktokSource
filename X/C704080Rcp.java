package X;

import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704080Rcp {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(String from) {
        Pair pair;
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState, "getExternalStorageState(...)");
            pair = new Pair(Boolean.valueOf(Intrinsics.areEqual("mounted", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)), strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState);
        } catch (Exception e) {
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            CrashlyticsWrapper.logException(e);
            pair = new Pair(Boolean.FALSE, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
        }
        if (!((Boolean) pair.first).booleanValue()) {
            S second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            String str = (String) second;
            CreativeMonitorExperiment.LJII("check_sd_failed", new ALambdaS23S2000000_16(str, from, 16));
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check SD not available: ");
            sb.append(str);
            sb.append(" in the scene of ");
            sb.append(from);
            C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
        }
        F first = pair.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        return ((Boolean) first).booleanValue();
    }
}
