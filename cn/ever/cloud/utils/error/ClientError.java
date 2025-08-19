package cn.ever.cloud.utils.error;

import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.MemUtil;
import cn.ever.cloud.utils.monitor.MonitorKit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ClientError extends EpError {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final ClientError networkClientError() {
            ErrorCode errorCode = ErrorCode.CLIENT_NETWORK_CLIENT;
            return new ClientError(errorCode.getCode(), errorCode.getMessage(), errorCode.getMessage());
        }

        public final ClientError noNetwork() {
            ErrorCode errorCode = ErrorCode.CLIENT_NO_NETWORK;
            return new ClientError(errorCode.getCode(), errorCode.getMessage(), errorCode.getMessage());
        }

        public final ClientError internal(String str) {
            ErrorCode errorCode = ErrorCode.CLIENT_OTHER;
            int code = errorCode.getCode();
            if (str == null) {
                str = errorCode.getMessage();
            }
            return new ClientError(code, str, errorCode.getMessage());
        }

        public final ClientError toClientError(ErrorCode toClientError) {
            Intrinsics.checkNotNullParameter(toClientError, "$this$toClientError");
            return new ClientError(toClientError.getCode(), toClientError.getMessage(), toClientError.getMessage());
        }
    }

    @Override // cn.ever.cloud.utils.error.EpError
    public void onSendMonitor() {
        try {
            MemUtil.AllMemInfo allMemInfoPickAllMemInfo = MemUtil.INSTANCE.pickAllMemInfo();
            MonitorKit.INSTANCE.epError("clientError", String.valueOf(getCode()), getDetailMessage(), Float.valueOf(allMemInfoPickAllMemInfo.getJUsedMem()), Float.valueOf(allMemInfoPickAllMemInfo.getJMaxMem()), Float.valueOf(allMemInfoPickAllMemInfo.getJUsedRatio()), Float.valueOf(allMemInfoPickAllMemInfo.getSysUsedMem()), Float.valueOf(allMemInfoPickAllMemInfo.getSysMaxMem()), Float.valueOf(allMemInfoPickAllMemInfo.getSysUsedRatio()), Float.valueOf(allMemInfoPickAllMemInfo.getNativeUsedMem()), Float.valueOf(allMemInfoPickAllMemInfo.getNativeMaxMem()), Float.valueOf(allMemInfoPickAllMemInfo.getNativeUsedRatio()));
        } catch (Exception e) {
            LogHelper.INSTANCE.e("ClientError", String.valueOf(e.getMessage()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientError(ErrorCode errorCode) {
        this(errorCode.getCode(), errorCode.getMessage(), errorCode.getMessage());
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientError(ErrorCode errorCode, String str) {
        this(errorCode.getCode(), str == null ? errorCode.getMessage() : str, errorCode.getMessage());
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientError(int i, String detailMessage, String str) {
        super(i, detailMessage, str);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
    }
}
