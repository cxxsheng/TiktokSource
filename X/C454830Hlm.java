package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Hlm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454830Hlm {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str, int i) {
        Object objCreateFailure;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(str, "0x", false, 2, null)) {
                        if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(str);
                            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                        } else {
                            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                        }
                    } else {
                        i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringsKt__StringsJVMKt.replace(str, "0x", "#", true));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.ut.col66", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        objCreateFailure = Integer.valueOf(i);
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            CampaignLogger.INSTANCE.e("ColorParseUtils", "Pendant Color Crashed");
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        }
        return ((Number) objCreateFailure).intValue();
    }
}
