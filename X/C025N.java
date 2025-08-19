package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.025N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025N {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("/(data|user|local_file)/.+?/([^\\/]+?)/\\d{5}\\d+/res/([^?]+)");

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String str) {
        String str2;
        String strGroup;
        String strGroup2;
        String fullUrl = str;
        Intrinsics.checkNotNullParameter(fullUrl, "fullUrl");
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(fullUrl, "http", false, 2, null)) {
                fullUrl = CollectionsKt___CollectionsKt.first((List<? extends String>) StringsKt__StringsKt.split$default((CharSequence) fullUrl, new String[]{"?"}, false, 0, 6, (Object) null));
            } else {
                boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(fullUrl, "/data", false, 2, null);
                fullUrl = fullUrl;
                if (zStartsWith$default) {
                    Matcher matcher = LIZ.matcher(fullUrl);
                    if (matcher.find()) {
                        strGroup = matcher.group(2);
                        Intrinsics.checkNotNullExpressionValue(strGroup, "matcher.group(2)");
                        strGroup2 = matcher.group(3);
                        Intrinsics.checkNotNullExpressionValue(strGroup2, "matcher.group(3)");
                    } else {
                        strGroup = "";
                        strGroup2 = "";
                    }
                    fullUrl = fullUrl;
                    if (!StringsKt__StringsKt.isBlank(strGroup)) {
                        fullUrl = fullUrl;
                        if (!StringsKt__StringsKt.isBlank(strGroup2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("lynxview://");
                            sb.append(strGroup);
                            sb.append('/');
                            sb.append(strGroup2);
                            fullUrl = StringBuilderCache.release(sb);
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            str2 = fullUrl;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.url2", "gforur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            str2 = fullUrl;
        }
        return str2;
    }
}
