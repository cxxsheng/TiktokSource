package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Gw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435710Gw2 {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsJVMKt.startsWith(str, "https://", true) || StringsKt__StringsJVMKt.startsWith(str, "http://", true)) {
            try {
                URL url = new URL(str);
                new StringBuilder();
                str = O.C(url.getProtocol(), "://", url.getHost(), url.getPath());
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.StringExtKt", "toUrlWithoutQuery", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }
}
