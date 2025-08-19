package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14KB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KB {
    @JvmStatic
    public static final String LIZ(String str, String str2) {
        if (str != null && str.length() != 0) {
            return str;
        }
        if (str2 != null && str2.length() != 0) {
            return str2;
        }
        return "";
    }

    @JvmStatic
    public static final String LIZJ(Aweme aweme, Integer num) {
        if (aweme == null) {
            return "";
        }
        String requestId = aweme.getRequestId();
        if (num != null) {
            String strLIZIZ = RequestIdService.LJ().LIZIZ(num.intValue(), aweme);
            if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ)) {
                requestId = strLIZIZ;
            }
        }
        String strLJFF = C1972707hK.LIZ.LJFF(requestId);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getLogPbString(...)");
        return strLJFF;
    }

    @JvmStatic
    public static final String LIZIZ(Integer num, String str) {
        boolean z;
        String str2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || num == null) {
            return "";
        }
        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(num);
        C412050Fyy c412050FyyLIZLLL = iRequestIdServiceLJ.LIZLLL(StringBuilderCache.release(sb));
        if (c412050FyyLIZLLL == null || (str2 = c412050FyyLIZLLL.LIZ) == null || str2.length() == 0) {
            return "";
        }
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(str2);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAwemeLogPb(...)");
        return strLIZIZ;
    }
}
