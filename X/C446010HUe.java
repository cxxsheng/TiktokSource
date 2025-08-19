package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446010HUe {
    public static final LruCache<String, Pattern> LIZ = new LruCache<>(100);

    public static boolean LIZ(String str, String reg) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(reg, "reg");
        try {
            LruCache<String, Pattern> lruCache = LIZ;
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = lruCache.get(reg);
            if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile == null) {
                patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(reg);
                lruCache.put(reg, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
            objCreateFailure = Boolean.valueOf(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str).find());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.RegUtils", "matchReg", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
