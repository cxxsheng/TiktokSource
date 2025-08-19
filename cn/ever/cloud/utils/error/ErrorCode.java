package cn.ever.cloud.utils.error;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS28S0001000_13;

/* loaded from: classes6.dex */
public enum ErrorCode {
    CLIENT_NO_NETWORK(300, "网络异常"),
    CLIENT_NETWORK_CLIENT(301, "网络异常"),
    CLIENT_TIMEOUT(302, "网络请求超时"),
    CLIENT_CONNECTION_RESET(303, "网络异常"),
    CLIENT_NETWORK_NOT_AVAILABLE(305, "网络不可用"),
    CLIENT_TTNET_APP_UPLOAD_EXCEPTION(306, "网络异常"),
    CLIENT_NETWORK_CHANGED(308, "网络异常"),
    CLIENT_NAME_NOT_RESOLVED(309, "网络异常"),
    CLIENT_CONNECTION_ABORTED(310, "网络异常"),
    CLIENT_CONNECTION_REFUSED(311, "网络异常"),
    CLIENT_CONNECTION_CLOSED(312, "网络异常"),
    CLIENT_ADDRESS_UNREACHABLE(313, "网络异常"),
    CLIENT_SOCKET_NOT_CONNECTED(314, "网络异常"),
    CLIENT_BAD_GATEWAY(307, "网络异常"),
    CLIENT_INTERNAL_SERVER_ERROR(304, "网络异常"),
    CLIENT_BAD_REQUEST(315, "网络异常"),
    CLIENT_FORBIDDEN(316, "网络异常"),
    CLIENT_GATEWAY_TIMEOUT(317, "网络异常"),
    CLIENT_SERVICE_UNAVAILABLE(318, "网络异常"),
    CLIENT_CERT_AUTHORITY_INVALID(319, "网络异常"),
    CLIENT_CERT_COMMON_NAME_INVALID(320, "网络异常"),
    CLIENT_OTHER(10000, "内部错误"),
    CLIENT_DOWNLOAD_INTERNAL(10100, "下载出错"),
    CLIENT_DOWNLOAD_TASK_DUPLICATED(10101, "下载重复任务"),
    CLIENT_DOWNLOAD_RECOVERABLE(10102, "下载出错，请重试"),
    CLIENT_DOWNLOAD_PATH_IS_DIRECTORY(10103, "路径已存在并且是一个文件夹"),
    CLIENT_DOWNLOAD_SWAP_TEMP_FILE(10104, "临时文件重命名错误"),
    CLIENT_DOWNLOAD_CHUNK_TO_LARGE(10105, "分块文件太大"),
    CLIENT_DOWNLOAD_CHUNK_INCOMPLETE(10106, "分块不完整"),
    CLIENT_DOWNLOAD_CHUNK_DECRYPT(10107, "分块文件解密错误"),
    CLIENT_DOWNLOAD_SIZE_INCONSISTENCY(10108, "下载文件大小不一致"),
    CLIENT_DOWNLOAD_MD5_INCONSISTENCY(10107, "下载文件效验出错"),
    CLIENT_UPLOAD_INTERNAL(10200, "上传出错"),
    CLIENT_UPLOAD_TASKS_EMPTY(10201, "上传任务为空"),
    CLIENT_UPLOAD_GROUP_NOT_EXISTS(10202, "上传任务不存在"),
    CLIENT_UPLOAD_FILE_NOT_EXISTS(10203, "文件不存在"),
    CLIENT_ASSET_INTERNAL(10300, "资源出错"),
    CLIENT_ASSET_NOT_FOUND(10301, "资源不存在"),
    CLIENT_AUTH_EMPTY_TOKEN(10401, "Token为空"),
    CLIENT_AUTH_UID_MISMATCH(10402, "Uid不一致"),
    CLIENT_AUTH_EP_UID_MISMATCH(10403, "EpUid不一致"),
    SERVER_INVALID_PARAM(20001, "非法参数"),
    SERVER_PRIVILEGE(20014, "无权限操作"),
    SERVER_API_NOT_FOUND(20018, "所访问的API不存在"),
    SERVER_FEATURE_NOT_AVAILABLE(20031, "功能暂不可用"),
    SERVER_CONCURRENCY_TRANSACTION(20032, "并发冲突"),
    SERVER_NO_AUTH(20104, "未登录"),
    SERVER_QUOTA(20113, "空间不足"),
    SERVER_AUTH_TOKEN_INCONSISTENT(20127, "用户信息认证失败"),
    SERVER_MEDIA_ALREADY_UPLOADED(20202, "该文件已经上传"),
    SERVER_MEDIA_CHUNK_INCOMPLETE(20204, "数据块不完整"),
    SERVER_MEDIA_NOT_EXIST(20206, "媒体资源不存在或已被删除"),
    SERVER_MEDIA_INVALID_CONTENT(20209, "非法的文件内容"),
    SERVER_MEDIA_FILE_TOO_LARGE(20211, "上传文件太大了"),
    SERVER_MEDIA_DATA_NOT_COMPLETE(20213, "上传数据不完整"),
    SERVER_MD5_INCONSISTENT(20223, "文件校验失败"),
    SERVER_MEDIA_NOT_COMPLETE(20225, "数据块不完整"),
    SERVER_TAG_NOT_EXIST(21101, "找不到对应的相册"),
    SERVER_INVALID_TAG_NAME(21102, "相册名称过长"),
    SERVER_FLOW_CONTROL(30002, "服务太火爆了，请稍后重试"),
    SERVER_INTERNAL(30005, "内部错误"),
    SERVER_SERVER_BUS(30006, "服务器忙，请稍后再试");

    public final int code;
    public final String message;
    public static final Companion Companion = new Companion();
    public static final Lazy orderedCode$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(0));

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static final class Companion {
        private final List<ErrorCode> getOrderedCode() {
            return (List) ErrorCode.orderedCode$delegate.getValue();
        }

        public final ErrorCode findByCode(int i) {
            int iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(getOrderedCode(), 0, 0, new ALambdaS28S0001000_13(i, 0), 3, (Object) null);
            if (iBinarySearch$default < 0) {
                return null;
            }
            return getOrderedCode().get(iBinarySearch$default);
        }
    }

    ErrorCode(int i, String str) {
        this.code = i;
        this.message = str;
    }
}
