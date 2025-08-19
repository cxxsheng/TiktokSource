package com.bytedance.android.live.openplatform.impl.base.openapi;

import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class OpenApiErrorInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenApiErrorInfo[] $VALUES;
    public static final OpenApiErrorInfo ACCOUNT_EXCEPTION;
    public static final OpenApiErrorInfo APP_NOT_LAUNCH;
    public static final OpenApiErrorInfo AUTHORIZE_SYS_DENY;
    public static final OpenApiErrorInfo AUTHORIZE_USER_DENY;
    public static final OpenApiErrorInfo DATA_ALREADY_EXIST;
    public static final OpenApiErrorInfo DATA_NOT_EXIST;
    public static final OpenApiErrorInfo EXCEED_FREQ_LIMIT;
    public static final OpenApiErrorInfo ILLEGAL_APP_ID;
    public static final OpenApiErrorInfo INCORRECT_PARAMS;
    public static final OpenApiErrorInfo INTERNAL_ERROR;
    public static final OpenApiErrorInfo INVALID_ACCESS_TOKEN;
    public static final OpenApiErrorInfo INVALID_URL_PARAMS;
    public static final OpenApiErrorInfo LOGIN_OUT_DATE;
    public static final OpenApiErrorInfo NETWORK_ERROR;
    public static final OpenApiErrorInfo NET_REQUEST_CONCURRENCY_EXCEED_LIMIT;
    public static final OpenApiErrorInfo NET_REQUEST_PRE_VERIFY_HOST_ILLEGAL;
    public static final OpenApiErrorInfo NET_REQUEST_PRE_VERIFY_METHOD_UN_SUPPORT;
    public static final OpenApiErrorInfo NET_REQUEST_PRE_VERIFY_NON_LAN_IP;
    public static final OpenApiErrorInfo NET_REQUEST_PRE_VERIFY_NOT_HTTPS;
    public static final OpenApiErrorInfo NET_REQUEST_PRE_VERIFY_URL_ILLEGAL;
    public static final OpenApiErrorInfo NET_REQUEST_RESPONSE_INCOMPATIBLE;
    public static final OpenApiErrorInfo NET_REQUEST_TIMEOUT;
    public static final OpenApiErrorInfo NOT_LOGIN;
    public static final OpenApiErrorInfo NO_REQUEST_PERMISSION;
    public static final OpenApiErrorInfo NO_SUFFICIENT_BALANCE;
    public static final OpenApiErrorInfo ORDER_EXPIRED;
    public static final OpenApiErrorInfo ORDER_PAID;
    public static final OpenApiErrorInfo ORDER_STATUS_ERROR;
    public static final OpenApiErrorInfo PAY_CANCEL;
    public static final OpenApiErrorInfo PAY_DIAMONDS_REACH_LIMIT;
    public static final OpenApiErrorInfo REWARD_REACH_LIMIT;
    public static final OpenApiErrorInfo SENSITIVE_WORD_DETECTED;
    public static final OpenApiErrorInfo SIGNATURE_ERROR;
    public static final OpenApiErrorInfo SUCCESS;
    public static final OpenApiErrorInfo UNKNOWN_ORDER_STATUS;
    public static final OpenApiErrorInfo USER_NOT_IN_ROOM;
    public final int errorCode;
    public final String errorMsg;
    public final String tip;

    public static EnumEntries<OpenApiErrorInfo> getEntries() {
        return $ENTRIES;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getTip() {
        return this.tip;
    }

    public static OpenApiErrorInfo[] values() {
        return (OpenApiErrorInfo[]) $VALUES.clone();
    }

    static {
        OpenApiErrorInfo openApiErrorInfo = new OpenApiErrorInfo("SUCCESS", 0, 0, "success", "调用成功");
        SUCCESS = openApiErrorInfo;
        OpenApiErrorInfo openApiErrorInfo2 = new OpenApiErrorInfo("NETWORK_ERROR", 1, 40000, "Network Error Occur", "网络错误");
        NETWORK_ERROR = openApiErrorInfo2;
        OpenApiErrorInfo openApiErrorInfo3 = new OpenApiErrorInfo("INCORRECT_PARAMS", 2, 40001, "User Incorrect Params", "参数错误");
        INCORRECT_PARAMS = openApiErrorInfo3;
        OpenApiErrorInfo openApiErrorInfo4 = new OpenApiErrorInfo("NO_REQUEST_PERMISSION", 3, 40002, "No Request Permission", "没有调用权限");
        NO_REQUEST_PERMISSION = openApiErrorInfo4;
        OpenApiErrorInfo openApiErrorInfo5 = new OpenApiErrorInfo("DATA_ALREADY_EXIST", 4, 40003, "Data Already Exist", "数据已经存在");
        DATA_ALREADY_EXIST = openApiErrorInfo5;
        OpenApiErrorInfo openApiErrorInfo6 = new OpenApiErrorInfo("INVALID_ACCESS_TOKEN", 5, 40004, "Invalid Access Token", "accessToken不合法");
        INVALID_ACCESS_TOKEN = openApiErrorInfo6;
        OpenApiErrorInfo openApiErrorInfo7 = new OpenApiErrorInfo("NOT_LOGIN", 6, 40006, "User Doesn't Login", "用户未登录");
        NOT_LOGIN = openApiErrorInfo7;
        OpenApiErrorInfo openApiErrorInfo8 = new OpenApiErrorInfo("EXCEED_FREQ_LIMIT", 7, 40007, "Api Call Exceeds Limit Frequency", "接口调用频率过高");
        EXCEED_FREQ_LIMIT = openApiErrorInfo8;
        OpenApiErrorInfo openApiErrorInfo9 = new OpenApiErrorInfo("SENSITIVE_WORD_DETECTED", 8, 40008, "Sensitive Word Detected", "检测到敏感词");
        SENSITIVE_WORD_DETECTED = openApiErrorInfo9;
        OpenApiErrorInfo openApiErrorInfo10 = new OpenApiErrorInfo("NO_SUFFICIENT_BALANCE", 9, 40009, "User Has No Sufficient Balance", "余额不足");
        NO_SUFFICIENT_BALANCE = openApiErrorInfo10;
        OpenApiErrorInfo openApiErrorInfo11 = new OpenApiErrorInfo("ILLEGAL_APP_ID", 10, 40011, "Illegal App Id", "appId不合法");
        ILLEGAL_APP_ID = openApiErrorInfo11;
        OpenApiErrorInfo openApiErrorInfo12 = new OpenApiErrorInfo("NET_REQUEST_PRE_VERIFY_URL_ILLEGAL", 11, 40013, "Network Request Pre-Verification Failed, The URL Illegal", "URL格式错误");
        NET_REQUEST_PRE_VERIFY_URL_ILLEGAL = openApiErrorInfo12;
        OpenApiErrorInfo openApiErrorInfo13 = new OpenApiErrorInfo("NET_REQUEST_PRE_VERIFY_NOT_HTTPS", 12, 40013, "Network Request Pre-Verification Failed, Schema Not HTTPS", "不是https协议");
        NET_REQUEST_PRE_VERIFY_NOT_HTTPS = openApiErrorInfo13;
        OpenApiErrorInfo openApiErrorInfo14 = new OpenApiErrorInfo("NET_REQUEST_PRE_VERIFY_HOST_ILLEGAL", 13, 40013, "Network Request Pre-Verification Failed, Host Not In  White List", "域名不在白名单");
        NET_REQUEST_PRE_VERIFY_HOST_ILLEGAL = openApiErrorInfo14;
        OpenApiErrorInfo openApiErrorInfo15 = new OpenApiErrorInfo("NET_REQUEST_PRE_VERIFY_NON_LAN_IP", 14, 40013, "Network Request Pre-Verification Failed, Use Non-LAN Raw IP", "非本地局域网IP");
        NET_REQUEST_PRE_VERIFY_NON_LAN_IP = openApiErrorInfo15;
        OpenApiErrorInfo openApiErrorInfo16 = new OpenApiErrorInfo("NET_REQUEST_PRE_VERIFY_METHOD_UN_SUPPORT", 15, 40013, "Network Request Pre-Verification Failed, HTTP Method Not Support", "http方法不支持");
        NET_REQUEST_PRE_VERIFY_METHOD_UN_SUPPORT = openApiErrorInfo16;
        OpenApiErrorInfo openApiErrorInfo17 = new OpenApiErrorInfo("NET_REQUEST_RESPONSE_INCOMPATIBLE", 16, 40014, "Network Request Response Incompatible", "网络请求返回数据不符合要求");
        NET_REQUEST_RESPONSE_INCOMPATIBLE = openApiErrorInfo17;
        OpenApiErrorInfo openApiErrorInfo18 = new OpenApiErrorInfo("NET_REQUEST_TIMEOUT", 17, 40015, "Network Request Timeout", "网络请求超时");
        NET_REQUEST_TIMEOUT = openApiErrorInfo18;
        OpenApiErrorInfo openApiErrorInfo19 = new OpenApiErrorInfo("LOGIN_OUT_DATE", 18, 40017, "Login Out Of Date", "登陆code已过期");
        LOGIN_OUT_DATE = openApiErrorInfo19;
        OpenApiErrorInfo openApiErrorInfo20 = new OpenApiErrorInfo("NET_REQUEST_CONCURRENCY_EXCEED_LIMIT", 19, 40018, "Concurrency Network Request Exceeds Limit", "网络请求并发超过限制，最大并发数为10");
        NET_REQUEST_CONCURRENCY_EXCEED_LIMIT = openApiErrorInfo20;
        OpenApiErrorInfo openApiErrorInfo21 = new OpenApiErrorInfo("AUTHORIZE_USER_DENY", 20, 40019, "User Deny Authorization", "用户拒绝进行授权");
        AUTHORIZE_USER_DENY = openApiErrorInfo21;
        OpenApiErrorInfo openApiErrorInfo22 = new OpenApiErrorInfo("AUTHORIZE_SYS_DENY", 21, 40020, "System Deny Authorization", "系统拒绝进行授权");
        AUTHORIZE_SYS_DENY = openApiErrorInfo22;
        OpenApiErrorInfo openApiErrorInfo23 = new OpenApiErrorInfo("INTERNAL_ERROR", 22, 50001, "Internal Error Occur", "内部错误");
        INTERNAL_ERROR = openApiErrorInfo23;
        OpenApiErrorInfo openApiErrorInfo24 = new OpenApiErrorInfo("SIGNATURE_ERROR", 23, 50004, "Signature Error", "验签失败");
        SIGNATURE_ERROR = openApiErrorInfo24;
        OpenApiErrorInfo openApiErrorInfo25 = new OpenApiErrorInfo("INVALID_URL_PARAMS", 24, 50005, "Invalid Url Params", "无效的URL参数");
        INVALID_URL_PARAMS = openApiErrorInfo25;
        OpenApiErrorInfo openApiErrorInfo26 = new OpenApiErrorInfo("ACCOUNT_EXCEPTION", 25, 50006, "Account Exception", "账户异常");
        ACCOUNT_EXCEPTION = openApiErrorInfo26;
        OpenApiErrorInfo openApiErrorInfo27 = new OpenApiErrorInfo("REWARD_REACH_LIMIT", 26, 50007, "Acquired Reward Reach Upper Limit", "已达到道具奖励获取上限");
        REWARD_REACH_LIMIT = openApiErrorInfo27;
        OpenApiErrorInfo openApiErrorInfo28 = new OpenApiErrorInfo("APP_NOT_LAUNCH", 27, 50008, "App Not Launch", "游戏未启动");
        APP_NOT_LAUNCH = openApiErrorInfo28;
        OpenApiErrorInfo openApiErrorInfo29 = new OpenApiErrorInfo("USER_NOT_IN_ROOM", 28, 50009, "User Not In Room", "用户不在房间内");
        USER_NOT_IN_ROOM = openApiErrorInfo29;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("超过");
        sb.append(LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
        sb.append("支付额上限");
        OpenApiErrorInfo openApiErrorInfo30 = new OpenApiErrorInfo("PAY_DIAMONDS_REACH_LIMIT", 29, 50010, "Pay Diamonds Reach Upper Limit", StringBuilderCache.release(sb));
        PAY_DIAMONDS_REACH_LIMIT = openApiErrorInfo30;
        OpenApiErrorInfo openApiErrorInfo31 = new OpenApiErrorInfo("PAY_CANCEL", 30, 50011, "User Payment Cancel", "用户取消支付");
        PAY_CANCEL = openApiErrorInfo31;
        OpenApiErrorInfo openApiErrorInfo32 = new OpenApiErrorInfo("DATA_NOT_EXIST", 31, 50012, "Data Not Exists", "数据不存在");
        DATA_NOT_EXIST = openApiErrorInfo32;
        OpenApiErrorInfo openApiErrorInfo33 = new OpenApiErrorInfo("UNKNOWN_ORDER_STATUS", 32, 50013, "Unknown Order Status", "订单状态未知");
        UNKNOWN_ORDER_STATUS = openApiErrorInfo33;
        OpenApiErrorInfo openApiErrorInfo34 = new OpenApiErrorInfo("ORDER_STATUS_ERROR", 33, 50014, "Order Status Abnormal", "订单状态错误");
        ORDER_STATUS_ERROR = openApiErrorInfo34;
        OpenApiErrorInfo openApiErrorInfo35 = new OpenApiErrorInfo("ORDER_PAID", 34, 50015, "Order Paid", "订单已支付");
        ORDER_PAID = openApiErrorInfo35;
        OpenApiErrorInfo openApiErrorInfo36 = new OpenApiErrorInfo("ORDER_EXPIRED", 35, 50016, "Order Expired", "订单已超时");
        ORDER_EXPIRED = openApiErrorInfo36;
        OpenApiErrorInfo[] openApiErrorInfoArr = {openApiErrorInfo, openApiErrorInfo2, openApiErrorInfo3, openApiErrorInfo4, openApiErrorInfo5, openApiErrorInfo6, openApiErrorInfo7, openApiErrorInfo8, openApiErrorInfo9, openApiErrorInfo10, openApiErrorInfo11, openApiErrorInfo12, openApiErrorInfo13, openApiErrorInfo14, openApiErrorInfo15, openApiErrorInfo16, openApiErrorInfo17, openApiErrorInfo18, openApiErrorInfo19, openApiErrorInfo20, openApiErrorInfo21, openApiErrorInfo22, openApiErrorInfo23, openApiErrorInfo24, openApiErrorInfo25, openApiErrorInfo26, openApiErrorInfo27, openApiErrorInfo28, openApiErrorInfo29, openApiErrorInfo30, openApiErrorInfo31, openApiErrorInfo32, openApiErrorInfo33, openApiErrorInfo34, openApiErrorInfo35, openApiErrorInfo36};
        $VALUES = openApiErrorInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openApiErrorInfoArr);
    }

    public static OpenApiErrorInfo valueOf(String str) {
        return (OpenApiErrorInfo) Enum.valueOf(OpenApiErrorInfo.class, str);
    }

    public OpenApiErrorInfo(String str, int i, int i2, String str2, String str3) {
        this.errorCode = i2;
        this.errorMsg = str2;
        this.tip = str3;
    }
}
