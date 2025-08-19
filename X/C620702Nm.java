package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.02Nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C620702Nm {
    public static final C620702Nm LIZ = new C620702Nm();

    public static boolean LIZ(String content, String pattern) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(pattern).matcher(content).find();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.aut.ut.ver24", "isPatternMatch$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(String remoteUrl, List safeUrls) {
        String str;
        Intrinsics.checkNotNullParameter(safeUrls, "safeUrls");
        Intrinsics.checkNotNullParameter(remoteUrl, "remoteUrl");
        try {
            String strDecode = URLDecoder.decode(remoteUrl, Charsets.UTF_8.name());
            Result.m1866constructorimpl(strDecode);
            str = strDecode;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.aut.ut.ver24", "verifyUrl$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            str = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(str) == null) {
            remoteUrl = str;
        }
        String url = remoteUrl;
        if ((safeUrls instanceof Collection) && safeUrls.isEmpty()) {
            return false;
        }
        Iterator it = safeUrls.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            C620702Nm c620702Nm = LIZ;
            Intrinsics.checkNotNullExpressionValue(url, "url");
            c620702Nm.getClass();
            if (LIZ(url, str2)) {
                return true;
            }
        }
        return false;
    }
}
