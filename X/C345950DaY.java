package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345950DaY {
    public static final String LIZJ(String str) {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "\n", "", false, 4, (Object) null), "\r", "", false, 4, (Object) null), " ", "", false, 4, (Object) null);
        if (strReplace$default != null) {
            return StringsKt__StringsKt.trim((CharSequence) strReplace$default).toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    public static final <K, V> String LIZIZ(Map<K, ? extends V> map) {
        String strRelease = "";
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            if (strRelease.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                strRelease = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(LIZ(entry.getValue()));
            strRelease = StringBuilderCache.release(sb2);
        }
        return LIZJ(strRelease);
    }

    public static final <T> String LIZ(T t2) throws UnsupportedEncodingException {
        boolean z;
        if (t2 instanceof List) {
            String strRelease = "";
            for (T t3 : (List) t2) {
                if (strRelease.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(LIZ(t3));
                strRelease = StringBuilderCache.release(sb2);
            }
            return LIZJ(strRelease);
        }
        String strLIZJ = LIZJ(String.valueOf(t2));
        try {
            String strDecode = URLDecoder.decode(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strLIZJ, "%(?![0-9a-fA-F]{2})", "%25", false, 4, (Object) null), "\\+", "%2B", false, 4, (Object) null), "UTF-8");
            Intrinsics.checkExpressionValueIsNotNull(strDecode, "URLDecoder.decode(safeContent, \"UTF-8\")");
            strLIZJ = strDecode;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.v2.UtilsKt", "contentString", "java/lang/Exception", ProfileManager.VERSION);
        }
        return LIZJ(strLIZJ);
    }
}
