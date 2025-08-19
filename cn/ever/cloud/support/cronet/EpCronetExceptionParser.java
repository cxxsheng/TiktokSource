package cn.ever.cloud.support.cronet;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class EpCronetExceptionParser {
    public static final EpCronetExceptionParser INSTANCE = new EpCronetExceptionParser();

    private final String getMessage(Throwable th) {
        String message = th.getMessage();
        if (message == null || message.length() == 0) {
            String simpleName = th.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
            return simpleName;
        }
        return message;
    }

    private final String getCauseMessage(Exception exc) {
        Throwable cause = exc.getCause();
        if (cause != null) {
            return getMessage(cause);
        }
        String message = exc.getMessage();
        if (message == null || message.length() == 0) {
            message = exc.getClass().getSimpleName();
        }
        Intrinsics.checkNotNullExpressionValue(message, "if (message.isNullOrEmpt…    message\n            }");
        return message;
    }

    private final Integer parseErrorCode(Exception exc) {
        for (CronetErrorCode cronetErrorCode : CronetErrorCode.values()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) INSTANCE.getCauseMessage(exc), (CharSequence) cronetErrorCode.getKeyMessage(), false, 2, (Object) null)) {
                return Integer.valueOf(cronetErrorCode.getCode());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final cn.ever.cloud.utils.error.EpError toEpError(java.lang.Exception r7) {
        /*
            r6 = this;
            java.lang.String r0 = "$this$toEpError"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Integer r0 = r6.parseErrorCode(r7)
            if (r0 == 0) goto L34
            int r1 = r0.intValue()
            cn.ever.cloud.utils.error.ErrorCode$Companion r0 = cn.ever.cloud.utils.error.ErrorCode.Companion
            cn.ever.cloud.utils.error.ErrorCode r5 = r0.findByCode(r1)
            if (r5 == 0) goto L34
        L17:
            boolean r0 = r7 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L37
            cn.ever.cloud.network.error.ServerError r4 = new cn.ever.cloud.network.error.ServerError
            r0 = r7
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r3 = r0.getStatusCode()
            int r2 = r5.getCode()
            java.lang.String r1 = r6.getCauseMessage(r7)
            java.lang.String r0 = r5.getMessage()
            r4.<init>(r3, r2, r1, r0)
            return r4
        L34:
            cn.ever.cloud.utils.error.ErrorCode r5 = cn.ever.cloud.utils.error.ErrorCode.CLIENT_OTHER
            goto L17
        L37:
            boolean r0 = r7 instanceof com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException
            if (r0 == 0) goto L54
            cn.ever.cloud.network.error.ServerError r4 = new cn.ever.cloud.network.error.ServerError
            r0 = r7
            com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException r0 = (com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException) r0
            int r3 = r0.getStatusCode()
            int r2 = r5.getCode()
            java.lang.String r1 = r6.getCauseMessage(r7)
            java.lang.String r0 = r5.getMessage()
            r4.<init>(r3, r2, r1, r0)
            return r4
        L54:
            cn.ever.cloud.utils.error.EpError r4 = new cn.ever.cloud.utils.error.EpError
            int r2 = r5.getCode()
            java.lang.String r1 = r6.getCauseMessage(r7)
            java.lang.String r0 = r5.getMessage()
            r4.<init>(r2, r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.support.cronet.EpCronetExceptionParser.toEpError(java.lang.Exception):cn.ever.cloud.utils.error.EpError");
    }
}
