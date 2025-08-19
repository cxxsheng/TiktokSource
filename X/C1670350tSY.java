package X;

import com.bytedance.android.chainlog.ChainLogFormatter;
import com.bytedance.android.chainlog.ChainLogLevel;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.ies.ugc.aweme.photos.log.config.PhotosChainLogConfig;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670350tSY implements InterfaceC1664450tJ2 {
    public static final C1670350tSY LIZ = new C1670350tSY();

    @Override // X.InterfaceC1664450tJ2
    public final void LIZ(C1670340tSX info) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(info, "info");
        ALog.LogInstance logInstance = (ALog.LogInstance) PhotosALog.LIZ.getValue();
        if (logInstance == null) {
            return;
        }
        Lazy lazy = PhotosChainLogConfig.LIZIZ;
        C1670370tSa c1670370tSa = (C1670370tSa) lazy.getValue();
        if (c1670370tSa.LIZIZ()) {
            List<String> listLIZJ = c1670370tSa.LIZJ();
            if (listLIZJ != null) {
                boolValueOf = Boolean.valueOf(listLIZJ.contains(info.LIZLLL));
            } else {
                boolValueOf = null;
            }
            if (!C0G0D.LIZLLL(boolValueOf)) {
                List<String> listLIZLLL = c1670370tSa.LIZLLL();
                if (listLIZLLL != null && !listLIZLLL.isEmpty() && (!C0G0D.LIZLLL(Boolean.valueOf(c1670370tSa.LIZLLL().contains(info.LIZLLL))))) {
                    return;
                }
                if (info.LIZ == ChainLogLevel.ERROR && ((C1670370tSa) lazy.getValue()).LIZ()) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("chainlog_custom_exception", CommonUtilsKt.LJIIZILJ(TuplesKt.to("message", info.LIZIZ), TuplesKt.to("module", info.LIZLLL), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, String.valueOf(info.LJII)), TuplesKt.to("submsg", info.LJFF), TuplesKt.to("params", info.LJI.LIZ.toString())), "com.bytedance.ies.ugc.aweme.photos.log.PhotosChainLog", "com.bytedance.ies.ugc.aweme.photos.log.PhotosChainLog", "reportErrorLevelLog", "(Lcom/bytedance/android/chainlog/data/ChainLogInfo;)V", "0");
                }
                int i = C1670360tSZ.LIZ[info.LIZ.ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                logInstance.e("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        logInstance.w("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                        return;
                    }
                    logInstance.i("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                    return;
                }
                logInstance.LIZJ("ChainLog-Custom", ChainLogFormatter.LIZ(info));
            }
        }
    }
}
