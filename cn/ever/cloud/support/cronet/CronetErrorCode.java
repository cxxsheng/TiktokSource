package cn.ever.cloud.support.cronet;

import cn.ever.cloud.utils.error.ErrorCode;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'TTNET_APP_TIMED_OUT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes6.dex */
public final class CronetErrorCode {
    public static final /* synthetic */ CronetErrorCode[] $VALUES;
    public static final CronetErrorCode ADDRESS_UNREACHABLE;
    public static final CronetErrorCode BAD_GATEWAY;
    public static final CronetErrorCode BAD_REQUEST;
    public static final CronetErrorCode CERT_AUTHORITY_INVALID;
    public static final CronetErrorCode CERT_COMMON_NAME_INVALID;
    public static final CronetErrorCode CONNECTION_ABORTED;
    public static final CronetErrorCode CONNECTION_CLOSED;
    public static final CronetErrorCode CONNECTION_REFUSED;
    public static final CronetErrorCode CONNECTION_RESET;
    public static final CronetErrorCode CONNECTION_TIMED_OUT;
    public static final CronetErrorCode ERR_TIMED_OUT;
    public static final CronetErrorCode FORBIDDEN;
    public static final CronetErrorCode GATEWAY_TIMEOUT;
    public static final CronetErrorCode INTERNAL_SERVER_ERROR;
    public static final CronetErrorCode NAME_NOT_RESOLVED;
    public static final CronetErrorCode NETWORK_CHANGED;
    public static final CronetErrorCode NETWORK_NOT_AVAILABLE_1;
    public static final CronetErrorCode NETWORK_NOT_AVAILABLE_2;
    public static final CronetErrorCode SERVICE_UNAVAILABLE;
    public static final CronetErrorCode SOCKET_NOT_CONNECTED;
    public static final CronetErrorCode SOCKET_TIMEOUT_EXCEPTION;
    public static final CronetErrorCode TTNET_APP_TIMED_OUT;
    public static final CronetErrorCode TTNET_APP_UPLOAD_EXCEPTION;
    public final int code;
    public final String keyMessage;

    public static CronetErrorCode valueOf(String str) {
        return (CronetErrorCode) Enum.valueOf(CronetErrorCode.class, str);
    }

    public static CronetErrorCode[] values() {
        return (CronetErrorCode[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    public final String getKeyMessage() {
        return this.keyMessage;
    }

    static {
        ErrorCode errorCode = ErrorCode.CLIENT_TIMEOUT;
        CronetErrorCode cronetErrorCode = new CronetErrorCode("TTNET_APP_TIMED_OUT", 0, errorCode.getCode(), "ERR_TTNET_APP_TIMED_OUT");
        TTNET_APP_TIMED_OUT = cronetErrorCode;
        CronetErrorCode cronetErrorCode2 = new CronetErrorCode("CONNECTION_RESET", 1, ErrorCode.CLIENT_CONNECTION_RESET.getCode(), "ERR_CONNECTION_RESET");
        CONNECTION_RESET = cronetErrorCode2;
        CronetErrorCode cronetErrorCode3 = new CronetErrorCode("INTERNAL_SERVER_ERROR", 2, ErrorCode.CLIENT_INTERNAL_SERVER_ERROR.getCode(), "Internal Server Error");
        INTERNAL_SERVER_ERROR = cronetErrorCode3;
        ErrorCode errorCode2 = ErrorCode.CLIENT_NETWORK_NOT_AVAILABLE;
        CronetErrorCode cronetErrorCode4 = new CronetErrorCode("NETWORK_NOT_AVAILABLE_1", 3, errorCode2.getCode(), "NetworkNotAvailabe");
        NETWORK_NOT_AVAILABLE_1 = cronetErrorCode4;
        CronetErrorCode cronetErrorCode5 = new CronetErrorCode("NETWORK_NOT_AVAILABLE_2", 4, errorCode2.getCode(), "network not available");
        NETWORK_NOT_AVAILABLE_2 = cronetErrorCode5;
        CronetErrorCode cronetErrorCode6 = new CronetErrorCode("TTNET_APP_UPLOAD_EXCEPTION", 5, ErrorCode.CLIENT_TTNET_APP_UPLOAD_EXCEPTION.getCode(), "ERR_TTNET_APP_UPLOAD_EXCEPTION");
        TTNET_APP_UPLOAD_EXCEPTION = cronetErrorCode6;
        CronetErrorCode cronetErrorCode7 = new CronetErrorCode("BAD_GATEWAY", 6, ErrorCode.CLIENT_BAD_GATEWAY.getCode(), "Bad Gateway");
        BAD_GATEWAY = cronetErrorCode7;
        CronetErrorCode cronetErrorCode8 = new CronetErrorCode("NETWORK_CHANGED", 7, ErrorCode.CLIENT_NETWORK_CHANGED.getCode(), "ERR_NETWORK_CHANGED");
        NETWORK_CHANGED = cronetErrorCode8;
        CronetErrorCode cronetErrorCode9 = new CronetErrorCode("NAME_NOT_RESOLVED", 8, ErrorCode.CLIENT_NAME_NOT_RESOLVED.getCode(), "ERR_NAME_NOT_RESOLVED");
        NAME_NOT_RESOLVED = cronetErrorCode9;
        CronetErrorCode cronetErrorCode10 = new CronetErrorCode("CONNECTION_ABORTED", 9, ErrorCode.CLIENT_CONNECTION_ABORTED.getCode(), "ERR_CONNECTION_ABORTED");
        CONNECTION_ABORTED = cronetErrorCode10;
        CronetErrorCode cronetErrorCode11 = new CronetErrorCode("CONNECTION_REFUSED", 10, ErrorCode.CLIENT_CONNECTION_REFUSED.getCode(), "ERR_CONNECTION_REFUSED");
        CONNECTION_REFUSED = cronetErrorCode11;
        CronetErrorCode cronetErrorCode12 = new CronetErrorCode("CONNECTION_TIMED_OUT", 11, errorCode.getCode(), "ERR_CONNECTION_TIMED_OUT");
        CONNECTION_TIMED_OUT = cronetErrorCode12;
        CronetErrorCode cronetErrorCode13 = new CronetErrorCode("SOCKET_TIMEOUT_EXCEPTION", 12, errorCode.getCode(), "SocketTimeoutException");
        SOCKET_TIMEOUT_EXCEPTION = cronetErrorCode13;
        CronetErrorCode cronetErrorCode14 = new CronetErrorCode("ERR_TIMED_OUT", 13, errorCode.getCode(), "ERR_TIMED_OUT");
        ERR_TIMED_OUT = cronetErrorCode14;
        CronetErrorCode cronetErrorCode15 = new CronetErrorCode("CONNECTION_CLOSED", 14, ErrorCode.CLIENT_CONNECTION_CLOSED.getCode(), "ERR_CONNECTION_CLOSED");
        CONNECTION_CLOSED = cronetErrorCode15;
        CronetErrorCode cronetErrorCode16 = new CronetErrorCode("ADDRESS_UNREACHABLE", 15, ErrorCode.CLIENT_ADDRESS_UNREACHABLE.getCode(), "ERR_ADDRESS_UNREACHABLE");
        ADDRESS_UNREACHABLE = cronetErrorCode16;
        CronetErrorCode cronetErrorCode17 = new CronetErrorCode("SOCKET_NOT_CONNECTED", 16, ErrorCode.CLIENT_SOCKET_NOT_CONNECTED.getCode(), "ERR_SOCKET_NOT_CONNECTED");
        SOCKET_NOT_CONNECTED = cronetErrorCode17;
        CronetErrorCode cronetErrorCode18 = new CronetErrorCode("BAD_REQUEST", 17, ErrorCode.CLIENT_BAD_REQUEST.getCode(), "Bad Request");
        BAD_REQUEST = cronetErrorCode18;
        CronetErrorCode cronetErrorCode19 = new CronetErrorCode("FORBIDDEN", 18, ErrorCode.CLIENT_FORBIDDEN.getCode(), "Forbidden");
        FORBIDDEN = cronetErrorCode19;
        CronetErrorCode cronetErrorCode20 = new CronetErrorCode("GATEWAY_TIMEOUT", 19, ErrorCode.CLIENT_GATEWAY_TIMEOUT.getCode(), "Gateway Time-out");
        GATEWAY_TIMEOUT = cronetErrorCode20;
        CronetErrorCode cronetErrorCode21 = new CronetErrorCode("SERVICE_UNAVAILABLE", 20, ErrorCode.CLIENT_SERVICE_UNAVAILABLE.getCode(), "Service Temporarily Unavailable");
        SERVICE_UNAVAILABLE = cronetErrorCode21;
        CronetErrorCode cronetErrorCode22 = new CronetErrorCode("CERT_AUTHORITY_INVALID", 21, ErrorCode.CLIENT_CERT_AUTHORITY_INVALID.getCode(), "ERR_CERT_AUTHORITY_INVALID");
        CERT_AUTHORITY_INVALID = cronetErrorCode22;
        CronetErrorCode cronetErrorCode23 = new CronetErrorCode("CERT_COMMON_NAME_INVALID", 22, ErrorCode.CLIENT_CERT_COMMON_NAME_INVALID.getCode(), "ERR_CERT_COMMON_NAME_INVALID");
        CERT_COMMON_NAME_INVALID = cronetErrorCode23;
        $VALUES = new CronetErrorCode[]{cronetErrorCode, cronetErrorCode2, cronetErrorCode3, cronetErrorCode4, cronetErrorCode5, cronetErrorCode6, cronetErrorCode7, cronetErrorCode8, cronetErrorCode9, cronetErrorCode10, cronetErrorCode11, cronetErrorCode12, cronetErrorCode13, cronetErrorCode14, cronetErrorCode15, cronetErrorCode16, cronetErrorCode17, cronetErrorCode18, cronetErrorCode19, cronetErrorCode20, cronetErrorCode21, cronetErrorCode22, cronetErrorCode23};
    }

    public CronetErrorCode(String str, int i, int i2, String str2) {
        this.code = i2;
        this.keyMessage = str2;
    }
}
