package com.baichuan.nb_trade.core;

/* loaded from: classes45.dex */
public enum ErrorEnum {
    APPLINK_START_APP_SUCCESS(1001, "唤端成功"),
    APPLINK_PARAMS_ERROR(2001, "唤端异常"),
    APPLINK_APP_UNINSTALL(2002, "淘宝APP未安装~"),
    APPLINK_START_APP_FAIL(2003, "唤端失败"),
    CONVERT_URL_SUCCESS(2400, "转链成功");

    public int a;
    public String b;

    ErrorEnum(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public static ErrorEnum valueOfCode(int i) {
        for (ErrorEnum errorEnum : values()) {
            if (i == errorEnum.a) {
                return errorEnum;
            }
        }
        return null;
    }

    public int getCode() {
        return this.a;
    }

    public String getMsg() {
        return this.b;
    }

    public void setCode(int i) {
        this.a = i;
    }

    public void setMsg(String str) {
        this.b = str;
    }
}
