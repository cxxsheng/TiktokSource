package com.bytedance.android.gamecp.business.download.pause;

import X.C11S5;
import X.C11S6;
import X.C11S9;
import X.C11SF;
import X.C1478570oTE;
import X.C1921320zzL;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C826890WPc;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloadPauseManager {
    public static long LIZJ;
    public static final TokenCert LIZ = TokenCert.Companion.with("bpea-live_game_download_network");
    public static String LIZIZ = "";
    public static String LIZLLL = "";

    public static void LIZJ() {
        C1478570oTE.LIZ().LIZJ(C11S5.class).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(91), 20));
    }

    public static void LIZLLL(Context context, C19545211Sd c19545211Sd) {
        String str;
        if (context != null && c19545211Sd != null) {
            C11S9 value = C11S6.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowDownloadPauseDialog() GAMECP_DOWNLOAD_PAUSE_ABTEST.value=");
            C1921320zzL c1921320zzL = C1921320zzL.LIZ;
            sb.append(c1921320zzL.getValue());
            GameCPLogger.LIZIZ("download_pause_dialog", StringBuilderCache.release(sb));
            Integer value2 = c1921320zzL.getValue();
            if (value2 != null && value2.intValue() == 0) {
                return;
            }
            if ((Intrinsics.areEqual(c19545211Sd.LJFF, "promote_detail") || Intrinsics.areEqual(c19545211Sd.LJFF, "game_ad")) && value.LIZIZ() < 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryShowDownloadPauseDialog() downloadInfo.page=");
                sb2.append(c19545211Sd.LJFF);
                sb2.append("config.downloadPauseABTest=");
                sb2.append(value.LIZIZ());
                sb2.append(", return");
                GameCPLogger.LIZIZ("download_pause_dialog", StringBuilderCache.release(sb2));
                C19540711Qk.LIZ.LIZ(context, c19545211Sd);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryShowDownloadPauseDialog from page=");
            sb3.append(c19545211Sd.LJFF);
            sb3.append(",hit =");
            sb3.append(value.LIZIZ());
            GameCPLogger.LIZJ("download_pause_dialog", StringBuilderCache.release(sb3));
            String str2 = c19545211Sd.LJFF;
            List<String> listLIZIZ = C11SF.LIZ.getValue().LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("isSupportPauseDialog() page=");
            sb4.append(str2);
            sb4.append(" pageList=");
            sb4.append(listLIZIZ);
            GameCPLogger.LIZIZ("download_pause_dialog", StringBuilderCache.release(sb4));
            if (str2 != null && str2.length() != 0 && listLIZIZ != null && listLIZIZ.contains(str2)) {
                if (NetworkUtils.LIZLLL(context, LIZ)) {
                    LIZ(context, 1, c19545211Sd);
                    return;
                } else {
                    if (!NetworkUtils.LJFF(context)) {
                        return;
                    }
                    LIZ(context, 2, c19545211Sd);
                    return;
                }
            }
            C19540711Qk.LIZ.LIZ(context, c19545211Sd);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("tryShowDownloadPauseDialog from page=");
        Integer numValueOf = null;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJFF;
        } else {
            str = null;
        }
        sb5.append(str);
        sb5.append(",status=");
        if (c19545211Sd != null) {
            numValueOf = Integer.valueOf(c19545211Sd.LJJZZIII);
        }
        sb5.append(numValueOf);
        GameCPLogger.LIZIZ("download_pause_dialog", StringBuilderCache.release(sb5));
        C19540711Qk.LIZ.LIZ(context, c19545211Sd);
    }

    public static void LIZ(Context context, int i, C19545211Sd c19545211Sd) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gamecp.key.DOWNLOAD_PAUSE_DIALOG_SHOW_");
        sb.append(c19545211Sd.LJJLIIIJLLLLLLLZ);
        String strRelease = StringBuilderCache.release(sb);
        C11S9 value = C11S6.LIZ.getValue();
        boolean z2 = false;
        if (HostProxy.getHostService().getHostContext().isLocalTest() && value.LJI()) {
            z = true;
        } else {
            z = false;
        }
        int i2 = C826890WPc.LIZIZ().getInt(strRelease, 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doShowDownloadPauseDialog should show dialog = ");
        if (i2 == 0) {
            z2 = true;
        }
        sb2.append(z2);
        sb2.append(",type =");
        sb2.append(i);
        GameCPLogger.LIZJ("download_pause_dialog", StringBuilderCache.release(sb2));
        if (i2 != 0 && !z) {
            C19540711Qk.LIZ.LIZ(context, c19545211Sd);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DownloadPauseDialog(context, i, c19545211Sd));
            C826890WPc.LIZ().putInt(strRelease, 1).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.Long r15, com.bytedance.android.gamecp.base.core.service.depend.ProgressData r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager.LIZIZ(java.lang.Long, com.bytedance.android.gamecp.base.core.service.depend.ProgressData, boolean):java.lang.String");
    }
}
