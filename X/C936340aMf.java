package X;

import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0aMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936340aMf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = new StringBuilder("AdControllerLogger_");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            sb.append(str);
        } else {
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            if (stackTrace.length >= 5) {
                String className = stackTrace[5].getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"."}, false, 0, 6, (Object) null);
                sb.append((String) listSplit$default.get(listSplit$default.size() - 1));
                sb.append("#");
                sb.append(stackTrace[5].getMethodName());
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AdALogHelper.LIZIZ(string, msg);
    }
}
