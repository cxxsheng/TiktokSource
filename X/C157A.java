package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.157A, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157A {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String str) {
        if (str == null) {
            str = "";
        }
        Lazy lazy = NoticeManager.LIZ;
        NoticeManager.LIZJ().logNoticeCount(str);
    }

    @JvmStatic
    public static final void LIZJ(Exception exc) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get notice/count error\r\n");
        if (exc == null) {
            strRelease = "errorType=UnknownException";
        } else if (exc instanceof ApiServerException) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("errorType=ApiServerException, errorCode=");
            ApiServerException apiServerException = (ApiServerException) exc;
            sb2.append(apiServerException.getErrorCode());
            sb2.append(", errorMsg=");
            sb2.append(apiServerException.getErrorMsg());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("errorType=");
            sb3.append(exc.getClass().getSimpleName());
            sb3.append(", errorMsg=");
            sb3.append(exc.getMessage());
            strRelease = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZ(int i, int i2, String str) {
        String strRelease;
        if (PlatformAbility.LIZIZ.getPerfOpt().LJJI() && i2 == 0) {
            return;
        }
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" from=");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Get Notice Count(");
        sb2.append(i);
        sb2.append('=');
        sb2.append(i2);
        sb2.append(')');
        sb2.append(strRelease);
        LIZIZ(StringBuilderCache.release(sb2));
    }
}
