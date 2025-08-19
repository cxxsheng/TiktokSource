package X;

import android.database.SQLException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.tencent.wcdb.base.WCDBException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20445214sZ {
    public static LocalizeDbException LIZ(Throwable th) {
        if (th instanceof LocalizeDbException) {
            return (LocalizeDbException) th;
        }
        int iValue = 100001;
        String message = null;
        if (th instanceof WCDBException) {
            WCDBException wCDBException = (WCDBException) th;
            WCDBException.Code code = wCDBException.code;
            if (code != null && code != WCDBException.Code.Unknown) {
                iValue = code.value();
            } else {
                WCDBException.ExtendCode extendCode = wCDBException.extendCode();
                if (extendCode != null) {
                    iValue = extendCode.value();
                }
            }
            String stringForLog = wCDBException.toStringForLog();
            Intrinsics.checkNotNullExpressionValue(stringForLog, "toStringForLog(...)");
            return new LocalizeDbException(stringForLog, iValue);
        }
        if (th instanceof SQLException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SQLException:");
            sb.append(th.getMessage());
            return new LocalizeDbException(StringBuilderCache.release(sb), 100000);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OtherError: ");
        if (th != null) {
            message = th.getMessage();
        }
        sb2.append(message);
        return new LocalizeDbException(StringBuilderCache.release(sb2), 100001);
    }
}
