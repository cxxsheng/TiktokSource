package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki.ability.method.net.RequestMethodType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564120qhD {
    @JvmStatic
    public static RequestMethodType LIZ(String str) {
        if (str != null) {
            try {
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "Locale.ROOT");
                String upperCase = str.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                return RequestMethodType.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.lok.abi.met.ne.RequestMethodType$Companion", "getRequestTypeByName", "java/lang/Exception", ProfileManager.VERSION);
                return RequestMethodType.UNSUPPORTED;
            }
        }
        return RequestMethodType.UNSUPPORTED;
    }
}
