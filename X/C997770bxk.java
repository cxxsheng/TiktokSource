package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997770bxk {
    public static final String LIZLLL(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return str;
        }
        return (String) listSplit$default.get(1);
    }

    public static final C993780brJ LIZIZ(Exception exc) {
        String message;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        String strLJFF = C547560LSt.LJFF(message);
        if (strLJFF.length() == 0) {
            return new C993780brJ("", "");
        }
        return new C993780brJ(LIZ("(ERR_(([A-Z]+_)+)[A-Z]+){1}", strLJFF, true), LIZLLL(LIZ("(\"net_error\":(-)?\\d+){1}", strLJFF, false)));
    }

    public static final C993780brJ LIZJ(Throwable th) {
        String message;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        String strLJFF = C547560LSt.LJFF(message);
        if (strLJFF.length() == 0) {
            return new C993780brJ("", "");
        }
        return new C993780brJ(LIZ("(ERR_(([A-Z]+_)+)[A-Z]+){1}", strLJFF, true), LIZLLL(LIZ("(\"net_error\":(-)?\\d+){1}", strLJFF, false)));
    }

    public static final String LIZ(String str, String str2, boolean z) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str).matcher(str2);
            if (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                return strGroup;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ut.exc15", "mat", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (z) {
            if (str2.length() > 100) {
                String strSubstring = str2.substring(0, 101);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return str2;
        }
        return "";
    }
}
