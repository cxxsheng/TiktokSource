package X;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0I8K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8K {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZIZ(WebView webView) {
        String userAgentString;
        Object objCreateFailure;
        WebSettings settings;
        Intrinsics.areEqual(((Handler) ThreadUtil.LJ.getValue()).getLooper(), Looper.myLooper());
        if (webView != null && (settings = webView.getSettings()) != null) {
            userAgentString = settings.getUserAgentString();
        } else {
            userAgentString = null;
        }
        if (userAgentString == null) {
            return -1;
        }
        try {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = userAgentString.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            objCreateFailure = Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfter$default(lowerCase, "chrome/", (String) null, 2, (Object) null), ".", (String) null, 2, (Object) null)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.web56", "getChromeVersion", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        return ((Number) objCreateFailure).intValue();
    }

    @JvmStatic
    public static final void LIZ(String str, StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (str == null) {
            return;
        }
        builder.append("(\"");
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\r') {
                if (cCharAt != '\"') {
                    if (cCharAt != '\'') {
                        if (cCharAt != '\\') {
                            switch (cCharAt) {
                                case '\b':
                                    builder.append("\\b");
                                    break;
                                case '\t':
                                    builder.append("\\t");
                                    break;
                                case '\n':
                                    builder.append("\\n");
                                    break;
                                default:
                                    builder.append(cCharAt);
                                    break;
                            }
                        } else {
                            builder.append("\\\\");
                        }
                    } else {
                        builder.append("\\'");
                    }
                } else {
                    builder.append("\\\"");
                }
            } else {
                builder.append("\\r");
            }
        }
        builder.append("\")");
    }
}
