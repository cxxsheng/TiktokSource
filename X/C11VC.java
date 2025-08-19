package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hume.readapk.HumeSDK;
import com.bytedance.hume.readapk.IApkPathFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import java.util.regex.Matcher;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11VC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11VC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str) {
        if (str != null) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*_(\\d+)_offset_").matcher(str);
                if (matcher.find()) {
                    return matcher.group(1);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com11.acp", "goff1str", "java/lang/Exception", ProfileManager.VERSION);
                C1EWE.LIZIZ(6, "ACPChannelHandler", e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static String LIZIZ(final String str) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getChannel apkPath = ");
        sb.append(str);
        GameCPLogger.LIZ("ACPChannelHandler", StringBuilderCache.release(sb));
        HumeSDK.setApkPathFetcher(new IApkPathFetcher() { // from class: X.11VG
            @Override // com.bytedance.hume.readapk.IApkPathFetcher
            public final String fetchApkPath(Context context) {
                return str;
            }
        });
        String extra = HumeSDK.getExtra(GlobalInfo.getContext());
        if (extra != null) {
            string = StringsKt__StringsKt.trim((CharSequence) extra).toString();
        } else {
            string = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getChannel channel = ");
        sb2.append(string);
        GameCPLogger.LIZ("ACPChannelHandler", StringBuilderCache.release(sb2));
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair LIZ(X.C11RP r18) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11VC.LIZ(X.11RP):android.util.Pair");
    }
}
