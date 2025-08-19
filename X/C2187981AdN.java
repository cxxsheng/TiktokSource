package X;

import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187981AdN {
    public static String LIZ(LunaBaseResponse lunaBaseResponse) {
        String logId;
        Intrinsics.checkNotNullParameter(lunaBaseResponse, "<this>");
        StatusInfo statusInfo = lunaBaseResponse.getStatusInfo();
        if (statusInfo == null || (logId = statusInfo.getLogId()) == null) {
            return "";
        }
        return logId;
    }
}
